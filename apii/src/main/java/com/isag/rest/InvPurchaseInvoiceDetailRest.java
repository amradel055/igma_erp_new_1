/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.api.dto.GeneralDataMobileAPI;
import com.isag.businessservice.InvPurchaseInvoiceDetailsService;
import com.isag.businessservice.InvPurchaseInvoiceService_1;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvInvoiceDTO;
import java.util.List;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/InvPurchaseInvoiceDetail")

public class InvPurchaseInvoiceDetailRest {

    @EJB
    private InvPurchaseInvoiceService_1 invPurchaseInvoiceService_1;

    @EJB
    private InvPurchaseInvoiceDetailsService invPurchaseInvoiceDetailsService;

    @Transactional
    @Path("/invPurchaseInvoiceListByNet")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GeneralDataMobileAPI> invPurchaseInvoiceListByNet(GeneralDataMobileAPI dTO) { // بيجيب المبيعات
        return this.invPurchaseInvoiceDetailsService.FindInvPurcaseInvoiceBynet(dTO.getBranchId(), dTO.getDateFrom(), dTO.getDateTo(), dTO.getType());
    }

    @Transactional
    @Path("/invPurchaseInvoiceListByNetAndNAme")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GeneralDataMobileAPI> invPurchaseInvoiceListByNetAndNAme(GeneralDataMobileAPI dTO) {
        return this.invPurchaseInvoiceDetailsService.FindInvPurcaseInvoiceDetailListByGroupInventory(dTO.getBranchId(), dTO.getDateFrom(), dTO.getDateTo(), dTO.getType());
    }

    @Transactional
    @Path("/invPurchaseInvoiceListByNetAndDate")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GeneralDataMobileAPI> invPurchaseInvoiceListByNetAndDate(GeneralDataMobileAPI dTO) {
        return this.invPurchaseInvoiceDetailsService.FindInvPurcaseInvoiceByCostAndDate(dTO.getBranchId(), dTO.getDateFrom(), dTO.getDateTo(), dTO.getType());
    }

    @Transactional
    @Path("/invPurchaseInvoiceListByIdCustomer")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<InvInvoiceDTO> invPurchaseInvoiceListByIdCustomer(GeneralDataMobileAPI dTO) {
        return this.invPurchaseInvoiceService_1.FindCustomerInvoices(dTO.getId(), dTO.getType());
    }
    
    
    
    @Transactional
    @Path("invPurchaseInvoiceListByIdCustomerId")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GeneralDataMobileAPI> invPurchaseInvoiceListByIdCustomerIdNew(GeneralDataMobileAPI dTO) {
        return this.invPurchaseInvoiceDetailsService.FindInvPurcaseInvoiceByCustomerId(dTO.getId(), dTO.getDateFrom(), dTO.getDateTo(), dTO.getType());
    }


    @Transactional
    @Path("/invPurchaseInvoiceDetailListByIdInvoice")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<InvDetailDTO> invPurchaseInvoiceDetailListByIdInvoice(GeneralDataMobileAPI dTO) {
        List <InvDetailDTO> InvPurchaseInvoiceDetail = invPurchaseInvoiceDetailsService.getInvdetailList(dTO.getId()) ;
        return InvPurchaseInvoiceDetail ;
    }
}
