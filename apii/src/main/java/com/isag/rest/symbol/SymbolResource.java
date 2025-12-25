package com.isag.rest.symbol;

import com.isag.businessservice.GlAccountServiceDTO;
import com.isag.businessservice.SymbolService;
import com.isag.dto.GlAccountDTO;
import com.isag.dto.SymbolDTO;
import com.isag.entity.IsagUser;
import com.isag.entity.Symbol;

import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Resource for Symbol (GL Items, GM Items, Fixed Assets, Expenses)
 * Provides endpoints for managing symbols across different contexts
 */
@Path("/symbols")
public class SymbolResource {

    @EJB
    private SymbolService symbolService;

    @EJB
    private GlAccountServiceDTO glAccountServiceDTO;

    /**
     * Get fixed assets by company ID
     * GET /api/symbols/fixed-assets/{companyId}
     */
    @Path("/fixed-assets/{companyId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getFixedAssets(@PathParam("companyId") Integer companyId) {
        try {
            List<SymbolDTO> symbols = symbolService.findFixedAssetByCompanyId(companyId);
            return Response.ok(symbols).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get fixed assets: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get expenses by company ID
     * GET /api/symbols/expenses/{companyId}
     */
    @Path("/expenses/{companyId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getExpenses(@PathParam("companyId") Integer companyId) {
        try {
            List<SymbolDTO> symbols = symbolService.findExpensesByCompanyId(companyId);
            return Response.ok(symbols).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get expenses: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get item symbols by company ID
     * GET /api/symbols/items/{companyId}
     */
    @Path("/items/{companyId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getItemSymbols(@PathParam("companyId") Integer companyId) {
        try {
            List<SymbolDTO> symbols = symbolService.findItemSymbolByCompanyId(companyId);
            return Response.ok(symbols).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get item symbols: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get a single symbol by ID
     * GET /api/symbols/{id}
     */
    @Path("/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSymbol(@PathParam("id") Integer id) {
        try {
            SymbolDTO symbol = symbolService.getSymbolDTO(id);
            if (symbol == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(createErrorResponse("Symbol not found"))
                        .build();
            }
            return Response.ok(symbol).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get symbol: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create or update a fixed asset symbol
     * POST /api/symbols/fixed-assets
     */
    @Transactional
    @Path("/fixed-assets")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveFixedAsset(SymbolSaveRequest request) {
        try {
            // Get GL account for fixed assets (type 5)
            GlAccountDTO glAccountDTO = glAccountServiceDTO.getGlAccountForBank(
                    request.getBranchId(), 5);

            SymbolDTO symbolDTO = request.getSymbolDTO();
            symbolDTO.setAccountId(glAccountDTO == null ? null : glAccountDTO.getId());
            symbolDTO.setGeneralSymbolId(41);

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            SymbolDTO savedSymbol = symbolService.updateSymbolDTO(symbolDTO, user);
            return Response.status(Response.Status.CREATED).entity(savedSymbol).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to save fixed asset: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create or update an expense symbol
     * POST /api/symbols/expenses
     */
    @Transactional
    @Path("/expenses")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveExpense(SymbolSaveRequest request) {
        try {
            // Get GL account for expenses (type 6)
            GlAccountDTO glAccountDTO = glAccountServiceDTO.getGlAccountForBank(
                    request.getBranchId(), 6);

            SymbolDTO symbolDTO = request.getSymbolDTO();
            symbolDTO.setAccountId(glAccountDTO == null ? null : glAccountDTO.getId());
            symbolDTO.setGeneralSymbolId(41);

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            SymbolDTO savedSymbol = symbolService.updateSymbolDTO(symbolDTO, user);
            return Response.status(Response.Status.CREATED).entity(savedSymbol).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to save expense: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create or update an item symbol
     * POST /api/symbols/items
     */
    @Transactional
    @Path("/items")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveItemSymbol(SymbolSaveRequest request) {
        try {
            SymbolDTO symbolDTO = request.getSymbolDTO();
            symbolDTO.setGeneralSymbolId(41);

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            SymbolDTO savedSymbol = symbolService.updateSymbolDTO(symbolDTO, user);
            return Response.status(Response.Status.CREATED).entity(savedSymbol).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to save item symbol: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete a symbol
     * DELETE /api/symbols/{id}
     */
    @Transactional
    @Path("/{id}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteSymbol(@PathParam("id") Integer id) {
        try {
            Symbol symbol = new Symbol();
            symbol.setId(id);
            symbolService.deleteSymbol(symbol);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Symbol deleted successfully");
            response.put("symbolId", id);

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete symbol: " + e.getMessage()))
                    .build();
        }
    }

    // Helper method to create error responses
    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> error = new HashMap<>();
        error.put("success", false);
        error.put("message", message);
        return error;
    }

    // Request DTO for saving symbols
    public static class SymbolSaveRequest {
        private SymbolDTO symbolDTO;
        private Integer branchId;
        private Integer userId;

        public SymbolDTO getSymbolDTO() {
            return symbolDTO;
        }

        public void setSymbolDTO(SymbolDTO symbolDTO) {
            this.symbolDTO = symbolDTO;
        }

        public Integer getBranchId() {
            return branchId;
        }

        public void setBranchId(Integer branchId) {
            this.branchId = branchId;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }
}
