package com.isag.rest;

import com.isag.api.dto.globalAPiDTO;
import com.isag.businessservice.InvItemService;
import com.isag.businessservice.ResItemGroupService;
import com.isag.businessservice.ResItemService;
import com.isag.businessservice.SymbolService;
import com.isag.dto.ResItemDTO;
import com.isag.dto.ResItemGroupDTO;
import com.isag.dto.SymbolDTO;
import java.util.ArrayList;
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
@Path("/restaurantGroup")
public class RestaurantCategoryScreenController {

    @EJB
    private ResItemGroupService resItemGroupService;
    @EJB
    private InvItemService invItemService;

    @EJB
    ResItemService resItemService;

    @EJB
    SymbolService symbolService;

    @Transactional
    @Path("saveItemsList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<ResItemDTO> getOfferItemsForRestaurantMain(List<ResItemDTO> dTOList) {
        return this.resItemService.saveList(dTOList);
    }

    @Transactional
    @Path("groupItems")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<ResItemDTO> getOfferItemsForRestaurantMain(ResItemDTO dTO) {
        if (dTO.getGroupId() != null) {
            return resItemService.getallResItemByBranchIdAndGroupIdDTO(dTO.getBranchId() , dTO.getGroupId() , dTO.getCurrencySerial());
        } else {
            return resItemService.getallResItemByBranchIdDTO(dTO.getBranchId() ,dTO.getCurrencySerial());
        }

    }

    @Transactional
    @Path("/symbolList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<SymbolDTO> getSymbolList(SymbolDTO dTO) {
        return this.symbolService.getALLSymbolsByCompanyIdDTO(dTO.getCompanyId());
    }

    @Transactional
    @Path("/groupList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<globalAPiDTO> FindAllGroupDTOList(ResItemGroupDTO dTO) {
        List<ResItemGroupDTO> resItemGroupDTOList = new ArrayList<>();
        List<globalAPiDTO> list = new ArrayList<>();
        if (dTO != null) {
            resItemGroupDTOList = resItemGroupService.getallResItemInvGroupByBranchIdDTO(dTO.getBranchId());
        }
        for (ResItemGroupDTO resItemGroupDTO : resItemGroupDTOList) {
            globalAPiDTO piDTO = new globalAPiDTO();
            piDTO.setId(resItemGroupDTO.getId());
            piDTO.setName(resItemGroupDTO.getName());
            piDTO.setImage(resItemGroupDTO.getImage());
            list.add(piDTO);
        }
        return list;
    }
    
        @Transactional
    @Path("/saveSymbolsList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<SymbolDTO> getSymbolsList(SymbolDTO dTO) {
        return this.symbolService.getALLSymbolsByCompanyIdDTO(dTO.getCompanyId());
    }

}


  
