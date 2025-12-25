package com.isag.rest.branch;

import com.isag.businessservice.BranchService;
import com.isag.businessservice.CompanyService;
import com.isag.entity.Branch;
import com.isag.entity.IsagCompany;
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
 * REST Resource for Branch Management
 */
@Path("/branches")
public class BranchResource {

    @EJB
    private BranchService branchService;

    @EJB
    private CompanyService companyService;

    /**
     * Get all branches by company
     * GET /api/branches/company/{companyId}
     */
    @Path("/company/{companyId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getBranchesByCompany(@PathParam("companyId") Integer companyId) {
        try {
            List<Branch> branches = branchService.getAllBranchByCompanyId(companyId);
            return Response.ok(branches).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get branches: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get branch by ID
     * GET /api/branches/{id}
     */
    @Path("/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getBranch(@PathParam("id") Integer id) {
        try {
            Branch branch = branchService.findBranch(id);
            if (branch == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Branch not found"))
                        .build();
            }
            return Response.ok(branch).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get branch: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create new branch
     * POST /api/branches
     */
    @Transactional
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createBranch(BranchRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            Branch savedBranch = branchService.addBranch(request.getBranch(), user);
            return Response.status(Response.Status.CREATED).entity(savedBranch).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to create branch: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Update branch
     * PUT /api/branches/{id}
     */
    @Transactional
    @Path("/{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateBranch(
            @PathParam("id") Integer id,
            BranchRequest request) {
        try {
            Branch branch = request.getBranch();
            branch.setId(id);

            Branch updatedBranch = branchService.updateBranch(branch);
            return Response.ok(updatedBranch).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to update branch: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete branch
     * POST /api/branches/delete
     */
    @Transactional
    @POST
    @Path("/delete")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteBranch(BranchRequest request) {
        try {
            branchService.deleteBranch(request.getBranch());

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Branch deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete branch: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get all companies
     * GET /api/branches/companies
     */
    @Path("/companies")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllCompanies() {
        try {
            List<IsagCompany> companies = companyService.findAll();
            return Response.ok(companies).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get companies: " + e.getMessage()))
                    .build();
        }
    }

    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> error = new HashMap<>();
        error.put("success", false);
        error.put("message", message);
        return error;
    }

    // Request DTO
    public static class BranchRequest {
        private Branch branch;
        private Integer userId;

        public Branch getBranch() {
            return branch;
        }

        public void setBranch(Branch branch) {
            this.branch = branch;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }
}
