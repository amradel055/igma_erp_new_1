/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.igma.entertainmentevents;

import com.isag.api.dto.EntertainmentEventsDTOAPI;
import com.isag.businessservice.EntertainmentEventsService;
import com.isag.bussinessservice.global.Utility;
import com.isag.isag.BaseListBean;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import net.sf.jasperreports.engine.JRException;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author Lenovo
 */
@Named(value = "entertainmentEventsListMB")
@ViewScoped
public class EntertainmentEventsListMB extends BaseListBean {

    @EJB
    EntertainmentEventsService entertainmentEventsService;

    private List<EntertainmentEventsDTOAPI> EntertainmentEvents;

    private List<EntertainmentEventsDTOAPI> entertainmentEventsDTOAPIs;

    private EntertainmentEventsDTOAPI EntertainmentEventId;

    private LazyDataModel<EntertainmentEventsDTOAPI> dataModel;

    @Override
    @PostConstruct
    public void init() {
        load();
//        EntertainmentEvents = entertainmentEventsService.getallEntertainmentEventsByBranchIdDTO(getUserData().getUserBranch().getId());
    }

    @Override
    public void delete() {
        try {
            entertainmentEventsService.deleteItemDTO(EntertainmentEventId.getId());
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "تم الجذذف بنجاح", "تم الجذذف بنجاح"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "خطأ", "خطأ فى الحف"));
            saveError(e, "InvPurchaseInvoiceListMB", "delete");
        }
    }

    public void print() throws IOException, JRException {
        entertainmentEventsDTOAPIs = new ArrayList<>();
        entertainmentEventsDTOAPIs.add(EntertainmentEventId);
        fillReport(prepareReport(), getUserData().getReportPath() + "salesReceiptCashEntertainment.jasper", entertainmentEventsDTOAPIs, "pdf");
    }

    public HashMap prepareReport() {
        try {
            HashMap hashMap = new HashMap();

            hashMap.put("PrintedBy", getUserData().getUser().getName());
            hashMap.put("branchName", getUserData().getUserBranch().getNameAr());
            hashMap.put("companyName", getUserData().getCompany().getName());

            if (isFileExist(getUserData().getImageReportPath())) {

                hashMap.put("companyImage", getUserData().getImageReportPath());

            } else {

                hashMap.put("companyImage", null);

            }

            hashMap.put("dayName", Utility.getArabicDayNameFromDate(EntertainmentEventId.getDate()));
            hashMap.put("date", EntertainmentEventId.getDate());

            hashMap.put("customerName", EntertainmentEventId.getOrganizationName());
            hashMap.put("customerPhone", EntertainmentEventId.getOrganizationMobile());
            hashMap.put("area", EntertainmentEventId.getArea());
            hashMap.put("bothNum", EntertainmentEventId.getBothNum());
            hashMap.put("periodFrom", EntertainmentEventId.getPeriodFrom());
            hashMap.put("periodTo", EntertainmentEventId.getPeriodTo());
            hashMap.put("cityName", EntertainmentEventId.getCityName());
            hashMap.put("period", EntertainmentEventId.getPeriod());
            hashMap.put("value", EntertainmentEventId.getValue());
            hashMap.put("firstSide", EntertainmentEventId.getFirstSide());
            hashMap.put("secondSide", EntertainmentEventId.getSecondSide());
            hashMap.put("secondSideSegil", EntertainmentEventId.getSecondSideSegil());
            hashMap.put("firstAccountNumber", EntertainmentEventId.getFirstAccountNumber());
            hashMap.put("ibnNumber", EntertainmentEventId.getIbnNumber());

            return hashMap;
        } catch (Exception e) {
            saveError(e, "InvPurchaseInvoiceListMB", "prepareReport");
            return null;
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
            context.getSessionMap().put("ScreenMode", "addEntertainmentEvents");
            exit("../entertainmentevents/entertainmenteventsform.xhtml");
            return "";
        } catch (Exception e) {
            saveError(e, "EntertainmentEventsListMB", "goToAdd");
            return null;
        }
    }

    @Override
    public String goToEdit() {
        try {
            if (EntertainmentEventId != null) {
                ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
                context.getSessionMap().put("EntertainmentEventsSelected", EntertainmentEventId.getId());
                context.getSessionMap().put("ScreenMode", "editEntertainmentEvents");
                exit("../entertainmentevents/entertainmenteventsform.xhtml");
                return "";
            } else {
                return "";
            }
        } catch (Exception e) {
            saveError(e, "InvPurchaseInvoiceListMB", "goToEdit");
            return null;
        }
    }

    @Override
    public void load() {
        this.setDataModel(new LazyDataModel<EntertainmentEventsDTOAPI>() {
            private static final long serialVersionUID = 1L;

            @Override
            public List<EntertainmentEventsDTOAPI> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
                setRowCount(entertainmentEventsService.getTotalRegistors(getUserData().getUserBranch().getId(), filters).intValue());
                return entertainmentEventsService.getALLEntertainmentEventsByTypeAndBranchId(first, pageSize, sortField, sortOrder.ASCENDING.equals(sortOrder), getUserData().getUserBranch().getId(), filters);
            }
        });
    }

    @Override
    public String getScreenName() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * @return the EntertainmentEvents
     */
    public List<EntertainmentEventsDTOAPI> getEntertainmentEvents() {
        return EntertainmentEvents;
    }

    /**
     * @param EntertainmentEvents the EntertainmentEvents to set
     */
    public void setEntertainmentEvents(List<EntertainmentEventsDTOAPI> EntertainmentEvents) {
        this.EntertainmentEvents = EntertainmentEvents;
    }

    /**
     * @return the EntertainmentEventId
     */
    public EntertainmentEventsDTOAPI getEntertainmentEventId() {
        return EntertainmentEventId;
    }

    /**
     * @param EntertainmentEventId the EntertainmentEventId to set
     */
    public void setEntertainmentEventId(EntertainmentEventsDTOAPI EntertainmentEventId) {
        this.EntertainmentEventId = EntertainmentEventId;
    }

    /**
     * @return the dataModel
     */
    public LazyDataModel<EntertainmentEventsDTOAPI> getDataModel() {
        return dataModel;
    }

    /**
     * @param dataModel the dataModel to set
     */
    public void setDataModel(LazyDataModel<EntertainmentEventsDTOAPI> dataModel) {
        this.dataModel = dataModel;
    }

}
