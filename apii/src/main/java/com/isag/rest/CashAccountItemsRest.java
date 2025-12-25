/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.igma.reports.searchBean.SubAccountSummarySearchBean;
import com.isag.businessservice.GlBankService;
import com.isag.businessservice.reports.CashAccountItemsResult;
import com.isag.businessservice.reports.CashAccountItemsViewService;
import com.isag.dto.GlBankDTO;
import com.isag.dto.IgmaUserDTO;
import com.isag.general.GeneralService;
import com.isag.views.SubAccountSummaryReport;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * REST endpoint for Cash Account Items reporting
 * 
 * @author WIN7
 */
@Path("/cashAccountItems")
public class CashAccountItemsRest {

    @EJB
    CashAccountItemsViewService cashAccountItemsViewService;
    
    @EJB
    GlBankService glBankService;
    
    @EJB
    private GeneralService generalService;
    
    @Transactional
    @Path("/loginUser")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response login(IgmaUserDTO user) {
        try {
            // Issue a token for the user
            IgmaUserDTO token = generalService.authenticateUserForApi(user.getUserCode() , user.getPassword());
            // Return the token on the response
            return Response.ok().entity(token).build();
        } catch (Exception e) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }
    }

    /**
     * Process and build cash account items reports
     * 
     * @param searchBean Search criteria
     * @return List of cash account settlement reports without summary data
     */
    @Transactional
    @POST
    @Path("/reports")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response processAndBuildReports(SubAccountSummarySearchBean searchBean) {
        try {
            // Validate input
            if (searchBean == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(new ErrorResponse("Search bean is required"))
                        .build();
            }
            
            if (searchBean.getBranchId() == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(new ErrorResponse("Branch ID is required"))
                        .build();
            }
            
            // Get bank list and build map
            List<GlBankDTO> glBankList = glBankService.getAllGlBankDTOByBranchId(searchBean.getBranchId());
            Map<Integer, GlBankDTO> glBankMap = new HashMap<>();
            
            if (glBankList != null && !glBankList.isEmpty()) {
                for (GlBankDTO gb : glBankList) {
                    glBankMap.put(gb.getId(), gb);
                }
            }
            
            // Call service to process business logic
            CashAccountItemsResult result = cashAccountItemsViewService.processAndBuildReports(searchBean, glBankMap);
            
            // Return only the reports list without summary
            List<SubAccountSummaryReport> reports = result.getCashAccountSettlementReports();
            
            return (reports == null || reports.isEmpty()) ? null : Response.ok(reports).build();
            
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ErrorResponse("Error processing reports: " + e.getMessage()))
                    .build();
        }
    }
    
    /**
     * Process and build cash account items reports with full result
     * 
     * @param searchBean Search criteria
     * @return Complete result including all maps and totals
     */
    @Transactional
    @POST
    @Path("/reports/full")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response processAndBuildReportsFull(SubAccountSummarySearchBean searchBean) {
        try {
            // Validate input
            if (searchBean == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(new ErrorResponse("Search bean is required"))
                        .build();
            }
            
            if (searchBean.getBranchId() == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(new ErrorResponse("Branch ID is required"))
                        .build();
            }
            
            // Get bank list and build map
            List<GlBankDTO> glBankList = glBankService.getAllGlBankDTOByBranchId(searchBean.getBranchId());
            Map<Integer, GlBankDTO> glBankMap = new HashMap<>();
            
            if (glBankList != null && !glBankList.isEmpty()) {
                for (GlBankDTO gb : glBankList) {
                    glBankMap.put(gb.getId(), gb);
                }
            }
            
            // Call service to process business logic
            CashAccountItemsResult result = cashAccountItemsViewService.processAndBuildReports(searchBean, glBankMap);
            
            // Return full result
            return Response.ok(result).build();
            
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ErrorResponse("Error processing reports: " + e.getMessage()))
                    .build();
        }
    }
    
    /**
     * Error response class
     */
    public static class ErrorResponse {
        private String error;
        
        public ErrorResponse() {
        }
        
        public ErrorResponse(String error) {
            this.error = error;
        }
        
        public String getError() {
            return error;
        }
        
        public void setError(String error) {
            this.error = error;
        }
    }
}
