package com.isag.rest.closemonth;

import com.isag.businessservice.CloseAndSaveMonthService;
import com.isag.businessservice.GlYearService;
import com.isag.businessservice.BranchService;
import com.isag.dto.CloseAndSaveMonthDTO;
import com.isag.dto.GlYearDTO;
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
 * REST Resource for Fiscal Month Closing
 */
@Path("/close-month")
public class CloseMonthResource {

    @EJB
    private CloseAndSaveMonthService closeAndSaveMonthService;

    @EJB
    private GlYearService glYearService;

    @EJB
    private BranchService branchService;

    /**
     * Get all closures by branch
     * GET /api/close-month/branch/{branchId}
     */
    @Path("/branch/{branchId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getClosuresByBranch(@PathParam("branchId") Integer branchId) {
        try {
            List<CloseAndSaveMonthDTO> closures = closeAndSaveMonthService.findByBranch(branchId);
            return Response.ok(closures).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get closures: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get closure by ID
     * GET /api/close-month/{id}
     */
    @Path("/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getClosure(@PathParam("id") Integer id) {
        try {
            CloseAndSaveMonthDTO closure = closeAndSaveMonthService.findById(id);
            if (closure == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Closure not found"))
                        .build();
            }
            return Response.ok(closure).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get closure: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get GL years for dropdown
     * GET /api/close-month/glyears/{branchId}
     */
    @Path("/glyears/{branchId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getGlYears(@PathParam("branchId") Integer branchId) {
        try {
            List<GlYearDTO> glYears = glYearService.findByBranch(branchId);
            return Response.ok(glYears).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get GL years: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create new month closure
     * POST /api/close-month
     */
    @Transactional
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createClosure(CloseMonthRequest request) { // here
        try {
            // Validate for duplicate
            boolean exists = closeAndSaveMonthService.existsByMonthAndYearAndBranch(
                    request.getClosureDTO().getMonthNumber(),
                    null,
                    request.getClosureDTO().getBranchId());

            if (exists) {
                return Response.status(Response.Status.CONFLICT)
                        .entity(createErrorResponse("Month closure already exists for this period"))
                        .build();
            }

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            CloseAndSaveMonthDTO savedClosure = closeAndSaveMonthService.save(
                    request.getClosureDTO(), user);

            return Response.status(Response.Status.CREATED).entity(savedClosure).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to create closure: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Update month closure
     * PUT /api/close-month/{id}
     */
    @Transactional
    @Path("/{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateClosure(
            @PathParam("id") Integer id,
            CloseMonthRequest request) {
        try {
            CloseAndSaveMonthDTO closureDTO = request.getClosureDTO();
            closureDTO.setId(id);

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            CloseAndSaveMonthDTO updatedClosure = closeAndSaveMonthService.update(
                    closureDTO, user);

            return Response.ok(updatedClosure).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to update closure: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete month closure
     * DELETE /api/close-month/{id}
     */
    @Transactional
    @Path("/{id}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteClosure(@PathParam("id") Integer id) {
        try {
            closeAndSaveMonthService.delete(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Closure deleted successfully");
            response.put("closureId", id);

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete closure: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Validate duplicate closure
     * POST /api/close-month/validate
     */
    @Path("/validate")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response validateDuplicate(ValidationRequest request) {
        try {
            boolean exists = closeAndSaveMonthService.existsByMonthAndYearAndBranch(
                    request.getMonthNumber(),
                    request.getYearId(),
                    request.getBranchId());

            Map<String, Object> response = new HashMap<>();
            response.put("exists", exists);
            response.put("message", exists ? "Closure already exists" : "Closure is unique");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to validate: " + e.getMessage()))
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
    public static class CloseMonthRequest {
        private CloseAndSaveMonthDTO closureDTO;
        private Integer userId;

        public CloseAndSaveMonthDTO getClosureDTO() {
            return closureDTO;
        }

        public void setClosureDTO(CloseAndSaveMonthDTO closureDTO) {
            this.closureDTO = closureDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }

    public static class ValidationRequest {
        private Integer monthNumber;
        private Integer yearId;
        private Integer branchId;

        public Integer getMonthNumber() {
            return monthNumber;
        }

        public void setMonthNumber(Integer monthNumber) {
            this.monthNumber = monthNumber;
        }

        public Integer getYearId() {
            return yearId;
        }

        public void setYearId(Integer yearId) {
            this.yearId = yearId;
        }

        public Integer getBranchId() {
            return branchId;
        }

        public void setBranchId(Integer branchId) {
            this.branchId = branchId;
        }
    }
}
