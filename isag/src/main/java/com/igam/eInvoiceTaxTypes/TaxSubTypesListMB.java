
package com.igam.eInvoiceTaxTypes;

import com.isag.businessservice.TaxSubTypesService;
import com.isag.dto.TaxSubTypesDTO;
import com.isag.isag.BaseListBean;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

/**
 *
 * @author ITSHOP
 */
@Named(value = "taxSubTypesListMB")
@ViewScoped
public class TaxSubTypesListMB extends BaseListBean {

    @EJB
    TaxSubTypesService taxSubTypesService;

    private List<TaxSubTypesDTO> taxSubTypeList;

    private Integer taxSelected;

    @Override
    @PostConstruct
    public void init() {
        setTaxSubTypeList(taxSubTypesService.getTaxSubTypesListByBranchId(getUserData().getUserBranch().getId()));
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
        exit("../eInvoiceTaxTypes/taxTypeForm.xhtml");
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
     * @return the taxSelected
     */
    public Integer getTaxSelected() {
        return taxSelected;
    }

    /**
     * @param taxSelected the taxSelected to set
     */
    public void setTaxSelected(Integer taxSelected) {
        this.taxSelected = taxSelected;
    }

    /**
     * @return the taxSubTypeList
     */
    public List<TaxSubTypesDTO> getTaxSubTypeList() {
        return taxSubTypeList;
    }

    /**
     * @param taxSubTypeList the taxSubTypeList to set
     */
    public void setTaxSubTypeList(List<TaxSubTypesDTO> taxSubTypeList) {
        this.taxSubTypeList = taxSubTypeList;
    }

 
}
