package com.isag.rest.gmsubscriptions;

import com.isag.businessservice.GmSubscriptionsService;
import com.isag.businessservice.GmFreezeService;
import com.isag.businessservice.GmGlobalService;
import com.isag.businessservice.GmItemService;
import com.isag.businessservice.GmMovementService;
import com.isag.businessservice.OrganizationSiteService;
import com.isag.dto.*;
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
 * REST Resource for Gym Subscriptions Management
 * Handles gym membership subscriptions, freezing, transfers, and related operations
 */
@Path("/gmsubscriptions")
public class GmSubscriptionsResource {

    @EJB
    private GmSubscriptionsService gmSubscriptionsService;

    @EJB
    private GmFreezeService gmFreezeService;

    @EJB
    private GmGlobalService gmGlobalService;

    @EJB
    private GmItemService gmItemService;

    @EJB
    private GmMovementService gmMovementService;

    @EJB
    private OrganizationSiteService organizationSiteService;

    /**
     * List all subscriptions with pagination and filtering
     * GET /api/gmsubscriptions?branchId={branchId}&page={page}&size={size}
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response listSubscriptions(
            @QueryParam("branchId") Integer branchId,
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("20") int size,
            @QueryParam("sortBy") @DefaultValue("id") String sortBy,
            @QueryParam("status") String status) {
        try {
            // Note: Pagination logic would need to be implemented in the service
            List<GmSubscriptionsDTO> subscriptions;
            if (branchId != null) {
                subscriptions = gmSubscriptionsService.findByBranch(branchId);
            } else {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(createErrorResponse("branchId is required"))
                        .build();
            }

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", subscriptions);
            response.put("page", page);
            response.put("size", size);
            response.put("totalElements", subscriptions.size());

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to list subscriptions: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get a subscription by ID
     * GET /api/gmsubscriptions/{id}
     */
    @Path("/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSubscription(@PathParam("id") Integer id) {
        try {
            GmSubscriptionsDTO subscription = gmSubscriptionsService.getSubscriptionById(id);
            if (subscription == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Subscription not found"))
                        .build();
            }
            return Response.ok(subscription).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get subscription: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Search subscriptions by customer ID
     * GET /api/gmsubscriptions/search?customerId={customerId}
     */
    @Path("/search")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response searchSubscriptions(@QueryParam("customerId") Integer customerId) {
        try {
            if (customerId == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(createErrorResponse("customerId is required"))
                        .build();
            }

            List<GmSubscriptionsDTO> subscriptions = gmSubscriptionsService.findByCustomer(customerId);
            return Response.ok(subscriptions).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to search subscriptions: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create a new subscription
     * POST /api/gmsubscriptions
     */
    @Transactional
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createSubscription(SubscriptionSaveRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            GmSubscriptionsDTO savedSubscription = gmSubscriptionsService.saveSubscription(
                    request.getSubscriptionDTO(), user);

            return Response.status(Response.Status.CREATED).entity(savedSubscription).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to create subscription: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Update an existing subscription
     * PUT /api/gmsubscriptions/{id}
     */
    @Transactional
    @Path("/{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateSubscription(
            @PathParam("id") Integer id,
            SubscriptionSaveRequest request) {
        try {
            GmSubscriptionsDTO subscriptionDTO = request.getSubscriptionDTO();
            subscriptionDTO.setId(id);

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            GmSubscriptionsDTO updatedSubscription = gmSubscriptionsService.saveSubscription(
                    subscriptionDTO, user);

            return Response.ok(updatedSubscription).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to update subscription: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Stop/suspend a subscription
     * PATCH /api/gmsubscriptions/{id}/stop
     */
    @Transactional
    @Path("/{id}/stop")
    @PATCH
    @Produces(MediaType.APPLICATION_JSON)
    public Response stopSubscription(@PathParam("id") Integer id) {
        try {
            gmSubscriptionsService.stopSubscription(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Subscription stopped successfully");
            response.put("subscriptionId", id);

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to stop subscription: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete a subscription
     * DELETE /api/gmsubscriptions/{id}
     */
    @Transactional
    @Path("/{id}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteSubscription(@PathParam("id") Integer id) {
        try {
            gmSubscriptionsService.deleteSubscription(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Subscription deleted successfully");
            response.put("subscriptionId", id);

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete subscription: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get freeze history for a customer
     * GET /api/gmsubscriptions/{customerId}/freezes?branchId={branchId}
     */
    @Path("/{customerId}/freezes")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getFreezeHistory(
            @PathParam("customerId") Integer customerId,
            @QueryParam("branchId") Integer branchId) {
        try {
            List<GmFreezeDto> freezes = gmFreezeService.getFreezesByCustomer(customerId, branchId);
            return Response.ok(freezes).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get freeze history: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create a freeze record
     * POST /api/gmsubscriptions/{customerId}/freeze
     */
    @Transactional
    @Path("/{customerId}/freeze")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createFreeze(
            @PathParam("customerId") Integer customerId,
            FreezeSaveRequest request) {
        try {
            GmFreezeDto freezeDto = request.getFreezeDto();
//            freezeDto.setCustomerId(customerId); // here

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            GmFreezeDto savedFreeze = gmFreezeService.saveFreeze(freezeDto, user);
            return Response.status(Response.Status.CREATED).entity(savedFreeze).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to create freeze: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Add detail item to subscription
     * POST /api/gmsubscriptions/{id}/details
     */
    @Transactional
    @Path("/{id}/details")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addDetail(
            @PathParam("id") Integer subscriptionId,
            DetailRequest request) {
        try {
            GmSubscriptionsDetailDTO detail = gmGlobalService.addSubscriptionDetail(
                    subscriptionId, request.getDetail(), request.getIndex());

            return Response.status(Response.Status.CREATED).entity(detail).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to add detail: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete detail item from subscription
     * DELETE /api/gmsubscriptions/{id}/details/{index}
     */
    @Transactional
    @Path("/{id}/details/{index}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteDetail(
            @PathParam("id") Integer subscriptionId,
            @PathParam("index") Integer index) {
        try {
            gmGlobalService.deleteSubscriptionDetail(subscriptionId, index);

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
     * Transfer subscription to another customer
     * POST /api/gmsubscriptions/transfer
     */
    @Transactional
    @Path("/transfer")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response transferSubscription(TransferRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            gmMovementService.transferSubscription(
                    request.getSubscriptionId(),
                    request.getTargetCustomerId(),
                    user);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Subscription transferred successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to transfer subscription: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get gym items/packages
     * GET /api/gmsubscriptions/items?branchId={branchId}
     */
    @Path("/items")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getGymItems(@QueryParam("branchId") Integer branchId) {
        try {
            List<GmItemDTO> items = gmItemService.getItemsByBranch(branchId);
            return Response.ok(items).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get gym items: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get customers for subscription
     * GET /api/gmsubscriptions/customers?branchId={branchId}
     */
    @Path("/customers")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCustomers(@QueryParam("branchId") Integer branchId) {
        try {
            List<InvOrganizationSiteDTO> customers = organizationSiteService.getCustomersByBranch(branchId);
            return Response.ok(customers).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get customers: " + e.getMessage()))
                    .build();
        }
    }

    // Helper method
    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> error = new HashMap<>();
        error.put("success", false);
        error.put("message", message);
        return error;
    }

    // Request DTOs
    public static class SubscriptionSaveRequest {
        private GmSubscriptionsDTO subscriptionDTO;
        private Integer userId;

        public GmSubscriptionsDTO getSubscriptionDTO() {
            return subscriptionDTO;
        }

        public void setSubscriptionDTO(GmSubscriptionsDTO subscriptionDTO) {
            this.subscriptionDTO = subscriptionDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }

    public static class FreezeSaveRequest {
        private GmFreezeDto freezeDto;
        private Integer userId;

        public GmFreezeDto getFreezeDto() {
            return freezeDto;
        }

        public void setFreezeDto(GmFreezeDto freezeDto) {
            this.freezeDto = freezeDto;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }

    public static class DetailRequest {
        private GmSubscriptionsDetailDTO detail;
        private Integer index;

        public GmSubscriptionsDetailDTO getDetail() {
            return detail;
        }

        public void setDetail(GmSubscriptionsDetailDTO detail) {
            this.detail = detail;
        }

        public Integer getIndex() {
            return index;
        }

        public void setIndex(Integer index) {
            this.index = index;
        }
    }

    public static class TransferRequest {
        private Integer subscriptionId;
        private Integer targetCustomerId;
        private Integer userId;

        public Integer getSubscriptionId() {
            return subscriptionId;
        }

        public void setSubscriptionId(Integer subscriptionId) {
            this.subscriptionId = subscriptionId;
        }

        public Integer getTargetCustomerId() {
            return targetCustomerId;
        }

        public void setTargetCustomerId(Integer targetCustomerId) {
            this.targetCustomerId = targetCustomerId;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }
}
