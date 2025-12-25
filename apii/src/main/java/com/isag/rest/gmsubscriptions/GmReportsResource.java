package com.isag.rest.gmsubscriptions;

import com.isag.businessservice.ReportService;
import com.isag.dto.GmSubscriptionsDTO;

import javax.ejb.EJB;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Resource for Gym Subscription Reports
 */
@Path("/reports/gmsubscriptions")
public class GmReportsResource {

    @EJB
    private ReportService reportService;

    /**
     * Get valid subscriptions report
     * GET /api/reports/gmsubscriptions/valid?dateFrom={date}&dateTo={date}&branchId={id}
     */
    @Path("/valid")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getValidSubscriptionsReport(
            @QueryParam("dateFrom") Long dateFrom,
            @QueryParam("dateTo") Long dateTo,
            @QueryParam("branchId") Integer branchId) {
        try {
            Date fromDate = dateFrom != null ? new Date(dateFrom) : null;
            Date toDate = dateTo != null ? new Date(dateTo) : null;

            List<GmSubscriptionsDTO> subscriptions = reportService.getValidSubscriptions(
                    fromDate, toDate, branchId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", subscriptions);
            response.put("count", subscriptions.size());

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to generate valid subscriptions report: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get deleted subscriptions report
     * GET /api/reports/gmsubscriptions/deleted?dateFrom={date}&dateTo={date}&branchId={id}
     */
    @Path("/deleted")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDeletedSubscriptionsReport(
            @QueryParam("dateFrom") Long dateFrom,
            @QueryParam("dateTo") Long dateTo,
            @QueryParam("branchId") Integer branchId) {
        try {
            Date fromDate = dateFrom != null ? new Date(dateFrom) : null;
            Date toDate = dateTo != null ? new Date(dateTo) : null;

            List<GmSubscriptionsDTO> subscriptions = reportService.getDeletedSubscriptions(
                    fromDate, toDate, branchId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", subscriptions);
            response.put("count", subscriptions.size());

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to generate deleted subscriptions report: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get frozen subscriptions report with aggregation
     * GET /api/reports/gmsubscriptions/frozen?dateFrom={date}&dateTo={date}&branchId={id}
     */
    @Path("/frozen")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getFrozenSubscriptionsReport(
            @QueryParam("dateFrom") Long dateFrom,
            @QueryParam("dateTo") Long dateTo,
            @QueryParam("branchId") Integer branchId) {
        try {
            Date fromDate = dateFrom != null ? new Date(dateFrom) : null;
            Date toDate = dateTo != null ? new Date(dateTo) : null;

            // Returns aggregated results with sumValue
            List<Map<String, Object>> results = reportService.getFrozenSubscriptionsAggregated(
                    fromDate, toDate, branchId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", results);
            response.put("count", results.size());

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to generate frozen subscriptions report: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete subscription from report
     * DELETE /api/reports/gmsubscriptions/{id}
     */
    @Path("/{id}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteFromReport(@PathParam("id") Integer id) {
        try {
            reportService.deleteSubscriptionFromReport(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Subscription deleted from report");
            response.put("subscriptionId", id);

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete subscription from report: " + e.getMessage()))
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
}
