/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.api.dto.GeneralDataMobileAPI;
import com.isag.api.dto.GeneralItemAPI;
import com.isag.api.dto.ProWorkOrderDetailRecipeAPI;
import com.isag.api.dto.ProWorkOrderHeadAPI;
import com.isag.businessservice.ProWorkOrderDetailService;
import com.isag.businessservice.ProWorkOrderHeadService;
import com.isag.businessservice.RecipeService;
import com.isag.bussinessservice.global.AutoCompleteService;
import com.isag.dto.InvDetailDTO;
import com.isag.entity.Branch;
import com.isag.entity.IsagCompany;
import com.isag.entity.IsagUser;
import com.isag.views.ItemsBarcodesDetailsView;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
//import javax.faces.context.ExternalContext;
//import javax.faces.context.FacesContext;
//import javax.servlet.ServletContext;
//import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/ProWorkOrderDetail")

public class ProWorkOrderDetailRest {

    @EJB
    private ProWorkOrderDetailService proWorkOrderDetailService;

    @EJB
    private ProWorkOrderHeadService proWorkOrderHeadService;

    @EJB
    AutoCompleteService autoCompleteService;

//    @EJB
//    private ServletContext context;
    @EJB
    RecipeService recipeService;

    @Transactional
    @Path("proWorkListByCost")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GeneralDataMobileAPI> proWorkListByCost(GeneralDataMobileAPI dTO) {
        return this.proWorkOrderDetailService.FindProWorkOrderDetailDTOListByCost(dTO.getBranchId(), dTO.getDateFrom(), dTO.getDateTo());
    }

    @Transactional
    @Path("proWorkListByCostAndName")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GeneralDataMobileAPI> proWorkListByCostAndName(GeneralDataMobileAPI dTO) {
        return this.proWorkOrderDetailService.FindProWorkOrderDetailDTOListByCostGroupInventory(dTO.getBranchId(), dTO.getDateFrom(), dTO.getDateTo());
    }

    @Transactional
    @Path("proWorkListByCostAndDate")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GeneralDataMobileAPI> proWorkListByCostAndDate(GeneralDataMobileAPI dTO) {
        return this.proWorkOrderDetailService.FindProWorkOrderDetailDTOListByCostAndInventoryId(dTO.getBranchId(), dTO.getDateFrom(), dTO.getDateTo(), dTO.getInventoryId());
    }

    @Transactional
    @Path("proWorkDetailListByHeadId")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<InvDetailDTO> getProWorkDetailListByHeadId(InvDetailDTO dTO) {
        return this.proWorkOrderDetailService.getproWorkOrderDetailDTOListByHeadId(dTO.getId(), dTO.getBranchId());
    }

    @Transactional
    @Path("itemList")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<GeneralItemAPI> findItemList(GeneralItemAPI dTO) {
        List<GeneralItemAPI> generalItemAPIList = new ArrayList<>();
        if (dTO != null) {
            generalItemAPIList = autoCompleteService.findItemByBranchIdAndTypeCate(dTO.getBranchId(), null);
        }
        return generalItemAPIList;
    }

    @Transactional
    @Path("getRecipeByItemId")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<ProWorkOrderDetailRecipeAPI> getRecipeByItemId(InvDetailDTO dTO) {
        List<ProWorkOrderDetailRecipeAPI> proWorkOrderDetailRecipeAPIList = new ArrayList<>();
        if (dTO != null && dTO.getItemIdAPI() != null) {
            proWorkOrderDetailRecipeAPIList = recipeService.getRecibeDtoListByItemAPI(dTO.getBranchId(), dTO.getItemIdAPI());
        }
        return proWorkOrderDetailRecipeAPIList;
    }

    @Transactional
    @Path("saveProworkAndRecipe")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public ProWorkOrderHeadAPI saveProworkAndRecipe(ProWorkOrderHeadAPI dTO) {
        IsagUser isagUser = new IsagUser();
        isagUser.setId(dTO.getCreatedBy());
        Branch branch = new Branch();
        branch.setId(dTO.getBranchId());
        isagUser.setBranchId(branch);
        IsagCompany isagCompany = new IsagCompany();
        isagCompany.setId(dTO.getCompanyId());
        isagUser.setCompanyId(isagCompany);
        proWorkOrderHeadService.saveAPIHead(dTO, isagUser);
        dTO.setMsg("success");
        return  dTO ;
    }

    @Transactional
    @Path("getRecipe")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<ProWorkOrderDetailRecipeAPI> getRecipe(InvDetailDTO dTO) {
        List<ProWorkOrderDetailRecipeAPI> proWorkOrderDetailRecipeAPIList = new ArrayList<>();
        if (dTO.getBranchId() != null) {
            proWorkOrderDetailRecipeAPIList = recipeService.getRecibeDtoList(dTO.getBranchId());
        }
        return proWorkOrderDetailRecipeAPIList;
    }

}
