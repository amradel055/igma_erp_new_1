/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.report;

import com.isag.businessservice.GlBankService;
import com.isag.businessservice.reports.BankBalanceViewService;
import com.igma.reports.searchBean.CommonSearchBean;
import com.isag.converter.GlBankConverter;
import com.isag.dto.BankBalanceReportBeanNew;
import com.isag.entity.GlBank;
import com.isag.isag.BaseGlAccountReportBean;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import net.sf.jasperreports.engine.JRException;

/**
 *
 * @author hq002
 */
@Named(value = "bankBalanceReportMB")
@ViewScoped
public class BankBalanceReportMB extends BaseGlAccountReportBean {

    /**
     * @return the glBankMap
     */
    public Map<Integer, GlBank> getGlBankMap() {
        return glBankMap;
    }

    /**
     * @param glBankMap the glBankMap to set
     */
    public void setGlBankMap(Map<Integer, GlBank> glBankMap) {
        this.glBankMap = glBankMap;
    }

    private Date dateFrom;
    private Date dateTo;
    private GlBank glBankFrom;
    private GlBank glBankTo;
    private List<GlBank> selectedBanksFrom;
    private List<GlBank> selectedBanksTo;
    private List<GlBank> bankTransactionViewLocalList;
    private GlBankConverter glBankConverter;
    private List<BankBalanceReportBeanNew> bankBalanceReportBeanList;
    private CommonSearchBean commonSearchBean;
    private Map<Integer, GlBank> glBankMap = new HashMap<>();
    @EJB
    GlBankService glBankService;
    @EJB
    BankBalanceViewService bankBalanceViewService;

    @PostConstruct
    public void init() {
        if (getGlYearSelection() != null) {
            load();
            reset();
        } else {
            redirectFinancailYearPage();
        }
        prepareOpeneingBlancesValues(commonSearchBean);
    }

    @Override
    public void reset() {
        bankTransactionViewLocalList = glBankService.getAllGlBankByBranchId(getUserData().getUserBranch().getId());
        glBankConverter = new GlBankConverter(bankTransactionViewLocalList);
        commonSearchBean = new CommonSearchBean();
        selectedBanksFrom = new ArrayList<>();
        selectedBanksTo = new ArrayList<>();
        resetDateFrom();
        resetDateTo();
        loadGlBankMap();
    }

    public void loadGlBankMap() {
        if (bankTransactionViewLocalList != null && !bankTransactionViewLocalList.isEmpty()) {
            for (GlBank bank : bankTransactionViewLocalList) {
                glBankMap.put(bank.getId(), bank);
            }
        }
    }
    
    public void searchNew() {
        // Delegate to main search method which uses service layer
        search();
    }

    @Override
    public void search() {
        // Set dates from search bean or use GL year defaults
        dateFrom = commonSearchBean.getDateFrom() != null ? commonSearchBean.getDateFrom() : getGlYearSelection().getDateFrom();
        dateTo = commonSearchBean.getDateTo() != null ? commonSearchBean.getDateTo() : getGlYearSelection().getDateTo();

        // Delegate all business logic to service layer
        bankBalanceReportBeanList = bankBalanceViewService.searchBankBalanceReport(
                selectedBanksFrom,
                selectedBanksTo,
                dateFrom,
                dateTo,
                getGlYearSelection(),
                getUserData().getUserBranch().getId()
        );
    }


    @Override
    public void checkDate(Boolean dateType) {
        if (dateType) {
            if (checkFinancailYear(commonSearchBean.getDateFrom())) {
                resetDateFrom();
            }
        } else {
            if (checkFinancailYear(commonSearchBean.getDateTo())) {
                resetDateTo();
            }
        }
    }

    public BankBalanceReportBeanNew addOpeneingBalanceToPreviousBalance(Integer accountId, BankBalanceReportBeanNew balanceReportBean) {
        if (accountId != null) {
            balanceReportBean.setBalance((balanceReportBean.getBalance() != null ? balanceReportBean.getBalance() : BigDecimal.ZERO).add(getTotalBalanceMap().get(accountId) != null ? getTotalBalanceMap().get(accountId) : BigDecimal.ZERO));
        }
        return balanceReportBean;
    }

    @Override
    public Map<Integer, BigDecimal> getTotalBalanceMap() {
        return super.getTotalBalanceMap(); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void resetDateFrom() {
        commonSearchBean.setDateFrom(getGlYearSelection() != null ? getGlYearSelection().getDateFrom() : new Date());

    }

    @Override
    public void resetDateTo() {
        commonSearchBean.setDateTo(getGlYearSelection() != null ? getGlYearSelection().getDateTo() : new Date());

    }

    public void checkFinancailYearFrom() {
        if (getDateFrom().before(getGlYearSelection().getDateFrom()) || getDateFrom().after(getGlYearSelection().getDateTo())) {
            resetDateFrom();
            setShowMessageGeneral(true);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, getUserData().getUserDDs().get("ERROR"), "يجب اختيار تاريخ يقع بين الفترة الماليه"));
        }
    }

    public void checkFinancailYearTo() {
        if (getDateTo().before(getGlYearSelection().getDateFrom()) || getDateFrom().after(getGlYearSelection().getDateTo())) {
            resetDateTo();
            setShowMessageGeneral(true);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, getUserData().getUserDDs().get("ERROR"), "يجب اختيار تاريخ يقع بين الفترة الماليه"));
        }
    }

    @Override
    public HashMap prepareReport() {
        Map<String, String> userDDs = getUserData().getUserDDs();
        HashMap hashMap = new HashMap();

        hashMap.put("PrintedBy", getUserData().getUser().getName());
        hashMap.put("branchName", getUserData().getUserBranch().getNameAr());

        hashMap.put("amountText", userDDs.get("AMOUNT"));
        hashMap.put("dateText", userDDs.get("DATE"));
        hashMap.put("dateFromText", userDDs.get("YEAR_FROM"));
        hashMap.put("dateToText", userDDs.get("YEAR_TO"));
        hashMap.put("dateFrom", dateFrom);
        hashMap.put("dateTo", dateTo);
        //hashMap.put("companyImage", getUserData().getImageReportPath());
        hashMap.put("reportNameText", userDDs.get("SAFES_BANK_BALANCES"));
        hashMap.put("recipientText", userDDs.get("SAVE_NUM"));
        hashMap.put("bankNameText", userDDs.get("SAFE_NAME"));
        hashMap.put("importedText", userDDs.get("IMPORT"));
        hashMap.put("exportedText", userDDs.get("EXPORT"));
        hashMap.put("balanceText", userDDs.get("BALANCE"));
        hashMap.put("previousBalanceText", userDDs.get("PREVIOUS_BALANCE"));
        hashMap.put("transactionTypeText", userDDs.get("TRANSACTION"));

        if (isFileExist(getUserData().getImageReportPath())) {
            hashMap.put("companyImage", getUserData().getImageReportPath());
        } else {
            hashMap.put("companyImage", null);
        }

        return hashMap;
    }

    @Override
    public void exportPDF(ActionEvent actionEvent) throws JRException, IOException {
        if (bankBalanceReportBeanList != null && !bankBalanceReportBeanList.isEmpty()) {
            fillReport(prepareReport(), getUserData().getReportPath() + "banksBalanceReport.jasper", bankBalanceReportBeanList, "pdf");
        }
    }
    
    public void exportPDFReciept(ActionEvent actionEvent) throws JRException, IOException {
        if (bankBalanceReportBeanList != null && !bankBalanceReportBeanList.isEmpty()) {
            fillReport(prepareReport(), getUserData().getReportPath() + "banksBalanceReportReceipt.jasper", bankBalanceReportBeanList, "pdf");
        }
    }

    @Override
    public void exportExcel(ActionEvent actionEvent) throws JRException, IOException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void exportHtml(ActionEvent actionEvent) throws JRException, IOException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public String getScreenName() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * @return the dateFrom
     */
    public Date getDateFrom() {
        return dateFrom;
    }

    /**
     * @param dateFrom the dateFrom to set
     */
    public void setDateFrom(Date dateFrom) {
        this.dateFrom = dateFrom;
    }

    /**
     * @return the dateTo
     */
    public Date getDateTo() {
        return dateTo;
    }

    /**
     * @param dateTo the dateTo to set
     */
    public void setDateTo(Date dateTo) {
        this.dateTo = dateTo;
    }


    /**
     * @return the glBankFrom
     */
    public GlBank getGlBankFrom() {
        return glBankFrom;
    }

    /**
     * @param glBankFrom the glBankFrom to set
     */
    public void setGlBankFrom(GlBank glBankFrom) {
        this.glBankFrom = glBankFrom;
    }

    /**
     * @return the glBankTo
     */
    public GlBank getGlBankTo() {
        return glBankTo;
    }

    /**
     * @param glBankTo the glBankTo to set
     */
    public void setGlBankTo(GlBank glBankTo) {
        this.glBankTo = glBankTo;
    }

    /**
     * @return the bankTransactionViewLocalList
     */
    public List<GlBank> getBankTransactionViewLocalList() {
        return bankTransactionViewLocalList;
    }

    /**
     * @param bankTransactionViewLocalList the bankTransactionViewLocalList to
     * set
     */
    public void setBankTransactionViewLocalList(List<GlBank> bankTransactionViewLocalList) {
        this.bankTransactionViewLocalList = bankTransactionViewLocalList;
    }

    /**
     * @return the glBankConverter
     */
    public GlBankConverter getGlBankConverter() {
        return glBankConverter;
    }

    /**
     * @param glBankConverter the glBankConverter to set
     */
    public void setGlBankConverter(GlBankConverter glBankConverter) {
        this.glBankConverter = glBankConverter;
    }

    /**
     * @return the bankBalanceReportBeanList
     */
    public List<BankBalanceReportBeanNew> getBankBalanceReportBeanList() {
        return bankBalanceReportBeanList;
    }

    /**
     * @param bankBalanceReportBeanList the bankBalanceReportBeanList to set
     */
    public void setBankBalanceReportBeanList(List<BankBalanceReportBeanNew> bankBalanceReportBeanList) {
        this.bankBalanceReportBeanList = bankBalanceReportBeanList;
    }


    /**
     * @return the commonSearchBean
     */
    public CommonSearchBean getCommonSearchBean() {
        return commonSearchBean;
    }

    /**
     * @param commonSearchBean the commonSearchBean to set
     */
    public void setCommonSearchBean(CommonSearchBean commonSearchBean) {
        this.commonSearchBean = commonSearchBean;
    }

    /**
     * @return the selectedBanksFrom
     */
    public List<GlBank> getSelectedBanksFrom() {
        return selectedBanksFrom;
    }

    /**
     * @param selectedBanksFrom the selectedBanksFrom to set
     */
    public void setSelectedBanksFrom(List<GlBank> selectedBanksFrom) {
        this.selectedBanksFrom = selectedBanksFrom;
    }

    /**
     * @return the selectedBanksTo
     */
    public List<GlBank> getSelectedBanksTo() {
        return selectedBanksTo;
    }

    /**
     * @param selectedBanksTo the selectedBanksTo to set
     */
    public void setSelectedBanksTo(List<GlBank> selectedBanksTo) {
        this.selectedBanksTo = selectedBanksTo;
    }
}
