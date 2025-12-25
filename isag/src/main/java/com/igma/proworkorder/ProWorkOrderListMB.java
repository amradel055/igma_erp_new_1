/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.igma.proworkorder;

import com.isag.businessservice.ProWorkOrderDetaailRecipeService;
import com.isag.businessservice.ProWorkOrderDetailService;
import com.isag.businessservice.ProWorkOrderHeadService;
import com.isag.dto.proWorkOrderHeadDTO;
import com.isag.isag.BaseListBean;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

/**
 *
 * @author hq004
 */
@Named(value = "proWorkOrderListMB")
@ViewScoped
public class ProWorkOrderListMB extends BaseListBean {

    @EJB
    ProWorkOrderHeadService proWorkOrderHeadService;
    @EJB
    ProWorkOrderDetailService proWorkOrderDetailService;
    @EJB
    ProWorkOrderDetaailRecipeService ProWorkOrderDetaailRecipeService;

    private List<proWorkOrderHeadDTO> proWorkOrderHeadDTOList;

//    private List<proWorkOrderHeadDTO> proWorkOrderHeadDTOList2;

    private proWorkOrderHeadDTO workOrderHeadDTO;
//        private proWorkOrderHeadDTO workOrderHeadDTO2;


    @PostConstruct
    @Override
    public void init() {
        setProWorkOrderHeadDTOList(proWorkOrderHeadService.getAllProWorkOrder(getUserData().getUserBranch().getId()));
//        setProWorkOrderHeadDTOList2(proWorkOrderHeadService.getAllProWorkOrder2(getUserData().getUserBranch().getId()));

    }

    @Override
    public void delete() {
        if (getWorkOrderHeadDTO() != null && getWorkOrderHeadDTO().getId() != null) {
            proWorkOrderHeadService.delete(getWorkOrderHeadDTO().getId(), getUserData().getUser());
            getProWorkOrderHeadDTOList().remove(getWorkOrderHeadDTO());
        }
    }

//    public void updateActive() {
//        if (getWorkOrderHeadDTO2() != null && getWorkOrderHeadDTO2().getId() != null && getWorkOrderHeadDTO2().getActive() == true ) {
//            proWorkOrderHeadService.updateActive(getWorkOrderHeadDTO2().getId());
//            getProWorkOrderHeadDTOList2().remove(getWorkOrderHeadDTO2());
//        }
//    }

    @Override
    public void filter() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public String goToAdd() {
        try {
            ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
            context.getSessionMap().put("ScreenMode", "addproworkorder");
            exit("../proWorkOrder/proworkorderForm.xhtml");

            return "";
        } catch (Exception e) {
            saveError(e, "proWorkOrderListMB", "goToAdd");
            return null;
        }
    }

    @Override
    public String goToEdit() {
        try {
            if (getWorkOrderHeadDTO() != null && getWorkOrderHeadDTO().getId() != null) {
                ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
                context.getSessionMap().put("proWorkOrderSelect", getWorkOrderHeadDTO().getId());
                context.getSessionMap().put("ScreenMode", "Editproworkorder");
                exit("../proWorkOrder/proworkorderForm.xhtml");
                return "";
            } else {
                return "";
            }
        } catch (Exception e) {
            saveError(e, "proWorkOrderListMB", "goToEdit");
            return null;
        }
    }

    @Override
    public void load() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public String getScreenName() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * @return the proWorkOrderHeadDTOList
     */
    public List<proWorkOrderHeadDTO> getProWorkOrderHeadDTOList() {
        if (proWorkOrderHeadDTOList == null) {
            setProWorkOrderHeadDTOList(new ArrayList<>());
        }
        return proWorkOrderHeadDTOList;
    }

    /**
     * @param proWorkOrderHeadDTOList the proWorkOrderHeadDTOList to set
     */
    public void setProWorkOrderHeadDTOList(List<proWorkOrderHeadDTO> proWorkOrderHeadDTOList) {
        this.proWorkOrderHeadDTOList = proWorkOrderHeadDTOList;
    }

    /**
     * @return the workOrderHeadDTO
     */
    public proWorkOrderHeadDTO getWorkOrderHeadDTO() {
        if(workOrderHeadDTO == null){
            setWorkOrderHeadDTO(new proWorkOrderHeadDTO());
        }
        return workOrderHeadDTO;
    }

    /**
     * @param workOrderHeadDTO the workOrderHeadDTO to set
     */
    public void setWorkOrderHeadDTO(proWorkOrderHeadDTO workOrderHeadDTO) {
        this.workOrderHeadDTO = workOrderHeadDTO;
    }

//    /**
//     * @return the proWorkOrderHeadDTOList2
//     */
//    public List<proWorkOrderHeadDTO> getProWorkOrderHeadDTOList2() {
//        if (proWorkOrderHeadDTOList2 == null) {
//            setProWorkOrderHeadDTOList2(new ArrayList<>());
//        }
//        return proWorkOrderHeadDTOList2;
//    }
//
//    /**
//     * @param proWorkOrderHeadDTOList2 the proWorkOrderHeadDTOList2 to set
//     */
//    public void setProWorkOrderHeadDTOList2(List<proWorkOrderHeadDTO> proWorkOrderHeadDTOList2) {
//        this.proWorkOrderHeadDTOList2 = proWorkOrderHeadDTOList2;
//    }

//    /**
//     * @return the workOrderHeadDTO2
//     */
//    public proWorkOrderHeadDTO getWorkOrderHeadDTO2() {
//        if(workOrderHeadDTO2 == null){
//            setWorkOrderHeadDTO2(new proWorkOrderHeadDTO());
//        }
//        return workOrderHeadDTO2;
//    }
//
//    /**
//     * @param workOrderHeadDTO2 the workOrderHeadDTO2 to set
//     */
//    public void setWorkOrderHeadDTO2(proWorkOrderHeadDTO workOrderHeadDTO2) {
//        this.workOrderHeadDTO2 = workOrderHeadDTO2;
//    }

}
