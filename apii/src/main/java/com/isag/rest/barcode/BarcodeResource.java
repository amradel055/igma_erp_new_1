package com.isag.rest.barcode;

import com.isag.businessservice.InvPurchaseInvoiceService_1;
import com.isag.businessservice.InvGlobalService;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvInvoiceDTO;

import javax.ejb.EJB;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Resource for Barcode Generation
 */
@Path("/barcode")
public class BarcodeResource {

    @EJB
    private InvPurchaseInvoiceService_1 invPurchaseInvoiceService;

    @EJB
    private InvGlobalService invGlobalService;

    /**
     * Load purchase invoice by serial number
     * GET /api/barcode/{serialNumber}/{inventoryId}
     */
    @Path("/{serialNumber}/{inventoryId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response loadBySerial(
            @PathParam("serialNumber") String serialNumber,
            @PathParam("inventoryId") Integer inventoryId) {
        try {
            InvInvoiceDTO invoice = invPurchaseInvoiceService.findBySerialAndInventory(
                    serialNumber, inventoryId);

            if (invoice == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Purchase invoice not found"))
                        .build();
            }

            return Response.ok(invoice).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to load invoice: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get available quantities for barcode generation
     * GET /api/barcode/available-quantity/{invoiceId}
     */
    @Path("/available-quantity/{invoiceId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAvailableQuantity(@PathParam("invoiceId") Integer invoiceId) {
        try {
            List<InvDetailDTO> availableDetails = invGlobalService.getAvailableQuantitiesForBarcode(invoiceId);
            return Response.ok(availableDetails).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get available quantities: " + e.getMessage()))
                    .build();
        }
    }

    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> error = new HashMap<>();
        error.put("success", false);
        error.put("message", message);
        return error;
    }
}
