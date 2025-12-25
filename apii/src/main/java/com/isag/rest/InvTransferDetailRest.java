/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;
import com.isag.api.dto.GeneralDataMobileAPI;
import com.isag.api.dto.GeneralInvTransferData;
import com.isag.businessservice.InvTransferDetailService;
import com.isag.dto.InvDetailDTO;
import java.util.List;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/invTransferDetail")

public class InvTransferDetailRest {

    @EJB
    private InvTransferDetailService invTransferDetailService;

    @Transactional
    @Path("invTransferListByCostAverage")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GeneralDataMobileAPI> invTransferListByCost(GeneralDataMobileAPI dTO) {
        return this.invTransferDetailService.FindInvTransferDetailListByCostAverage(dTO.getBranchId(), dTO.getDateFrom(), dTO.getDateTo());
    }

    @Transactional
    @Path("invTransferListByCostAverageAndName")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GeneralDataMobileAPI> proWorkListByCosAveragetAndName(GeneralDataMobileAPI dTO) {
        return this.invTransferDetailService.FindInvTransferDetailListByGroupInventory(dTO.getBranchId(), dTO.getDateFrom(), dTO.getDateTo());
    }

    @Transactional
    @Path("invTransferListByCostAverageAndDate")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GeneralDataMobileAPI> proWorkListByCostAverageAndDate(GeneralDataMobileAPI dTO) {
        return this.invTransferDetailService.FindInvTransverListByCostAndInventoryId(dTO.getBranchId(), dTO.getDateFrom(), dTO.getDateTo(),dTO.getInventoryId());
    }

    
     @Transactional
    @Path("invTransferListForToAndFromInv")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GeneralInvTransferData> invTransferListForToAndFromInv(InvDetailDTO dTO) {
        return this.invTransferDetailService.getAllInvTransferFromAndTo(dTO.getId());
    }
}
