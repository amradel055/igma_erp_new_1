/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.igma.entertainmentevents;

import com.isag.api.dto.EntertainmentEventsDTOAPI;
import com.isag.businessservice.EntertainmentEventsService;
import com.isag.businessservice.InvInventoryService;
import com.isag.businessservice.OrganizationSiteService;
import com.isag.bussinessservice.global.AutoCompleteService;
import com.isag.converter.InvOrganizationSiteDTOConverter;
import com.isag.dto.InvInventoryDTO;
import com.isag.dto.InvOrganizationSiteDTO;
import com.isag.isag.BaseFormBean;
import com.isag.print.IReportService;
import com.isag.print.IReportServiceImpl;
import java.io.IOException;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import net.sf.jasperreports.engine.JRException;

/**
 *
 * @author Lenovo
 */
@Named(value = "entertainmentEventsFormMB")
@ViewScoped
public class EntertainmentEventsFormMB extends BaseFormBean {

    @EJB
    EntertainmentEventsService entertainmentEventsService;

    @EJB
    private AutoCompleteService autoCompleteService;

    @EJB
    private OrganizationSiteService organizationSiteService;
    
    @EJB
    InvInventoryService invInventoryService;
    
    IReportService iReportService = new IReportServiceImpl();

    private EntertainmentEventsDTOAPI entertainmentEventsDTOAPI;

    private List<InvOrganizationSiteDTO> invOrganizationSiteDTOList;

    private InvOrganizationSiteDTOConverter organizationSiteDTOConvertor;

    private Boolean isEdit;

    private InvOrganizationSiteDTO invOrganizationSiteDTOSelected;

    @Override
    public String save() {
        entertainmentEventsDTOAPI = entertainmentEventsService.save(entertainmentEventsDTOAPI, getUserData().getUser());
        msgSave(entertainmentEventsDTOAPI.getMsg());
        return "";
    }

    @Override
    @PostConstruct
    public void init() {
        if (getScreenMode() != null && getScreenMode().equalsIgnoreCase("addEntertainmentEvents")) {
            isEdit = Boolean.FALSE;
            getInvOrganizationSiteDTOList();
        } else if (getScreenMode() != null && getScreenMode().equalsIgnoreCase("editEntertainmentEvents")) {
            isEdit = Boolean.TRUE;
            Integer id = (Integer) getContext().getSessionMap().get("EntertainmentEventsSelected");
            entertainmentEventsDTOAPI = entertainmentEventsService.findEntertainmentEventsDTOById(id);
        }
    }

    public void addNewCustomer2() {
        getEntertainmentEventsDTOAPI().setOrganizationSite(organizationSiteService.addNewCustomer(getInvOrganizationSiteDTOSelected(), getInvOrganizationSiteDTOList(), getUserData().getUser()));
        setInvOrganizationSiteDTOSelected(getEntertainmentEventsDTOAPI().getOrganizationSite());
        setIsEdit(true);
        CloseDlg("dlg3");
    }

    public List<InvOrganizationSiteDTO> getInvOrganizationSiteDTOList() {
        if (invOrganizationSiteDTOList == null) {
            setInvOrganizationSiteDTOList(autoCompleteService.autoCompleteOrganizationSiteDTO(getUserData().getUserBranch().getId(), Boolean.TRUE, 0, null));
            setOrganizationSiteDTOConvertor(new InvOrganizationSiteDTOConverter(getInvOrganizationSiteDTOList()));
        }
        return invOrganizationSiteDTOList;
    }

    public List<InvOrganizationSiteDTO> completeCustomerFrom(String query) {
        invOrganizationSiteDTOList = autoCompleteService.autoCompleteOrganizationSiteDTO(getUserData().getUserBranch().getId(), Boolean.TRUE, 0, query);
        organizationSiteDTOConvertor = new InvOrganizationSiteDTOConverter(invOrganizationSiteDTOList);
        return invOrganizationSiteDTOList;

    }

    public void print() {
        InvInventoryDTO inventoryDTO = invInventoryService.findInventoryDTO(getUserData().getInventoryDTOList().get(0).getId());
        getEntertainmentEventsDTOAPI().setInvInventoryId(inventoryDTO);
        iReportService.printReportEntertainmentEvents(getEntertainmentEventsDTOAPI(), getUserData());
    }
    
    public void printTax() {
        InvInventoryDTO inventoryDTO = invInventoryService.findInventoryDTO(getUserData().getInventoryDTOList().get(0).getId());
        getEntertainmentEventsDTOAPI().setInvInventoryId(inventoryDTO);
        iReportService.printReportEntertainmentEventsTax(getEntertainmentEventsDTOAPI(), getUserData());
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
     * @return the entertainmentEventsDTOAPI
     */
    public EntertainmentEventsDTOAPI getEntertainmentEventsDTOAPI() {
        if (entertainmentEventsDTOAPI == null) {
            entertainmentEventsDTOAPI = new EntertainmentEventsDTOAPI();
        }
        return entertainmentEventsDTOAPI;
    }

    /**
     * @param entertainmentEventsDTOAPI the entertainmentEventsDTOAPI to set
     */
    public void setEntertainmentEventsDTOAPI(EntertainmentEventsDTOAPI entertainmentEventsDTOAPI) {
        this.entertainmentEventsDTOAPI = entertainmentEventsDTOAPI;
    }

    /**
     * @param invOrganizationSiteDTOList the invOrganizationSiteDTOList to set
     */
    public void setInvOrganizationSiteDTOList(List<InvOrganizationSiteDTO> invOrganizationSiteDTOList) {
        this.invOrganizationSiteDTOList = invOrganizationSiteDTOList;
    }

    /**
     * @return the organizationSiteDTOConvertor
     */
    public InvOrganizationSiteDTOConverter getOrganizationSiteDTOConvertor() {
        return organizationSiteDTOConvertor;
    }

    /**
     * @param organizationSiteDTOConvertor the organizationSiteDTOConvertor to
     * set
     */
    public void setOrganizationSiteDTOConvertor(InvOrganizationSiteDTOConverter organizationSiteDTOConvertor) {
        this.organizationSiteDTOConvertor = organizationSiteDTOConvertor;
    }

    /**
     * @return the isEdit
     */
    public Boolean getIsEdit() {
        return isEdit;
    }

    /**
     * @param isEdit the isEdit to set
     */
    public void setIsEdit(Boolean isEdit) {
        this.isEdit = isEdit;
    }

    /**
     * @return the invOrganizationSiteDTOSelected
     */
    public InvOrganizationSiteDTO getInvOrganizationSiteDTOSelected() {
        if (invOrganizationSiteDTOSelected == null) {
            invOrganizationSiteDTOSelected = new InvOrganizationSiteDTO();
        }
        return invOrganizationSiteDTOSelected;
    }

    /**
     * @param invOrganizationSiteDTOSelected the invOrganizationSiteDTOSelected
     * to set
     */
    public void setInvOrganizationSiteDTOSelected(InvOrganizationSiteDTO invOrganizationSiteDTOSelected) {
        this.invOrganizationSiteDTOSelected = invOrganizationSiteDTOSelected;
    }

}
