//package com.isag.rest.settings;
//
//import com.isag.businessservice.*;
//import com.isag.dto.*;
//import com.isag.entity.*;
//
//import javax.ejb.EJB;
//import javax.transaction.Transactional;
//import javax.ws.rs.*;
//import javax.ws.rs.core.MediaType;
//import javax.ws.rs.core.Response;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
///**
// * REST Resource for System Settings
// * Handles AccountsSystemSettings, AdminUnits, and CostCenter
// */
//@Path("/settings")
//public class SystemSettingsResource {
//
//    @EJB
//    private AccountsSystemSettingsService accountsSystemSettingsService;
//
//    @EJB
//    private AdminUnitService adminUnitService;
//
//    @EJB
//    private CostCenterService costCenterService;
//
//    // ==================== ACCOUNTS SYSTEM SETTINGS ====================
//
//    /**
//     * Get accounts system settings by company
//     * GET /api/settings/accounts/{companyId}
//     */
//    @Path("/accounts/{companyId}")
//    @GET
//    @Produces(MediaType.APPLICATION_JSON)
//    public Response getAccountsSettings(@PathParam("companyId") Integer companyId) {
//        try {
//            AccountsSystemSettings settings = accountsSystemSettingsService.findByCompany(companyId);
//            return Response.ok(settings).build();
//        } catch (Exception e) {
//            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                    .entity(createErrorResponse("Failed to get accounts settings: " + e.getMessage()))
//                    .build();
//        }
//    }
//
//    /**
//     * Update accounts system settings
//     * PUT /api/settings/accounts
//     */
//    @Transactional
//    @Path("/accounts")
//    @PUT
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    public Response updateAccountsSettings(AccountsSettingsRequest request) {
//        try {
//            IsagUser user = new IsagUser();
//            user.setId(request.getUserId());
//
//            AccountsSystemSettings updated = accountsSystemSettingsService.save(
//                    request.getSettings(), user);
//
//            return Response.ok(updated).build();
//        } catch (Exception e) {
//            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                    .entity(createErrorResponse("Failed to update accounts settings: " + e.getMessage()))
//                    .build();
//        }
//    }
//
//    // ==================== ADMIN UNITS ====================
//
//    /**
//     * Get all admin units by company
//     * GET /api/settings/adminunits/company/{companyId}
//     */
//    @Path("/adminunits/company/{companyId}")
//    @GET
//    @Produces(MediaType.APPLICATION_JSON)
//    public Response getAdminUnits(@PathParam("companyId") Integer companyId) {
//        try {
//            List<AdminUnitDTO> adminUnits = adminUnitService.findByCompany(companyId);
//            return Response.ok(adminUnits).build();
//        } catch (Exception e) {
//            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                    .entity(createErrorResponse("Failed to get admin units: " + e.getMessage()))
//                    .build();
//        }
//    }
//
//    /**
//     * Get admin unit by ID
//     * GET /api/settings/adminunits/{id}
//     */
//    @Path("/adminunits/{id}")
//    @GET
//    @Produces(MediaType.APPLICATION_JSON)
//    public Response getAdminUnit(@PathParam("id") Integer id) {
//        try {
//            AdminUnitDTO adminUnit = adminUnitService.findById(id);
//            if (adminUnit == null) {
//                return Response.status(Response.Status.NOT_FOUND)
//                        .entity(createErrorResponse("Admin unit not found"))
//                        .build();
//            }
//            return Response.ok(adminUnit).build();
//        } catch (Exception e) {
//            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                    .entity(createErrorResponse("Failed to get admin unit: " + e.getMessage()))
//                    .build();
//        }
//    }
//
//    /**
//     * Create or update admin unit
//     * POST /api/settings/adminunits
//     */
//    @Transactional
//    @Path("/adminunits")
//    @POST
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    public Response saveAdminUnit(AdminUnitRequest request) {
//        try {
//            IsagUser user = new IsagUser();
//            user.setId(request.getUserId());
//
//            AdminUnitDTO saved = adminUnitService.save(request.getAdminUnitDTO(), user);
//            return Response.status(Response.Status.CREATED).entity(saved).build();
//        } catch (Exception e) {
//            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                    .entity(createErrorResponse("Failed to save admin unit: " + e.getMessage()))
//                    .build();
//        }
//    }
//
//    /**
//     * Delete admin unit
//     * DELETE /api/settings/adminunits/{id}
//     */
//    @Transactional
//    @Path("/adminunits/{id}")
//    @DELETE
//    @Produces(MediaType.APPLICATION_JSON)
//    public Response deleteAdminUnit(@PathParam("id") Integer id) {
//        try {
//            adminUnitService.delete(id);
//
//            Map<String, Object> response = new HashMap<>();
//            response.put("success", true);
//            response.put("message", "Admin unit deleted successfully");
//
//            return Response.ok(response).build();
//        } catch (Exception e) {
//            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                    .entity(createErrorResponse("Failed to delete admin unit: " + e.getMessage()))
//                    .build();
//        }
//    }
//
//    // ==================== COST CENTER ====================
//
//    /**
//     * Get all cost centers by company
//     * GET /api/settings/costcenters/company/{companyId}
//     */
//    @Path("/costcenters/company/{companyId}")
//    @GET
//    @Produces(MediaType.APPLICATION_JSON)
//    public Response getCostCenters(@PathParam("companyId") Integer companyId) {
//        try {
//            List<CostCenterDTO> costCenters = costCenterService.findByCompany(companyId);
//            return Response.ok(costCenters).build();
//        } catch (Exception e) {
//            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                    .entity(createErrorResponse("Failed to get cost centers: " + e.getMessage()))
//                    .build();
//        }
//    }
//
//    /**
//     * Get cost center by ID
//     * GET /api/settings/costcenters/{id}
//     */
//    @Path("/costcenters/{id}")
//    @GET
//    @Produces(MediaType.APPLICATION_JSON)
//    public Response getCostCenter(@PathParam("id") Integer id) {
//        try {
//            CostCenterDTO costCenter = costCenterService.findById(id);
//            if (costCenter == null) {
//                return Response.status(Response.Status.NOT_FOUND)
//                        .entity(createErrorResponse("Cost center not found"))
//                        .build();
//            }
//            return Response.ok(costCenter).build();
//        } catch (Exception e) {
//            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                    .entity(createErrorResponse("Failed to get cost center: " + e.getMessage()))
//                    .build();
//        }
//    }
//
//    /**
//     * Create or update cost center
//     * POST /api/settings/costcenters
//     */
//    @Transactional
//    @Path("/costcenters")
//    @POST
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    public Response saveCostCenter(CostCenterRequest request) {
//        try {
//            IsagUser user = new IsagUser();
//            user.setId(request.getUserId());
//
//            CostCenterDTO saved = costCenterService.save(request.getCostCenterDTO(), user);
//            return Response.status(Response.Status.CREATED).entity(saved).build();
//        } catch (Exception e) {
//            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                    .entity(createErrorResponse("Failed to save cost center: " + e.getMessage()))
//                    .build();
//        }
//    }
//
//    /**
//     * Delete cost center
//     * DELETE /api/settings/costcenters/{id}
//     */
//    @Transactional
//    @Path("/costcenters/{id}")
//    @DELETE
//    @Produces(MediaType.APPLICATION_JSON)
//    public Response deleteCostCenter(@PathParam("id") Integer id) {
//        try {
//            costCenterService.delete(id);
//
//            Map<String, Object> response = new HashMap<>();
//            response.put("success", true);
//            response.put("message", "Cost center deleted successfully");
//
//            return Response.ok(response).build();
//        } catch (Exception e) {
//            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                    .entity(createErrorResponse("Failed to delete cost center: " + e.getMessage()))
//                    .build();
//        }
//    }
//
//    private Map<String, Object> createErrorResponse(String message) {
//        Map<String, Object> error = new HashMap<>();
//        error.put("success", false);
//        error.put("message", message);
//        return error;
//    }
//
//    // Request DTOs
//    public static class AccountsSettingsRequest {
//        private AccountsSystemSettings settings;
//        private Integer userId;
//
//        public AccountsSystemSettings getSettings() {
//            return settings;
//        }
//
//        public void setSettings(AccountsSystemSettings settings) {
//            this.settings = settings;
//        }
//
//        public Integer getUserId() {
//            return userId;
//        }
//
//        public void setUserId(Integer userId) {
//            this.userId = userId;
//        }
//    }
//
//    public static class AdminUnitRequest {
//        private AdminUnitDTO adminUnitDTO;
//        private Integer userId;
//
//        public AdminUnitDTO getAdminUnitDTO() {
//            return adminUnitDTO;
//        }
//
//        public void setAdminUnitDTO(AdminUnitDTO adminUnitDTO) {
//            this.adminUnitDTO = adminUnitDTO;
//        }
//
//        public Integer getUserId() {
//            return userId;
//        }
//
//        public void setUserId(Integer userId) {
//            this.userId = userId;
//        }
//    }
//
//    public static class CostCenterRequest {
//        private CostCenterDTO costCenterDTO;
//        private Integer userId;
//
//        public CostCenterDTO getCostCenterDTO() {
//            return costCenterDTO;
//        }
//
//        public void setCostCenterDTO(CostCenterDTO costCenterDTO) {
//            this.costCenterDTO = costCenterDTO;
//        }
//
//        public Integer getUserId() {
//            return userId;
//        }
//
//        public void setUserId(Integer userId) {
//            this.userId = userId;
//        }
//    }
//}
