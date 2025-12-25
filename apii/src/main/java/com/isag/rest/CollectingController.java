/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.businessservice.InvPurchaseInvoiceService_1;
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

@Path("/collect")
public class CollectingController {

    @EJB
    private InvPurchaseInvoiceService_1 invPurchaseInvoiceService;

    @Transactional
    @Path("collectList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<Sales> getCollectList(Sales dTO) {
        return this.invPurchaseInvoiceService.getALLSalesByFinishDate(dTO.getBranchId());
    }

    @Transactional
    @Path("update")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public ResponseApi saveCollect(Sales dTO) {
        ResponseApi responseApi = new ResponseApi();
        if (dTO.getId() != null) {
            invPurchaseInvoiceService.goDistribution(dTO.getId());
            responseApi.setMsg("تم التسليم الي   التوزيع  ");
            responseApi.setStatus(200);
        } else {
            responseApi.setMsg("خطأ ");
            responseApi.setStatus(500);
        }
        return responseApi;
    }

    //  في حالة ان الفاتورة خلصت من المطبخ ورايحه الي صفحه الاتوزيع  
    @Transactional
    @Path("updatePackingOrder")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public ResponseApi updatePackingOrder(Sales sales) {
        ResponseApi responseApi = new ResponseApi();
        if (sales.getId() != null) {
            invPurchaseInvoiceService.updatePackingOrder(sales.getId(), sales.getPackingBy());
            responseApi.setMsg("تم التسليم الي شاشة التوزيع ");
            responseApi.setStatus(200);

        } else {
            responseApi.setMsg("خطأ ");
            responseApi.setStatus(500);

        }

        return responseApi;
    }

}
