/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.report;

import com.isag.businessservice.InvInventoryService;
import com.isag.businessservice.InvTransferService;
import com.isag.converter.InvInventoryDTOConverter;
import com.isag.dto.InvInventoryDTO;
import com.isag.dto.InvInvoiceDTO;
import com.isag.isag.BaseGlAccountReportBean;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.event.ActionEvent;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import net.sf.jasperreports.engine.JRException;


@Named("transferCostsReport")
@ViewScoped

public class TransferCostsReport extends BaseGlAccountReportBean {

    @EJB
    InvInventoryService invInventoryService;
    @EJB
    InvTransferService invTransferService;

    private Date dateFrom;
    private Date dateTo;
    private InvInventoryDTOConverter invInventoryDTOConverter;
    private List<InvInventoryDTO> invInventoryDTOListFrom;
    private InvInventoryDTO invInventoryDTOFrom;
    private List<InvInventoryDTO> invInventoryDTOListTo;
    private InvInventoryDTO invInventoryDTOTo;

    private List<InvInvoiceDTO> invInvoiceDTOList;

    @PostConstruct
    public void init() {

    }

    @Override
    public void checkDate(Boolean dateType) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void resetDateFrom() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void resetDateTo() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void search() {
        setInvInvoiceDTOList(invTransferService.returnTransferCosts(getUserData().getUserBranch().getId(), getInvInventoryDTOFrom().getId(), getInvInventoryDTOTo().getId(), getDateFrom(), getDateTo()));
    }

    @Override
    public HashMap prepareReport() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void exportPDF(ActionEvent actionEvent) throws JRException, IOException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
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
     * @return the invInventoryDTOListFrom
     */
    public List<InvInventoryDTO> getInvInventoryDTOListFrom() {
        if (invInventoryDTOListFrom == null) {
            setInvInventoryDTOListFrom(invInventoryService.getALLInventoryDTOBYBranch(getUserData().getUserBranch().getId()));
        }
        return invInventoryDTOListFrom;
    }

    /**
     * @param invInventoryDTOListFrom the invInventoryDTOListFrom to set
     */
    public void setInvInventoryDTOListFrom(List<InvInventoryDTO> invInventoryDTOListFrom) {
        this.invInventoryDTOListFrom = invInventoryDTOListFrom;
    }

    /**
     * @return the invInventoryDTOFrom
     */
    public InvInventoryDTO getInvInventoryDTOFrom() {
        if (invInventoryDTOFrom == null) {
            setInvInventoryDTOFrom(new InvInventoryDTO());
        }
        return invInventoryDTOFrom;
    }

    /**
     * @param invInventoryDTOFrom the invInventoryDTOFrom to set
     */
    public void setInvInventoryDTOFrom(InvInventoryDTO invInventoryDTOFrom) {
        this.invInventoryDTOFrom = invInventoryDTOFrom;
    }

    /**
     * @return the invInventoryDTOListTo
     */
    public List<InvInventoryDTO> getInvInventoryDTOListTo() {
        if (invInventoryDTOListTo == null) {
            setInvInventoryDTOListTo(invInventoryService.getALLInventoryDTOBYBranch(getUserData().getUserBranch().getId()));
        }
        return invInventoryDTOListTo;
    }

    /**
     * @param invInventoryDTOListTo the invInventoryDTOListTo to set
     */
    public void setInvInventoryDTOListTo(List<InvInventoryDTO> invInventoryDTOListTo) {
        this.invInventoryDTOListTo = invInventoryDTOListTo;
    }

    /**
     * @return the invInventoryDTOTo
     */
    public InvInventoryDTO getInvInventoryDTOTo() {
        if (invInventoryDTOTo == null) {
            setInvInventoryDTOTo(new InvInventoryDTO());

        }
        return invInventoryDTOTo;
    }

    /**
     * @param invInventoryDTOTo the invInventoryDTOTo to set
     */
    public void setInvInventoryDTOTo(InvInventoryDTO invInventoryDTOTo) {
        this.invInventoryDTOTo = invInventoryDTOTo;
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
     * @return the invInventoryDTOConverter
     */
    public InvInventoryDTOConverter getInvInventoryDTOConverter() {
        return invInventoryDTOConverter;
    }

    /**
     * @param invInventoryDTOConverter the invInventoryDTOConverter to set
     */
    public void setInvInventoryDTOConverter(InvInventoryDTOConverter invInventoryDTOConverter) {
        this.invInventoryDTOConverter = invInventoryDTOConverter;
    }

    /**
     * @return the invInvoiceDTOList
     */
    public List<InvInvoiceDTO> getInvInvoiceDTOList() {
        return invInvoiceDTOList;
    }

    /**
     * @param invInvoiceDTOList the invInvoiceDTOList to set
     */
    public void setInvInvoiceDTOList(List<InvInvoiceDTO> invInvoiceDTOList) {
        this.invInvoiceDTOList = invInvoiceDTOList;
    }

}
