/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.businessservice.InvPurchaseInvoiceService_1;
import com.isag.config.Secured;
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

@Path("/delivery")

public class DeliveryController {

    @EJB
    private InvPurchaseInvoiceService_1 invPurchaseInvoiceService;

    //    كل الاوردرات الي اتسلمت او لاه 
    @Transactional
    @Secured
    @Path("allDeliveryList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public List<Sales> FindAllDeliveryList(Sales dTO) {
        return this.invPurchaseInvoiceService.getALLSalesForDeliveryId(dTO.getBranchId(), dTO.getDeliveryInfId());
    }

    @Transactional
    @Secured
    @Path("afterDeliveryList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<Sales> afterDeliveryList(Sales dTO) {
        return this.invPurchaseInvoiceService.getALLSalesForDeliveryafterFinish(dTO.getBranchId(), dTO.getDeliveryInfId());
    }

    @Transactional
    @Secured
    @Path("beforeDeliveryList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<Sales> beforeDeliveryList(Sales dTO) {
        return this.invPurchaseInvoiceService.getALLSalesForDeliveryBeforFinish(dTO.getBranchId(), dTO.getDeliveryInfId());
    }

    @Transactional
    @Secured
    @Path("saveDelivery")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Sales save(Sales dTO) {
        return this.invPurchaseInvoiceService.customerGoSalesById(dTO.getId(), dTO.getDeliveryInfId());
    }

    // كل الاوردرات الماخره في الباكينج 
    @Transactional
    @Secured
    @Path("latePackingOrder")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<Sales> FindLatePackingOrder(
            Sales dTO) {
        return this.invPurchaseInvoiceService.getALLLateOrdersPacking(dTO.getBranchId());
    }

    // كل الاوردرات الماخره في التوصيل  
    @Transactional
    @Secured
    @Path("lateDeliveryOrder")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<Sales> FindLateDeliveryOrder(
            Sales dTO) {
        return this.invPurchaseInvoiceService.getALLLateOrdersDelivery(dTO.getBranchId());
    }

// اول لما يوصل الاوردر للعميل 
    @Transactional
    @Secured
    @Path("goCustomer")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public ResponseApi UpdateGoCustomer(
            Sales sales) {
        ResponseApi responseApi = new ResponseApi();
        if (sales.getId() != null) {
            invPurchaseInvoiceService.updateDeliveryOrder(sales.getId(), sales.getDeliveryBy());
            responseApi.setMsg("تم التسليم الي   العميل  ");
            responseApi.setStatus(200);

        } else {
            responseApi.setMsg("خطأ ");
            responseApi.setStatus(500);

        }

        return responseApi;
    }

    // نقول ان الدليفري حاسب علي الفاتوره دي 
    @Transactional
    @Secured
    @Path("saveDeliveryEnd")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Sales saveDeliveryEnd(
            Sales dTO) {
        return this.invPurchaseInvoiceService.updateDeliveryEnd(dTO.getId());
    }

// كل الاوردرات الي الدليفري محسبشي عليها  
    @Transactional
    @Secured
    @Path("deliveryNotEnd")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public List<Sales> FindDeliveryNotEnd(
            Sales dTO) {
        return this.invPurchaseInvoiceService.getALLDeliveryNotEnd(dTO.getBranchId(), dTO.getDeliveryInfId());
    }

    // كل الاوردرات الي الدليفري حاسب عليها  
    @Transactional
    @Secured
    @Path("deliveryEnd")
    @POST

    public List<Sales> FindDeliveryEnd(
            Sales dTO) {
        return this.invPurchaseInvoiceService.getALLDeliveryEnd(dTO.getBranchId(), dTO.getDeliveryInfId(), dTO.getDateFrom(), dTO.getDateTo());
    }

}
