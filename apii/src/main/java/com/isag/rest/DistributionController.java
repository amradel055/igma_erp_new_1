/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.api.dto.BackingAPiDTO;
import com.isag.businessservice.DeliveryInfoService;
import com.isag.businessservice.InvPurchaseInvoiceService_1;
import com.isag.config.Secured;
import com.isag.dto.DeliveryInfoDTO;
import com.isag.dto.Sales;
import java.util.List;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/distribution")

public class DistributionController {

    @EJB
    private InvPurchaseInvoiceService_1 salesService;

    @EJB
    private DeliveryInfoService deliveryInfoService;

    // الفواتير التي لم يتم تجهزها او تسليمها  
    @Transactional
    @Path("/distributionList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<BackingAPiDTO> getBackingList(
            Sales dTO) {
        return this.salesService.getAllBackingOrders(dTO.getBranchId());
    }

    // الفواتير الي جهزت ولكن لم تسلم للدليفري 
    @Transactional
    @Path("/backingListList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<Sales> getDistributionList(
            Sales dTO) {
        return this.salesService.getALLSalesWheredeliveryIdNew(dTO.getBranchId());
    }

    // الفواتير اليم تم تسليمها للدليفري 
    @Transactional
    @Path("/distributedList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<Sales> getDistributedList(
            Sales dTO) {
        return this.salesService.getDistrributedSalesWheredeliveryIdNotNull(dTO.getBranchId());
    }

    // تسليم الاوردر للدليفري 
    @Transactional
    @Secured
    @Path("/update")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Sales saveCollect(Sales dTO) {
        return this.salesService.deliveryGoSalesById(dTO.getId(), dTO.getDeliveryInfId());
    }

    @Transactional
    @Secured
    @Path("/DeliveryList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<DeliveryInfoDTO> getDeliveryList(Sales dTO) {
        return this.deliveryInfoService.getallDeliverysByBranchIdDTO(dTO.getBranchId());
    }

    // تسليم الاوردر للدليفري 
    @Transactional
    @Secured
    @Path("/saveDistributedForDelivery")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public String saveDistributedForDelivery(Sales dTO) {
        if (dTO != null && dTO.getSalesList() != null && !dTO.getSalesList().isEmpty()) {
            for (Integer id : dTO.getSalesList()) {
                this.salesService.deliveryGoSalesByIdNew(id, dTO.getDeliveryBy());
            }
        }
        return "success";
    }
    
    // أوردرات الدليفري المفتوحه
    @Transactional
    @Secured
    @Path("/openDeliveryOrder")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<Sales> openDeliveryOrder(
            Sales dTO) {
        return this.salesService.openDeliveryOrder(dTO.getDeliveryBy());
    }

    
    
    //  تقفيل يوميات الدليفري
    @Transactional
    @Secured
    @Path("/saveDeliveryEnd")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public String saveDeliveryEnd(
       Sales dTO) {
        if (dTO != null && dTO.getSalesList() != null && !dTO.getSalesList().isEmpty()) {
            for (Integer id : dTO.getSalesList()) {
                this.salesService.saveDeliveryEnd(id);
            }
        }
        return "success";
    }

}
