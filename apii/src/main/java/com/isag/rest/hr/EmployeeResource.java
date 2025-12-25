package com.isag.rest.hr;

import com.igma.reports.searchBean.EmployeeReportSearchBean;
import com.isag.businessservice.*;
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
 * REST Resource for HR Employee Management
 */
@Path("/employees")
public class EmployeeResource {

    @EJB
    private EmployeeService employeeService;

    @EJB
    private HrSponsorService hrSponsorService;

    @EJB
    private HrEmployeeFellowsService hrEmployeeFellowsService;

    @EJB
    private HrEmpQualificationsService hrEmpQualificationsService;

    /**
     * Get all employees by company
     * GET /api/employees/company/{companyId}
     * @param companyId
     * @return 
     */
    @Path("/company/{companyId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEmployeesByCompany(@PathParam("companyId") Integer companyId) {
        try {
            List<EmployeeDTO> employees = employeeService.getAllEmployeesListByCompanyId(companyId);
            return Response.ok(employees).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get employees: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get all employees by branch
     * GET /api/employees/branch/{branchId}
     * @param branchId
     * @return 
     */
    @Path("/branch/{branchId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEmployeesByBranch(@PathParam("branchId") Integer branchId) {
        try {
            List<EmployeeDTO> employees = employeeService.getAllEmployeesListByCompanyId(null, branchId);
            return Response.ok(employees).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get employees: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get employee by ID with full details
     * GET /api/employees/{id}
     * @param id
     * @return 
     */
    @Path("/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEmployee(@PathParam("id") Integer id) {
        try {
            EmployeeDTO employee = employeeService.findEmployeeId(id);
            if (employee == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Employee not found"))
                        .build();
            }
            return Response.ok(employee).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get employee: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get employee by type
     * GET /api/employees/{id}/types/{type}
     * type: 1=rem, 2=drivers
     * @param id
     * @param type
     * @return 
     */
    @Path("/{id}/types/{type}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEmployeeByType(
            @PathParam("id") Integer id,
            @PathParam("type") Integer type) {
        try {
            EmployeeDTO employee = employeeService.findByIdAndType(id, type);
            if (employee == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Employee not found"))
                        .build();
            }
            return Response.ok(employee).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get employee: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create new employee with nested fellows and qualifications
     * POST /api/employees
     * @param request
     * @return 
     */
    @Transactional
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createEmployee(EmployeeRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            EmployeeDTO savedEmployee = employeeService.addEmployee(
                    request.getEmployeeDTO(), user);

            return Response.status(Response.Status.CREATED).entity(savedEmployee).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to create employee: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Update employee
     * PUT /api/employees/{id}
     * @param id
     * @param request
     * @return 
     */
    @Transactional
    @Path("/{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateEmployee(
            @PathParam("id") Integer id,
            EmployeeRequest request) {
        try {
            EmployeeDTO employeeDTO = request.getEmployeeDTO();
            employeeDTO.setId(id);

            EmployeeDTO updatedEmployee = employeeService.updateEmployee(employeeDTO);
            return Response.ok(updatedEmployee).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to update employee: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete employee
     * POST /api/employees/delete
     * @param request
     * @return 
     */
    @Transactional
    @POST
    @Path("/delete")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteEmployee(EmployeeRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            employeeService.deleteEmployee(request.getEmployeeDTO(), user);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Employee deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete employee: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Add fellow to employee
     * POST /api/employees/{empId}/fellows
     * @param empId
     * @param request
     * @return 
     */
    @Transactional
    @Path("/{empId}/fellows")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addFellow(
            @PathParam("empId") Integer empId,
            FellowRequest request) {
        try {
            HrEmployeeFellowsDTO fellowDTO = request.getFellowDTO();
            fellowDTO.setEmployeeId(empId);

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            HrEmployeeFellowsDTO savedFellow = hrEmployeeFellowsService.save(fellowDTO, user);
            return Response.status(Response.Status.CREATED).entity(savedFellow).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to add fellow: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete fellow
     * DELETE /api/employees/fellows/{fellowId}
     * @param fellowId
     * @return 
     */
    @Transactional
    @Path("/fellows/{fellowId}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteFellow(@PathParam("fellowId") Integer fellowId) {
        try {
            hrEmployeeFellowsService.delete(fellowId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Fellow deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete fellow: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Add qualification to employee
     * POST /api/employees/{empId}/qualifications
     * @param empId
     * @param request
     * @return 
     */
    @Transactional
    @Path("/{empId}/qualifications")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addQualification(
            @PathParam("empId") Integer empId,
            QualificationRequest request) {
        try {
            HrEmpQualificationsDTO qualDTO = request.getQualificationDTO();
            qualDTO.setEmployeeId(empId);

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            HrEmpQualificationsDTO savedQual = hrEmpQualificationsService.save(qualDTO, user);
            return Response.status(Response.Status.CREATED).entity(savedQual).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to add qualification: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete qualification
     * DELETE /api/employees/qualifications/{qualId}
     * @param qualId
     * @return 
     */
    @Transactional
    @Path("/qualifications/{qualId}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteQualification(@PathParam("qualId") Integer qualId) {
        try {
            hrEmpQualificationsService.delete(qualId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Qualification deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete qualification: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get sponsors for dropdown
     * GET /api/employees/sponsors/{branchId}
     * @param branchId
     * @return 
     */
    @Path("/sponsors/{branchId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSponsors(@PathParam("branchId") Integer branchId) {
        try {
            List<HrSponsorDTO> sponsors = hrSponsorService.findByBranch(branchId);
            return Response.ok(sponsors).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get sponsors: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create sponsor (inline from employee form)
     * POST /api/employees/sponsors
     * @param request
     * @return 
     */
    @Transactional
    @Path("/sponsors")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createSponsor(SponsorRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            HrSponsorDTO savedSponsor = hrSponsorService.save(request.getSponsorDTO(), user);
            return Response.status(Response.Status.CREATED).entity(savedSponsor).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to create sponsor: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Search employees for reporting
     * POST /api/employees/report/search
     * @param searchBean
     * @return 01023021892
     */
    @Path("/report/search")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response searchEmployees(EmployeeReportSearchBean searchBean) {
        try {
            List<EmployeeDTO> employees = employeeService.searchForReport(searchBean);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", employees);
            response.put("count", employees.size());

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to search employees: " + e.getMessage()))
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
    public static class EmployeeRequest {
        private EmployeeDTO employeeDTO;
        private Integer userId;

        public EmployeeDTO getEmployeeDTO() {
            return employeeDTO;
        }

        public void setEmployeeDTO(EmployeeDTO employeeDTO) {
            this.employeeDTO = employeeDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }

    public static class FellowRequest {
        private HrEmployeeFellowsDTO fellowDTO;
        private Integer userId;

        public HrEmployeeFellowsDTO getFellowDTO() {
            return fellowDTO;
        }

        public void setFellowDTO(HrEmployeeFellowsDTO fellowDTO) {
            this.fellowDTO = fellowDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }

    public static class QualificationRequest {
        private HrEmpQualificationsDTO qualificationDTO;
        private Integer userId;

        public HrEmpQualificationsDTO getQualificationDTO() {
            return qualificationDTO;
        }

        public void setQualificationDTO(HrEmpQualificationsDTO qualificationDTO) {
            this.qualificationDTO = qualificationDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }

    public static class SponsorRequest {
        private HrSponsorDTO sponsorDTO;
        private Integer userId;

        public HrSponsorDTO getSponsorDTO() {
            return sponsorDTO;
        }

        public void setSponsorDTO(HrSponsorDTO sponsorDTO) {
            this.sponsorDTO = sponsorDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }
}
