package com.isag.rest.hr;

import com.isag.businessservice.DepartmentService;
import com.isag.dto.DepartmentDTO;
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
 * REST Resource for HR Department Management
 */
@Path("/departments")
public class DepartmentResource {

    @EJB
    private DepartmentService departmentService;

    /**
     * Get all departments by branch
     * GET /api/departments/branch/{branchId}
     */
    @Path("/branch/{branchId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDepartmentsByBranch(@PathParam("branchId") Integer branchId) {
        try {
            List<DepartmentDTO> departments = departmentService.getAllDepartmentsListByBranchId(branchId);
            return Response.ok(departments).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get departments: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get all departments by company
     * GET /api/departments/company/{companyId}
     */
    @Path("/company/{companyId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDepartmentsByCompany(@PathParam("companyId") Integer companyId) {
        try {
            List<DepartmentDTO> departments = departmentService.getDepartmentsListByCompanyId(companyId);
            return Response.ok(departments).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get departments: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get department by ID
     * GET /api/departments/{id}
     */
    @Path("/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDepartment(@PathParam("id") Integer id) {
        try {
            DepartmentDTO department = departmentService.findDepartment(id);
            if (department == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Department not found"))
                        .build();
            }
            return Response.ok(department).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get department: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create new department
     * POST /api/departments
     */
    @Transactional
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createDepartment(DepartmentRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            DepartmentDTO savedDepartment = departmentService.addDepartment(request.getDepartmentDTO(), user);
            return Response.status(Response.Status.CREATED).entity(savedDepartment).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to create department: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Update department
     * PUT /api/departments/{id}
     */
    @Transactional
    @Path("/{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateDepartment(
            @PathParam("id") Integer id,
            DepartmentRequest request) {
        try {
            DepartmentDTO departmentDTO = request.getDepartmentDTO();
            departmentDTO.setId(id);

            DepartmentDTO updatedDepartment = departmentService.updateDepartment(departmentDTO);
            return Response.ok(updatedDepartment).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to update department: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete department
     * POST /api/departments/delete
     */
    @Transactional
    @POST
    @Path("/delete")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteDepartment(DepartmentRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            departmentService.deleteDepartment(request.getDepartmentDTO(), user);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Department deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete department: " + e.getMessage()))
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
    public static class DepartmentRequest {
        private DepartmentDTO departmentDTO;
        private Integer userId;

        public DepartmentDTO getDepartmentDTO() {
            return departmentDTO;
        }

        public void setDepartmentDTO(DepartmentDTO departmentDTO) {
            this.departmentDTO = departmentDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }
}
