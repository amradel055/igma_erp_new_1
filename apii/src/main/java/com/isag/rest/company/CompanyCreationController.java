package com.isag.rest.company;

import com.isag.businessservice.CompanyCreationService;
import com.isag.dto.CompanyCreationRequest;
import com.isag.dto.CompanyCreationResponse;

import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * REST Controller for Company Creation
 * Provides endpoint to create a complete company setup with all required data
 */
@Path("/company")
public class CompanyCreationController {

    @EJB
    private CompanyCreationService companyCreationService;

    /**
     * Create a new company with complete setup
     *
     * POST /api/company/create
     *
     * Request Body Example:
     * {
     *   "companyName": "جمعية البر و التقوي الخيرية بسخا",
     *   "companyNameEn": "Taqwa",
     *   "companyCode": "ber",
     *   "branchName": "جمعية البر و التقوي الخيرية بسخا",
     *   "adminUsername": "admin",
     *   "adminPassword": "admin123",
     *   "adminName": "مدير النظام",
     *   "createdBy": 4
     * }
     *
     * @param request Company creation request with all required parameters
     * @return CompanyCreationResponse with all created entity IDs
     */
    @Transactional
    @Path("/create")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createCompany(CompanyCreationRequest request) {
        try {
            CompanyCreationResponse response = companyCreationService.createCompany(request);
            return Response.status(Response.Status.CREATED).entity(response).build();
        } catch (Exception e) {
            CompanyCreationResponse errorResponse = new CompanyCreationResponse();
            errorResponse.setSuccess(false);
            errorResponse.setMessage("Failed to create company: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(errorResponse).build();
        }
    }

    /**
     * Delete a company and all related data
     * WARNING: This permanently deletes ALL data for the specified company
     * This action CANNOT be undone!
     *
     * DELETE /api/company/delete/{companyId}
     *
     * @param companyId The ID of the company to delete
     * @return Deletion result with counts of deleted records
     */
    @Transactional
    @Path("/delete/{companyId}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteCompany(@PathParam("companyId") Integer companyId) {
        try {
            java.util.Map<String, Object> result = companyCreationService.deleteCompany(companyId);
            return Response.ok(result).build();
        } catch (Exception e) {
            java.util.Map<String, Object> errorResponse = new java.util.HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Failed to delete company: " + e.getMessage());
            errorResponse.put("companyId", companyId);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(errorResponse).build();
        }
    }

    /**
     * Health check endpoint
     */
    @Path("/health")
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Response health() {
        return Response.ok("Company Creation API is running").build();
    }
}
