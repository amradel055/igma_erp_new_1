/*
 * REST Resource for Inventory Adjustment (InvStrip)
 * Generated for: AdjustInventoryFormMB
 */
package com.isag.rest.inventory;

import com.isag.businessservice.InvStripService;
import com.isag.businessservice.InvStripDetailService;
import com.isag.config.Secured;
import com.isag.config.UserLoginData;
import com.isag.dto.InvStripDTO;
import com.isag.dto.InvStripDetailDTO;
import com.isag.entity.InvStrip;
import com.isag.entity.IsagUser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.*;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * REST API for Inventory Adjustment (InvStrip) operations
 * Base path: /api/v1/inventory/adjustments
 */
@Path("/api/v1/inventory/adjustments")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class InvStripResource {

    @EJB
    private InvStripService invStripService;

    @EJB
    private InvStripDetailService invStripDetailService;

    @Context
    private ContainerRequestContext requestContext;

    // ========================================
    // CRUD Operations
    // ========================================

    /**
     * Get inventory adjustment by ID
     * GET /api/v1/inventory/adjustments/{id}
     */
    @GET
    @Path("/{id}")
    @Secured
    public Response getById(@PathParam("id") Integer id) {
        try {
            IsagUser user = extractUser();
            InvStripDTO dto = invStripService.findInvStripByInvStripIdDTO(id, user);

            if (dto == null) {
                return Response.status(Response.Status.NOT_FOUND)
                    .entity(errorResponse("Inventory adjustment not found"))
                    .build();
            }

            // Load details
            List<InvStripDetailDTO> details = invStripDetailService.getAllInvStripDetailsDTO(id, user);
            dto.setDetails(details);

            return Response.ok(dto).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(errorResponse("An error occurred while retrieving the inventory adjustment"))
                .build();
        }
    }

    /**
     * List inventory adjustments with pagination and filtering
     * GET /api/v1/inventory/adjustments?branchId=1&type=1
     */
    @GET
    @Secured
    public Response list(
            @QueryParam("branchId") Integer branchId,
            @QueryParam("type") @DefaultValue("1") Integer type
    ) {
        try {
            UserLoginData loginData = extractLoginData();
            IsagUser user = extractUser();

            // Use branchId from query param or default to user's branch
            Integer effectiveBranchId = branchId != null ? branchId : loginData.getBranchId();

            List<InvStrip> entities = invStripService.getALLInvStripByBranchId(effectiveBranchId, type);

            // Convert to DTOs using findInvStripByInvStripIdDTO
            List<InvStripDTO> dtos = new ArrayList<>();
            for (InvStrip entity : entities) {
                InvStripDTO dto = invStripService.findInvStripByInvStripIdDTO(entity.getId(), user);
                if (dto != null) {
                    dtos.add(dto);
                }
            }

            return Response.ok(dtos).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(errorResponse("An error occurred while retrieving inventory adjustments"))
                .build();
        }
    }

    /**
     * Create or Update inventory adjustment
     * POST /api/v1/inventory/adjustments
     *
     * If dto.id is null, creates new record
     * If dto.id is present, updates existing record
     */
    @POST
    @Secured
    @Transactional
    public Response save(InvStripDTO dto) {
        try {
            IsagUser user = extractUser();

            // Use existing saveNew method which handles both create and update
            InvStripDTO result = invStripService.saveNew(dto, user);

            // Check for validation errors
            if (result.getMsg() != null && !result.getMsg().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                    .entity(errorResponse(result.getMsg()))
                    .build();
            }

            // Return success with created/updated entity
            return Response.status(dto.getId() == null ? Response.Status.CREATED : Response.Status.OK)
                .entity(result)
                .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(errorResponse("An error occurred while saving the inventory adjustment"))
                .build();
        }
    }

    /**
     * Update existing inventory adjustment
     * PUT /api/v1/inventory/adjustments/{id}
     */
    @PUT
    @Path("/{id}")
    @Secured
    @Transactional
    public Response update(@PathParam("id") Integer id, InvStripDTO dto) {
        try {
            dto.setId(id); // Ensure ID matches path parameter
            IsagUser user = extractUser();

            InvStripDTO result = invStripService.saveNew(dto, user);

            // Check for validation errors
            if (result.getMsg() != null && !result.getMsg().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                    .entity(errorResponse(result.getMsg()))
                    .build();
            }

            return Response.ok(result).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(errorResponse("An error occurred while updating the inventory adjustment"))
                .build();
        }
    }

    /**
     * Delete inventory adjustment
     * DELETE /api/v1/inventory/adjustments/{id}
     */
    @DELETE
    @Path("/{id}")
    @Secured
    @Transactional
    public Response delete(@PathParam("id") Integer id) {
        try {
            InvStrip invStrip = invStripService.findInvStripByInvStripId(id);
            if (invStrip == null) {
                return Response.status(Response.Status.NOT_FOUND)
                    .entity(errorResponse("Inventory adjustment not found"))
                    .build();
            }

            invStripService.deleteInvStrip(invStrip);

            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(errorResponse("An error occurred while deleting the inventory adjustment"))
                .build();
        }
    }

    // ========================================
    // Helper Methods
    // ========================================

    /**
     * Extract user from security context
     */
    private IsagUser extractUser() {
        UserLoginData loginData = (UserLoginData) requestContext.getProperty("userLoginData");
        IsagUser user = new IsagUser();
        user.setId(loginData.getUserId());
        return user;
    }

    /**
     * Extract login data from security context
     */
    private UserLoginData extractLoginData() {
        return (UserLoginData) requestContext.getProperty("userLoginData");
    }

    /**
     * Create error response
     */
    private Map<String, Object> errorResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("error", message);
        return response;
    }

    /**
     * Create success response
     */
    private Map<String, Object> successResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", message);
        return response;
    }

    /**
     * Paged response wrapper
     */
    public static class PagedResponse<T> {
        private List<T> content;
        private int page;
        private int size;
        private long totalElements;
        private int totalPages;
        private boolean first;
        private boolean last;

        public PagedResponse(List<T> content, int page, int size, long totalElements) {
            this.content = content;
            this.page = page;
            this.size = size;
            this.totalElements = totalElements;
            this.totalPages = (int) Math.ceil((double) totalElements / size);
            this.first = page == 0;
            this.last = page >= totalPages - 1;
        }

        // Getters and setters
        public List<T> getContent() { return content; }
        public void setContent(List<T> content) { this.content = content; }
        public int getPage() { return page; }
        public void setPage(int page) { this.page = page; }
        public int getSize() { return size; }
        public void setSize(int size) { this.size = size; }
        public long getTotalElements() { return totalElements; }
        public void setTotalElements(long totalElements) { this.totalElements = totalElements; }
        public int getTotalPages() { return totalPages; }
        public void setTotalPages(int totalPages) { this.totalPages = totalPages; }
        public boolean isFirst() { return first; }
        public void setFirst(boolean first) { this.first = first; }
        public boolean isLast() { return last; }
        public void setLast(boolean last) { this.last = last; }
    }
}
