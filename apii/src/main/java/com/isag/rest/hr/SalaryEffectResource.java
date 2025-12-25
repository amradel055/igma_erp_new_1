package com.isag.rest.hr;

import com.isag.businessservice.HrSalaryEffectService;
import com.isag.businessservice.HrSalaryEffectTypeService;
import com.isag.dto.HrSalaryEffectDTO;
import com.isag.dto.HrSalaryEffectTypeDTO;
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
 * REST Resource for Salary Effects and Types
 */
@Path("/salary-effects")
public class SalaryEffectResource {

    @EJB
    private HrSalaryEffectService hrSalaryEffectService;

    @EJB
    private HrSalaryEffectTypeService hrSalaryEffectTypeService;

    /**
     * Get all salary effects by company
     * GET /api/salary-effects/company/{companyId}
     */
    @Path("/company/{companyId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSalaryEffectsByCompany(@PathParam("companyId") Integer companyId) {
        try {
            List<HrSalaryEffectDTO> salaryEffects = hrSalaryEffectService.findByCompany(companyId);
            return Response.ok(salaryEffects).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get salary effects: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get salary effect by ID
     * GET /api/salary-effects/{id}
     */
    @Path("/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSalaryEffect(@PathParam("id") Integer id) {
        try {
            HrSalaryEffectDTO salaryEffect = hrSalaryEffectService.findSalaryEffect(id);
            if (salaryEffect == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Salary effect not found"))
                        .build();
            }
            return Response.ok(salaryEffect).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get salary effect: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create or update salary effect
     * POST /api/salary-effects
     */
    @Transactional
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveSalaryEffect(SalaryEffectRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            HrSalaryEffectDTO savedEffect = hrSalaryEffectService.addSalaryEffectType(
                    request.getSalaryEffectDTO(), user);

            if (savedEffect.getMsg() != null && !savedEffect.getMsg().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(createErrorResponse(savedEffect.getMsg()))
                        .build();
            }

            return Response.status(Response.Status.CREATED).entity(savedEffect).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to save salary effect: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete salary effect
     * DELETE /api/salary-effects/{id}
     */
    @Transactional
    @Path("/{id}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteSalaryEffect(@PathParam("id") Integer id) {
        try {
            hrSalaryEffectService.delete(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Salary effect deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete salary effect: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get all salary effect types by company
     * GET /api/salary-effects/types/company/{companyId}
     */
    @Path("/types/company/{companyId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSalaryEffectTypes(@PathParam("companyId") Integer companyId) {
        try {
            List<HrSalaryEffectTypeDTO> types = hrSalaryEffectTypeService.findByCompany(companyId);
            return Response.ok(types).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get salary effect types: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create or update salary effect type
     * POST /api/salary-effects/types
     */
    @Transactional
    @Path("/types")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveSalaryEffectType(SalaryEffectTypeRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            HrSalaryEffectTypeDTO savedType = hrSalaryEffectTypeService.save(
                    request.getSalaryEffectTypeDTO(), user);

            return Response.status(Response.Status.CREATED).entity(savedType).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to save salary effect type: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete salary effect type
     * DELETE /api/salary-effects/types/{id}
     */
    @Transactional
    @Path("/types/{id}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteSalaryEffectType(@PathParam("id") Integer id) {
        try {
            hrSalaryEffectTypeService.delete(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Salary effect type deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete salary effect type: " + e.getMessage()))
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
    public static class SalaryEffectRequest {
        private HrSalaryEffectDTO salaryEffectDTO;
        private Integer userId;

        public HrSalaryEffectDTO getSalaryEffectDTO() {
            return salaryEffectDTO;
        }

        public void setSalaryEffectDTO(HrSalaryEffectDTO salaryEffectDTO) {
            this.salaryEffectDTO = salaryEffectDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }

    public static class SalaryEffectTypeRequest {
        private HrSalaryEffectTypeDTO salaryEffectTypeDTO;
        private Integer userId;

        public HrSalaryEffectTypeDTO getSalaryEffectTypeDTO() {
            return salaryEffectTypeDTO;
        }

        public void setSalaryEffectTypeDTO(HrSalaryEffectTypeDTO salaryEffectTypeDTO) {
            this.salaryEffectTypeDTO = salaryEffectTypeDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }
}
