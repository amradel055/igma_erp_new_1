/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.igma.reports.searchBean.ItemCardReportSerachBean;
import com.isag.businessservice.ItemsDataViewService;
import com.isag.views.ItemsDataView;
import java.util.List;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/invInventory")

public class InvInventoryRest {

    @EJB
    private ItemsDataViewService itemsDataViewService;

    @Transactional
    @Path("/findAllQuantityItems")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<ItemsDataView> findAllQuantityItems(ItemCardReportSerachBean dTO) {
        dTO.setDateFrom(null);
        dTO.setDateTo(null);
        return this.itemsDataViewService.findAllQuantityItemsALLInventory(dTO);
    }

    @Transactional
    @Path("/findAllQuantityItemsByInventory")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<ItemsDataView> findAllQuantityItemsByInventory(ItemCardReportSerachBean dTO) {
        dTO.setDateFrom(null);
        dTO.setDateTo(null);
        return this.itemsDataViewService.findAllQuantityItemsByInventory(dTO,true);
    }

    @Transactional
    @Path("/findQuantityItems")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<ItemsDataView> findQuantityItems(ItemCardReportSerachBean dTO) {
        dTO.setDateFrom(null);
        dTO.setDateTo(null);
        return this.itemsDataViewService.findQuantityItems(dTO);
    }

}
