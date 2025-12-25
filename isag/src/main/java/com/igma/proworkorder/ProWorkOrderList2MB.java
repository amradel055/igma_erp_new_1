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
@Named(value = "proWorkOrderListMB2")
@ViewScoped
public class ProWorkOrderList2MB extends BaseListBean {

    @EJB
    ProWorkOrderHeadService proWorkOrderHeadService;
    @EJB
    ProWorkOrderDetailService proWorkOrderDetailService;
    @EJB
    ProWorkOrderDetaailRecipeService ProWorkOrderDetaailRecipeService;

    private List<proWorkOrderHeadDTO> proWorkOrderHeadDTOList;

    private proWorkOrderHeadDTO workOrderHeadDTO;


    @PostConstruct
    @Override
    public void init() {
        setProWorkOrderHeadDTOList(proWorkOrderHeadService.getAllProWorkOrder2(getUserData().getUserBranch().getId()));

    }


    public void updateActive() {
        if (getWorkOrderHeadDTO() != null && getWorkOrderHeadDTO().getId() != null  ) {
            proWorkOrderHeadService.updateActive(getWorkOrderHeadDTO().getId());
            getProWorkOrderHeadDTOList().remove(getWorkOrderHeadDTO());
        }
    }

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

    @Override
    public void delete() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }



}
