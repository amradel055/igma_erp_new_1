package com.isag.rest.proworkorder;

import com.isag.businessservice.*;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.proWorkOrderHeadDTO;
import com.isag.entity.IsagUser;

import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Resource for Production Work Orders
 */
@Path("/proworkorder")
public class ProWorkOrderResource {

    @EJB
    private ProWorkOrderHeadService proWorkOrderHeadService;

    @EJB
    private ProWorkOrderDetailService proWorkOrderDetailService;

    @EJB
    private ProWorkOrderDetaailRecipeService proWorkOrderRecipeService;

    @EJB
    private RecipeService recipeService;

    @EJB
    private InvGlobalService invGlobalService;

    // @EJB
    // private AutoCompleteService autoCompleteService; // Service doesn't exist

    /**
     * List all work orders by branch
     * GET /api/proworkorder?branchId={branchId}
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response listWorkOrders(@QueryParam("branchId") Integer branchId) {
        try {
            if (branchId == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(createErrorResponse("branchId is required"))
                        .build();
            }

            List<proWorkOrderHeadDTO> workOrders = proWorkOrderHeadService.getAllProWorkOrder(branchId);
            return Response.ok(workOrders).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to list work orders: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get work order by ID
     * GET /api/proworkorder/{id}
     */
    @Path("/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getWorkOrder(@PathParam("id") Integer id) {
        try {
            proWorkOrderHeadDTO workOrder = proWorkOrderHeadService.findProWorkById(id);
            if (workOrder == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Work order not found"))
                        .build();
            }
            return Response.ok(workOrder).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get work order: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create new work order
     * POST /api/proworkorder
     */
    @Transactional
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createWorkOrder(WorkOrderRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            // Note: Request should include detail list separately if needed
            proWorkOrderHeadService.SaveHeadAndDetail(
                    request.getWorkOrderHeadDTO(),
                    request.getDetails(),
                    user);

            return Response.status(Response.Status.CREATED)
                    .entity(request.getWorkOrderHeadDTO())
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to create work order: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Update work order
     * PUT /api/proworkorder/{id}
     */
    @Transactional
    @Path("/{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateWorkOrder(
            @PathParam("id") Integer id,
            WorkOrderRequest request) {
        try {
            proWorkOrderHeadDTO workOrderHeadDTO = request.getWorkOrderHeadDTO();
            workOrderHeadDTO.setId(id);

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            proWorkOrderHeadDTO updatedWorkOrder = proWorkOrderHeadService.save(
                    workOrderHeadDTO, user);

            return Response.ok(updatedWorkOrder).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to update work order: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete work order
     * DELETE /api/proworkorder/{id}/{userId}
     */
    @Transactional
    @Path("/{id}/{userId}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteWorkOrder(
            @PathParam("id") Integer id,
            @PathParam("userId") Integer userId) {
        try {
            IsagUser user = new IsagUser();
            user.setId(userId);

            proWorkOrderHeadService.delete(id, user);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Work order deleted successfully");
            response.put("workOrderId", id);

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete work order: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get work order details by head ID
     * GET /api/proworkorder/{id}/details?branchId={branchId}
     */
    @Path("/{id}/details")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getWorkOrderDetails(
            @PathParam("id") Integer workOrderId,
            @QueryParam("branchId") Integer branchId) {
        try {
            List<InvDetailDTO> details = proWorkOrderDetailService.getproWorkOrderDetailDTOListByHeadId(
                    workOrderId, branchId);
            return Response.ok(details).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get work order details: " + e.getMessage()))
                    .build();
        }
    }

    // COMMENTED OUT: SaveDetaiL requires too many parameters (detail, detailList, date, inventoryId, sellBuy, user)
    // Use SaveHeadAndDetail instead to create work orders with details
    /*
    @Transactional
    @Path("/{id}/detail")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addDetail(
            @PathParam("id") Integer workOrderId,
            DetailRequest request) {
        try {
            InvDetailDTO savedDetail = proWorkOrderDetailService.SaveDetaiL(
                    request.getDetail(), ...);

            return Response.status(Response.Status.CREATED).entity(savedDetail).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to add detail: " + e.getMessage()))
                    .build();
        }
    }
    */

    /**
     * Delete work order detail
     * DELETE /api/proworkorder/detail/{detailId}/{userId}
     */
    @Transactional
    @Path("/detail/{detailId}/{userId}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteDetail(
            @PathParam("detailId") Integer detailId,
            @PathParam("userId") Integer userId) {
        try {
            IsagUser user = new IsagUser();
            user.setId(userId);

            proWorkOrderDetailService.delete(detailId, user);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Detail deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete detail: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get recipes for an item
     * GET /api/proworkorder/recipe/{branchId}/{itemId}
     */
    @Path("/recipe/{branchId}/{itemId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getItemRecipes(
            @PathParam("branchId") Integer branchId,
            @PathParam("itemId") Integer itemId) {
        try {
            List<InvDetailDTO> recipes = recipeService.getRecibeDtoListByItem(branchId, itemId);
            return Response.ok(recipes).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get recipes: " + e.getMessage()))
                    .build();
        }
    }

    // COMMENTED OUT: AutoCompleteService doesn't exist
    /*
    @Path("/autocomplete/items")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response autocompleteItems(
            @QueryParam("query") String query,
            @QueryParam("branchId") Integer branchId,
            @QueryParam("inventoryId") Integer inventoryId) {
        try {
            List<Map<String, Object>> items = autoCompleteService.searchItems(
                    query, branchId, inventoryId);
            return Response.ok(items).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to autocomplete items: " + e.getMessage()))
                    .build();
        }
    }
    */

    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> error = new HashMap<>();
        error.put("success", false);
        error.put("message", message);
        return error;
    }

    // Request DTOs
    public static class WorkOrderRequest {
        private proWorkOrderHeadDTO workOrderHeadDTO;
        private List<InvDetailDTO> details;
        private Integer userId;

        public proWorkOrderHeadDTO getWorkOrderHeadDTO() {
            return workOrderHeadDTO;
        }

        public void setWorkOrderHeadDTO(proWorkOrderHeadDTO workOrderHeadDTO) {
            this.workOrderHeadDTO = workOrderHeadDTO;
        }

        public List<InvDetailDTO> getDetails() {
            return details;
        }

        public void setDetails(List<InvDetailDTO> details) {
            this.details = details;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }

    public static class DetailRequest {
        private InvDetailDTO detail;

        public InvDetailDTO getDetail() {
            return detail;
        }

        public void setDetail(InvDetailDTO detail) {
            this.detail = detail;
        }
    }
}
