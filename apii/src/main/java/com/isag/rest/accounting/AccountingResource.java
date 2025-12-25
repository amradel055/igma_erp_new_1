package com.isag.rest.accounting;

import com.isag.businessservice.*;
import com.isag.dto.*;
import com.isag.entity.HosCheckUp;
import com.isag.entity.HosCheckUpDetail;
import com.isag.entity.IsagUser;
import com.isag.views.ChangePriceView;

import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ws.rs.Path;

/**
 * REST Resource for Accounting Operations
 * Handles ChangePr ice, CreateAccount, AnnualClosing, and CheckUp
 */
@javax.ws.rs.Path("/accounting")
public class AccountingResource {

    @EJB
    private ChangePriceViewService changePriceViewService;

    @EJB
    private GlAccountService glAccountService;

    @EJB
    private GlAnnualClosingService glAnnualClosingService;

    @EJB
    private CheckUpService checkUpService;

    // @EJB
    // private HosCheckingUpService hosCheckingUpService; // Service doesn't exist

    // ==================== CHANGE PRICE ====================

    /**
     * Get all price changes by branch
     * GET /api/accounting/changeprice/branch/{branchId}
     */
    @Path("/changeprice/branch/{branchId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getChangePriceViews(@PathParam("branchId") Integer branchId) {
        try {
            List<ChangePriceView> priceChanges = changePriceViewService.getAllChangePriceViewByBranchId(branchId);
            return Response.ok(priceChanges).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get price changes: " + e.getMessage()))
                    .build();
        }
    }

    // ==================== CREATE GL ACCOUNT ====================

    /**
     * Get all GL accounts by company
     * GET /api/accounting/accounts/company/{companyId}
     */
    @Path("/accounts/company/{companyId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getGlAccounts(@PathParam("companyId") Integer companyId) {
        try {
            List<GlAccountDTO> accounts = glAccountService.findByCompany(companyId);
            return Response.ok(accounts).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get GL accounts: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get GL account by ID
     * GET /api/accounting/accounts/{id}
     */
    @Path("/accounts/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getGlAccount(@PathParam("id") Integer id) {
        try {
            GlAccountDTO account = glAccountService.findById(id);
            if (account == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("GL account not found"))
                        .build();
            }
            return Response.ok(account).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get GL account: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create new GL account
     * POST /api/accounting/accounts
     */
    @Transactional
    @Path("/accounts")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createGlAccount(GlAccountRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            GlAccountDTO saved = glAccountService.save(request.getAccountDTO(), user);
            return Response.status(Response.Status.CREATED).entity(saved).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to create GL account: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Update GL account
     * PUT /api/accounting/accounts/{id}
     */
    @Transactional
    @Path("/accounts/{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateGlAccount(
            @PathParam("id") Integer id,
            GlAccountRequest request) {
        try {
            GlAccountDTO accountDTO = request.getAccountDTO();
            accountDTO.setId(id);

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            GlAccountDTO updated = glAccountService.update(accountDTO, user);
            return Response.ok(updated).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to update GL account: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete GL account
     * DELETE /api/accounting/accounts/{id}
     */
    @Transactional
    @Path("/accounts/{id}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteGlAccount(@PathParam("id") Integer id) {
        try {
            glAccountService.delete(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "GL account deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete GL account: " + e.getMessage()))
                    .build();
        }
    }

    // ==================== ANNUAL CLOSING ====================

    /**
     * Execute annual closing for accounts
     * POST /api/accounting/annual-closing
     */
    @Transactional
    @Path("/annual-closing")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response executeAnnualClosing(AnnualClosingRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            // AnnualClosingAccountsBean result = glAnnualClosingService.executeClosing(
            //         request.getClosingData(), user);
            Object result = glAnnualClosingService.executeClosing(request.getClosingData(), user);

            return Response.ok(result).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to execute annual closing: " + e.getMessage()))
                    .build();
        }
    }

    // ==================== HEALTH CHECKUP ====================

    /**
     * Get all checkups by company
     * GET /api/accounting/checkups/company/{companyId}
     */
    @Path("/checkups/company/{companyId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCheckUpsByCompany(@PathParam("companyId") Integer companyId) {
        try {
            List<HosCheckUp> checkUps = checkUpService.getALLHosCheckUpByCompanyId(companyId);
            return Response.ok(checkUps).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get checkups: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get settlement checkups by branch
     * GET /api/accounting/checkups/settlement/branch/{branchId}
     */
    @Path("/checkups/settlement/branch/{branchId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSettlementCheckUps(@PathParam("branchId") Integer branchId) {
        try {
            List<HosCheckUp> checkUps = checkUpService.getALLHosCheckUpSettlmentByBranchId(branchId);
            return Response.ok(checkUps).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get settlement checkups: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get checkup by ID
     * GET /api/accounting/checkups/{id}
     */
    @Path("/checkups/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCheckUp(@PathParam("id") Integer id) {
        try {
            HosCheckUp checkUp = checkUpService.findHosCheckUpById(id);
            if (checkUp == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Checkup not found"))
                        .build();
            }
            return Response.ok(checkUp).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get checkup: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create or update checkup
     * POST /api/accounting/checkups
     */
    @Transactional
    @Path("/checkups")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveCheckUp(CheckUpRequest request) {
        try {
            HosCheckUp saved = checkUpService.addHosCheckUp(
                    request.getCheckUp(),
                    request.getCheckUpDetails(),
                    request.getDeletedCheckUpDetails());
            return Response.status(Response.Status.CREATED).entity(saved).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to save checkup: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete checkup
     * POST /api/accounting/checkups/delete
     */
    @Transactional
    @POST
    @Path("/checkups/delete")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteCheckUp(CheckUpRequest request) {
        try {
            checkUpService.deleteHosCheckUp(request.getCheckUp());

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Checkup deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete checkup: " + e.getMessage()))
                    .build();
        }
    }

    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> error = new HashMap<>();
        error.put("success", false);
        error.put("message", message);
        return error;
    }

    // Request DTOs
    public static class GlAccountRequest {
        private GlAccountDTO accountDTO;
        private Integer userId;

        public GlAccountDTO getAccountDTO() {
            return accountDTO;
        }

        public void setAccountDTO(GlAccountDTO accountDTO) {
            this.accountDTO = accountDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }

    public static class AnnualClosingRequest {
        private Object closingData; // Use Object since the actual bean type is unknown
        private Integer userId;

        public Object getClosingData() {
            return closingData;
        }

        public void setClosingData(Object closingData) {
            this.closingData = closingData;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }

    public static class CheckUpRequest {
        private HosCheckUp checkUp;
        private List<HosCheckUpDetail> checkUpDetails;
        private List<HosCheckUpDetail> deletedCheckUpDetails;

        public HosCheckUp getCheckUp() {
            return checkUp;
        }

        public void setCheckUp(HosCheckUp checkUp) {
            this.checkUp = checkUp;
        }

        public List<HosCheckUpDetail> getCheckUpDetails() {
            return checkUpDetails;
        }

        public void setCheckUpDetails(List<HosCheckUpDetail> checkUpDetails) {
            this.checkUpDetails = checkUpDetails;
        }

        public List<HosCheckUpDetail> getDeletedCheckUpDetails() {
            return deletedCheckUpDetails;
        }

        public void setDeletedCheckUpDetails(List<HosCheckUpDetail> deletedCheckUpDetails) {
            this.deletedCheckUpDetails = deletedCheckUpDetails;
        }
    }
}
