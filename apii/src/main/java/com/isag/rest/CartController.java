/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.businessservice.InvPurchaseInvoiceService;
import com.isag.businessservice.InvPurchaseInvoiceService_1;
import com.isag.businessservice.IsagUserBankService;
import com.isag.dto.GlBankDTO;
import com.isag.dto.ResponseApi;
import com.isag.dto.Sales;
import java.util.List;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/cart")

public class CartController {

    @EJB
    private InvPurchaseInvoiceService salesService;
    @EJB
    private InvPurchaseInvoiceService_1 invPurchaseInvoiceService_1;

    @EJB
    private IsagUserBankService igmaUserBankService;

    @Transactional
    @Path("/save")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public ResponseApi save(Sales dTO) {
        return this.invPurchaseInvoiceService_1.SaveApi(dTO);
    }

    @Transactional
    @Path("bankList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GlBankDTO> save(GlBankDTO dTO) {
        return this.igmaUserBankService.getAllGlBankForUserByTypeAndBranchIdPerDTO(dTO.getId(), dTO.getBranchId(), dTO.getType());
    }

}
