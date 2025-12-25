/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.igma.eInvoiceIssuer;

import com.isag.businessservice.EInvoiceIssuerService;
import com.isag.dto.EInvoiceIssuerDTO;
import com.isag.isag.BaseListBean;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

/**
 *
 * @author ITSHOP
 */
@Named(value = "issuerListMB")
@ViewScoped
public class IssuerListMB extends BaseListBean {

    @EJB
    EInvoiceIssuerService issuerService;

    private List<EInvoiceIssuerDTO> issuersList;

    private Integer issuerSelected;

    @Override
    @PostConstruct
    public void init() {
        setIssuersList(issuerService.getIssueraListByBranchId(getUserData().getUserBranch().getId()));
    }

    @Override
    public void delete() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void filter() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String goToAdd() {
        exit("../eInvoiceIssuer/issuerForm.xhtml");
        return "" ;
    }

    @Override
    public String goToEdit() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void load() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getScreenName() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    /**
     * @return the issuersList
     */
    public List<EInvoiceIssuerDTO> getIssuersList() {
        return issuersList;
    }

    /**
     * @param issuersList the issuersList to set
     */
    public void setIssuersList(List<EInvoiceIssuerDTO> issuersList) {
        this.issuersList = issuersList;
    }

    /**
     * @return the issuerSelected
     */
    public Integer getIssuerSelected() {
        return issuerSelected;
    }

    /**
     * @param issuerSelected the issuerSelected to set
     */
    public void setIssuerSelected(Integer issuerSelected) {
        this.issuerSelected = issuerSelected;
    }

}
