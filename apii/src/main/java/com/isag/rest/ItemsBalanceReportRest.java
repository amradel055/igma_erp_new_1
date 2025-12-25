/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.igma.reports.BankBalanceReportBean;
import com.isag.businessservice.GlBankService;
import com.isag.businessservice.GlYearService;
import com.isag.businessservice.SymbolService;
import com.isag.businessservice.reports.ItemsBalanceViewService;
import com.isag.entity.GlBank;
import com.isag.entity.GlYear;
import com.isag.entity.Symbol;
import com.isag.general.GeneralService;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * REST endpoint for Items Balance Report
 *
 * @author Claude
 */
@Path("/itemsBalanceReport")
public class ItemsBalanceReportRest {

    @EJB
    ItemsBalanceViewService itemsBalanceViewService;

    @EJB
    GlBankService glBankService;

    @EJB
    GlYearService glYearService;

    @EJB
    SymbolService symbolService;

    @EJB
    private GeneralService generalService;

    /**
     * Search items balance report
     *
     * @param request Search criteria
     * @return List of items balance report beans
     */
    @Transactional
    @POST
    @Path("/search")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response searchItemsBalanceReport(ItemsBalanceReportRequest request) {
        try {
            // Validate input
            if (request == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(new ErrorResponse("Request is required"))
                        .build();
            }

            if (request.getBranchId() == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(new ErrorResponse("Branch ID is required"))
                        .build();
            }

            if (request.getCompanyId() == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(new ErrorResponse("Company ID is required"))
                        .build();
            }

            if (request.getGlYearId() == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(new ErrorResponse("GL Year ID is required"))
                        .build();
            }

            // Get GL Year
            GlYear glYear = glYearService.findYear(request.getGlYearId());
            if (glYear == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(new ErrorResponse("GL Year not found"))
                        .build();
            }

            // Build bank lists from IDs
            List<GlBank> selectedBanksFrom = new ArrayList<>();
            List<GlBank> selectedBanksTo = new ArrayList<>();

            if (request.getSelectedBankIdsFrom() != null && !request.getSelectedBankIdsFrom().isEmpty()) {
                for (Integer bankId : request.getSelectedBankIdsFrom()) {
                    GlBank bank = glBankService.findGlBank(bankId);
                    if (bank != null) {
                        selectedBanksFrom.add(bank);
                    }
                }
            }

            if (request.getSelectedBankIdsTo() != null && !request.getSelectedBankIdsTo().isEmpty()) {
                for (Integer bankId : request.getSelectedBankIdsTo()) {
                    GlBank bank = glBankService.findGlBank(bankId);
                    if (bank != null) {
                        selectedBanksTo.add(bank);
                    }
                }
            }

            // Build item lists from IDs
            List<Symbol> selectedItemsFrom = new ArrayList<>();
            List<Symbol> selectedItemsTo = new ArrayList<>();

            if (request.getSelectedItemIdsFrom() != null && !request.getSelectedItemIdsFrom().isEmpty()) {
                for (Integer itemId : request.getSelectedItemIdsFrom()) {
                    Symbol item = symbolService.findSymbol(itemId);
                    if (item != null) {
                        selectedItemsFrom.add(item);
                    }
                }
            }

            if (request.getSelectedItemIdsTo() != null && !request.getSelectedItemIdsTo().isEmpty()) {
                for (Integer itemId : request.getSelectedItemIdsTo()) {
                    Symbol item = symbolService.findSymbol(itemId);
                    if (item != null) {
                        selectedItemsTo.add(item);
                    }
                }
            }

            // Set default dates if not provided
            Date dateFrom = request.getDateFrom() != null ? request.getDateFrom() : glYear.getDateFrom();
            Date dateTo = request.getDateTo() != null ? request.getDateTo() : glYear.getDateTo();

            // Call service to process business logic
            List<BankBalanceReportBean> result = itemsBalanceViewService.searchItemsBalanceReport(
                    selectedBanksFrom,
                    selectedBanksTo,
                    selectedItemsFrom,
                    selectedItemsTo,
                    dateFrom,
                    dateTo,
                    glYear,
                    request.getBranchId()
            );

            // Return result
            return Response.ok(result).build();

        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ErrorResponse("Error processing items balance report: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Request class for items balance report search
     */
    public static class ItemsBalanceReportRequest {
        private Integer branchId;
        private Integer companyId;
        private Integer glYearId;
        private Date dateFrom;
        private Date dateTo;
        private List<Integer> selectedBankIdsFrom;
        private List<Integer> selectedBankIdsTo;
        private List<Integer> selectedItemIdsFrom;
        private List<Integer> selectedItemIdsTo;

        public ItemsBalanceReportRequest() {
        }

        public Integer getBranchId() {
            return branchId;
        }

        public void setBranchId(Integer branchId) {
            this.branchId = branchId;
        }

        public Integer getCompanyId() {
            return companyId;
        }

        public void setCompanyId(Integer companyId) {
            this.companyId = companyId;
        }

        public Integer getGlYearId() {
            return glYearId;
        }

        public void setGlYearId(Integer glYearId) {
            this.glYearId = glYearId;
        }

        public Date getDateFrom() {
            return dateFrom;
        }

        public void setDateFrom(Date dateFrom) {
            this.dateFrom = dateFrom;
        }

        public Date getDateTo() {
            return dateTo;
        }

        public void setDateTo(Date dateTo) {
            this.dateTo = dateTo;
        }

        public List<Integer> getSelectedBankIdsFrom() {
            return selectedBankIdsFrom;
        }

        public void setSelectedBankIdsFrom(List<Integer> selectedBankIdsFrom) {
            this.selectedBankIdsFrom = selectedBankIdsFrom;
        }

        public List<Integer> getSelectedBankIdsTo() {
            return selectedBankIdsTo;
        }

        public void setSelectedBankIdsTo(List<Integer> selectedBankIdsTo) {
            this.selectedBankIdsTo = selectedBankIdsTo;
        }

        public List<Integer> getSelectedItemIdsFrom() {
            return selectedItemIdsFrom;
        }

        public void setSelectedItemIdsFrom(List<Integer> selectedItemIdsFrom) {
            this.selectedItemIdsFrom = selectedItemIdsFrom;
        }

        public List<Integer> getSelectedItemIdsTo() {
            return selectedItemIdsTo;
        }

        public void setSelectedItemIdsTo(List<Integer> selectedItemIdsTo) {
            this.selectedItemIdsTo = selectedItemIdsTo;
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
