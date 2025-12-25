/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.api.dto.RestUpdateDateDTO;
import com.isag.businessservice.InvItemService;
import com.isag.businessservice.InvPurchaseInvoiceDetailsService;
import com.isag.businessservice.InvPurchaseInvoiceService_1;
import com.isag.config.Secured;
import com.isag.dto.ResItemDTO;
import com.isag.dto.Sales;
import com.isag.dto.SalesDetail;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/orders")

public class OrdersController {

    @EJB
    private InvPurchaseInvoiceDetailsService invPurchaseInvoiceDetailsService;
    @EJB
    private InvPurchaseInvoiceService_1 invPurchaseInvoiceService_1;
    @EJB
    private InvItemService invItemService;

    @Transactional
    @Path("ordersListByBranch")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<Sales> getOrdersList(Sales dTO) {
        return this.invPurchaseInvoiceService_1.getLocalSavedSalesByBranch(dTO.getId());
    }

    @Transactional
    @Path("/appOrdersList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<Sales> getUnfinishedOrdersList(Sales dTO) {
        return this.invPurchaseInvoiceService_1.getUnfinishedBranchOrderList(dTO.getBranchId());
    }

    @Transactional
    @Secured
    @Path("customerOrders")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<Sales> getCustomerOrdersList(Sales dTO) {
        return this.invPurchaseInvoiceService_1.getALLSalesByCustomerId(dTO.getCustomerId());
    }

    @Transactional
    @Secured
    @Path("order")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Sales getOrderById(Sales dTO) {
        return this.invPurchaseInvoiceService_1.getSalesById(dTO.getId());
    }

    @Transactional
    @Secured
    @Path("closeOrder")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Sales closeOrder(Sales dTO) {
        return this.invPurchaseInvoiceService_1.closeOrder(dTO.getId());
    }

    @Transactional
    @Path("/update")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public SalesDetail saveOrder(SalesDetail dTO) {
        return this.invPurchaseInvoiceDetailsService.updateDetail(dTO.getId());
    }

    @Transactional
    @Path("/orderForTable")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Sales getOrderForTable(Sales dTO) {
        return this.invPurchaseInvoiceService_1.getOrderForTable(dTO.getBranchId(), dTO.getTableNumber());
    }

    @Transactional
    @Path("/aLLResSalesDetailIsFinishButNotCload")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<RestUpdateDateDTO> getALLResSalesDetailIsFinishButNotCload(Sales dTO) {
        List<RestUpdateDateDTO> saleses = new ArrayList<>();
        if (dTO != null) {
            saleses = invPurchaseInvoiceDetailsService.getALLResSalesDetailIsFinishButNotCload(dTO.getBranchId());
        }
        return saleses;
    }

    @Transactional
    @Path("/updateFinishCload")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public String updateFinishCload(Sales dTO) {
        String msg = null;
        if (dTO.getListRestUpdateDateDTO() != null) {
            msg = invPurchaseInvoiceDetailsService.updateFinishCload(dTO.getListRestUpdateDateDTO());
        }
        return msg;
    }

    @Transactional
    @Path("/updateFinishLocal")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public String updateFinishLocal(Sales dTO) {
        String msg = null;
        if (dTO.getListRestUpdateDateDTO() != null) {
            msg = invPurchaseInvoiceDetailsService.UpdateFinishLocal(dTO.getListRestUpdateDateDTO());
        }
        return msg;
    }

    @Transactional
    @Path("/aLLResSalesDetailIsPackingButNotCload")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)

    public List<RestUpdateDateDTO> getALLResSalesDetailIsPackingButNotCload(
            Sales dTO) {
        List<RestUpdateDateDTO> saleses = new ArrayList<>();
        if (dTO != null) {
            saleses = invPurchaseInvoiceService_1.getALLResSalesDetailIsPackingButNotCload(dTO.getBranchId());

        }
        return saleses;
    }

    @Transactional
    @Path("/updatePackingCload")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public String updatePackingCload(Sales dTO) {
        String msg = null;
        if (dTO != null) {
            msg = invPurchaseInvoiceService_1.updatePackingCload(dTO.getListRestUpdateDateDTO());
        }
        return msg;
    }

    @Transactional
    @Path("/updatePackingLocal")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public String updatePackingLocal(
            Sales dTO) {
        String msg = null;
        if (dTO != null) {
            msg = invPurchaseInvoiceService_1.updatePackingLocal(dTO.getListRestUpdateDateDTO());
        }
        return msg;
    }

    @Transactional
    @Path("/aLLResSalesDetailIsDeliveryButNotCload")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<RestUpdateDateDTO> getALLResSalesDetailIsDeliveryButNotCload(
            Sales dTO) {
        List<RestUpdateDateDTO> saleses = new ArrayList<>();
        if (dTO != null) {
            saleses = invPurchaseInvoiceService_1.getALLResSalesDetailIsDeliveryButNotCload(dTO.getBranchId());
        }
        return saleses;
    }

    @Transactional
    @Path("/updateDeliveryCload")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public String updateDeliveryCload(
            Sales dTO) {
        String msg = null;
        if (dTO != null) {
            msg = invPurchaseInvoiceService_1.updateDeliveryCload(dTO.getListRestUpdateDateDTO());
        }
        return msg;
    }

    @Transactional
    @Path("/updateDeliveryLocal")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public String updateDeliveryLocal(
            Sales dTO) {
        String msg = null;
        if (dTO != null) {
            msg = invPurchaseInvoiceService_1.updateDeliveryLocal(dTO.getListRestUpdateDateDTO());
        }
        return msg;
    }

    @Transactional
    @Path("/aLLResSalesDetailIsDeliveryENDButNotCload")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<RestUpdateDateDTO> getALLResSalesDetailIsDeliveryENDButNotCload(
            Sales dTO) {
        List<RestUpdateDateDTO> saleses = new ArrayList<>();
        if (dTO != null) {
            saleses = invPurchaseInvoiceService_1.getALLResSalesDetailIsDeliveryENDButNotCload(dTO.getBranchId());

        }
        return saleses;
    }

    @Transactional
    @Path("/updateDeliveryENDCload")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public String updateDeliveryENDCload(
            Sales dTO) {
        String msg = null;
        if (dTO != null) {
            msg = invPurchaseInvoiceService_1.updateDeliveryENDCload(dTO.getListRestUpdateDateDTO());
        }
        return msg;
    }

    @Transactional
    @Path("/updateDeliveryENDLocal")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public String updateDeliveryENDLocal(
            Sales dTO) {
        String msg = null;
        if (dTO != null) {
            msg = invPurchaseInvoiceService_1.updateDeliveryENDLocal(dTO.getListRestUpdateDateDTO());
        }
        return msg;
    }

    // اليوميات المفتوحه
    @Transactional
    @Path("/openSalesDaily")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)

    public List<Sales> openSalesDaily(
            Sales dTO) {
        return this.invPurchaseInvoiceService_1.openSalesDaily(dTO.getBankList());
    }

    @Transactional
    @Path("/customerItems")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response findCustomerOldBuy(Sales sales) {
        try {
            List<Sales> saleList = invPurchaseInvoiceService_1.getALLInvPurchaseInvoiceDTOBYCustomerForWebSite(4, sales.getBranchId());
            GenericEntity<List<Sales>> list = new GenericEntity<List<Sales>>(saleList) {
            };
            return Response.ok(list).build();

        } catch (Exception e) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }
    }

    @Transactional
    @Path("groupItems")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<ResItemDTO> getOfferItemsForRestaurantMain(ResItemDTO dTO) {
        if (dTO.getGroupId() != null) {
            return invItemService.getInvItemByGroupIdDTO(dTO.getGroupId());
        } else {
            return invItemService.getallResItemByBranchIdDTO(dTO.getBranchId());
        }
    }

}
