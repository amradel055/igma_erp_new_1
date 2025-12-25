/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.businessservice.ResItemService;
import com.isag.config.Secured;
import com.isag.businessservice.InvGroupService;
import com.isag.businessservice.InvItemService;
import com.isag.businessservice.SliderService;
import com.isag.dto.ResItemDTO;
import com.isag.dto.ResItemGroupDTO;
import com.isag.dto.SliderDTO;
import java.util.Date;
import java.util.List;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 *
 * @author mac
 */
@Path("/restaurantMain")
public class RestaurantMainScreenController extends AccountBase {

    @EJB
    private InvGroupService invGroupService;
    @EJB
    private InvItemService itemService;
    @EJB
    SliderService sliderService ;
    
    ResItemService resItemService;

    @Transactional
    @Path("/mainGroups")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<ResItemGroupDTO> getItemsGroupsForRestaurantMain(ResItemGroupDTO dTO) {
        return this.invGroupService.getInvGroupByBranchIdANDAppSelection(dTO.getBranchId());
    }
    @Transactional
    @Secured
    @Path("/savaMainGroupsList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<ResItemGroupDTO> savaMainGroupsList(List<ResItemGroupDTO> dTOList) {
        return this.invGroupService.saveList(dTOList);
    }
    
    
    @Transactional
    @Secured
    @Path("/offers")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<ResItemDTO> getOfferItemsForRestaurantMain(ResItemDTO dTO) {
        return this.resItemService.getallResItemByOfferDTO(dTO.getBranchId(), new Date(), dTO.getCurrencySerial());
    }
    
     @Transactional
    @Secured
    @Path("/sliders")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<SliderDTO> getSliderForRestaurantMain(SliderDTO dTO) {
        return this.sliderService.getallSliderByappIdAndPageIdAndPositionNumber(dTO.getBranchId(), dTO.getPageNumber(), dTO.getPositionNumber());
    }
    
    
  


}
