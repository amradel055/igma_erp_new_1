package com.isag.rest.crm;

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
 * REST Resource for CRM (Customer Relationship Management)
 * Handles Leads, Events, Tasks, and Settings
 */
@Path("/crm")
public class CrmResource {

    @EJB
    private OrganizationSiteService organizationSiteService;

    // @EJB
    // private CrmEventService crmEventService; // Service doesn't exist

    // @EJB
    // private CrmTasksService crmTasksService; // Service doesn't exist

    @EJB
    private CrmSettingService crmSettingService;

    @EJB
    private SymbolService symbolService;

    // ==================== CRM LEADS ====================

    /**
     * Get all leads by branch
     * GET /api/crm/leads/branch/{branchId}
     */
    @Path("/leads/branch/{branchId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getLeads(@PathParam("branchId") Integer branchId) {
        try {
            List<InvOrganizationSiteDTO> leads = organizationSiteService.findLeadsByBranch(branchId);
            return Response.ok(leads).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get leads: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get lead by ID
     * GET /api/crm/leads/{id}
     */
    @Path("/leads/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getLead(@PathParam("id") Integer id) {
        try {
            InvOrganizationSiteDTO lead = organizationSiteService.findOrganizationSiteDTOById(id);
            if (lead == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Lead not found"))
                        .build();
            }
            return Response.ok(lead).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get lead: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create or update lead
     * POST /api/crm/leads
     */
    @Transactional
    @Path("/leads")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveLead(CrmLeadRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            InvOrganizationSiteDTO savedLead = organizationSiteService.saveLead(
                    request.getLeadDTO(), user);

            return Response.status(Response.Status.CREATED).entity(savedLead).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to save lead: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete lead
     * DELETE /api/crm/leads/{id}
     */
    @Transactional
    @Path("/leads/{id}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteLead(@PathParam("id") Integer id) {
        try {
            organizationSiteService.deleteLead(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Lead deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete lead: " + e.getMessage()))
                    .build();
        }
    }

    // ==================== CRM EVENTS ====================
    // COMMENTED OUT: CrmEventService doesn't exist
    /*
    @Path("/events/branch/{branchId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEvents(@PathParam("branchId") Integer branchId) {
        try {
            List<CrmEventDTO> events = crmEventService.findByBranch(branchId);
            return Response.ok(events).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get events: " + e.getMessage()))
                    .build();
        }
    }

    @Path("/events/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEvent(@PathParam("id") Integer id) {
        try {
            CrmEventDTO event = crmEventService.findById(id);
            if (event == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Event not found"))
                        .build();
            }
            return Response.ok(event).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get event: " + e.getMessage()))
                    .build();
        }
    }

    @Transactional
    @Path("/events")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveEvent(CrmEventRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            CrmEventDTO savedEvent = crmEventService.save(request.getEventDTO(), user);
            return Response.status(Response.Status.CREATED).entity(savedEvent).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to save event: " + e.getMessage()))
                    .build();
        }
    }

    @Transactional
    @Path("/events/{id}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteEvent(@PathParam("id") Integer id) {
        try {
            crmEventService.delete(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Event deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete event: " + e.getMessage()))
                    .build();
        }
    }
    */

    // ==================== CRM TASKS ====================
    // COMMENTED OUT: CrmTasksService doesn't exist
    /*
    @Path("/tasks/branch/{branchId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTasks(@PathParam("branchId") Integer branchId) {
        try {
            List<CrmTasksDTO> tasks = crmTasksService.findByBranch(branchId);
            return Response.ok(tasks).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get tasks: " + e.getMessage()))
                    .build();
        }
    }

    @Path("/tasks/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTask(@PathParam("id") Integer id) {
        try {
            CrmTasksDTO task = crmTasksService.findById(id);
            if (task == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Task not found"))
                        .build();
            }
            return Response.ok(task).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get task: " + e.getMessage()))
                    .build();
        }
    }

    @Transactional
    @Path("/tasks")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveTask(CrmTaskRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            CrmTasksDTO savedTask = crmTasksService.save(request.getTaskDTO(), user);
            return Response.status(Response.Status.CREATED).entity(savedTask).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to save task: " + e.getMessage()))
                    .build();
        }
    }

    @Transactional
    @Path("/tasks/{id}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteTask(@PathParam("id") Integer id) {
        try {
            crmTasksService.delete(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Task deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete task: " + e.getMessage()))
                    .build();
        }
    }
    */

    // ==================== CRM SETTINGS ====================

    /**
     * Get CRM settings by company
     * GET /api/crm/settings/company/{companyId}
     */
    @Path("/settings/company/{companyId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSettings(@PathParam("companyId") Integer companyId) {
        try {
            CrmSettingDTO settings = crmSettingService.findByCompany(companyId);
            return Response.ok(settings).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get settings: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Update CRM settings
     * PUT /api/crm/settings
     */
    @Transactional
    @Path("/settings")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateSettings(CrmSettingRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            CrmSettingDTO updatedSettings = crmSettingService.save(
                    request.getSettingDTO(), user);

            return Response.ok(updatedSettings).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to update settings: " + e.getMessage()))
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
    public static class CrmLeadRequest {
        private InvOrganizationSiteDTO leadDTO;
        private Integer userId;

        public InvOrganizationSiteDTO getLeadDTO() {
            return leadDTO;
        }

        public void setLeadDTO(InvOrganizationSiteDTO leadDTO) {
            this.leadDTO = leadDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }

    // COMMENTED OUT: CrmEventDTO may be referenced by commented-out endpoints
    /*
    public static class CrmEventRequest {
        private CrmEventDTO eventDTO;
        private Integer userId;

        public CrmEventDTO getEventDTO() {
            return eventDTO;
        }

        public void setEventDTO(CrmEventDTO eventDTO) {
            this.eventDTO = eventDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }
    */

    // COMMENTED OUT: CrmTasksDTO doesn't exist
    /*
    public static class CrmTaskRequest {
        private CrmTasksDTO taskDTO;
        private Integer userId;

        public CrmTasksDTO getTaskDTO() {
            return taskDTO;
        }

        public void setTaskDTO(CrmTasksDTO taskDTO) {
            this.taskDTO = taskDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }
    */

    public static class CrmSettingRequest {
        private CrmSettingDTO settingDTO;
        private Integer userId;

        public CrmSettingDTO getSettingDTO() {
            return settingDTO;
        }

        public void setSettingDTO(CrmSettingDTO settingDTO) {
            this.settingDTO = settingDTO;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }
}
