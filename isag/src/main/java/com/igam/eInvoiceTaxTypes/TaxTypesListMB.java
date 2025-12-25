
package com.igam.eInvoiceTaxTypes;

import com.isag.businessservice.TaxTypesService;
import com.isag.dto.TaxTypesDTO;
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
@Named(value = "taxTypesListMB")
@ViewScoped
public class TaxTypesListMB extends BaseListBean {

    @EJB
    TaxTypesService taxTypesService;

    private List<TaxTypesDTO> taxTypeList;

    private Integer taxSelected;

    @Override
    @PostConstruct
    public void init() {
        setTaxTypeList(taxTypesService.getTaxTypesListByBranchId(getUserData().getUserBranch().getId()));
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
     * @return the taxTypeList
     */
    public List<TaxTypesDTO> getTaxTypeList() {
        return taxTypeList;
    }

    /**
     * @param taxTypeList the taxTypeList to set
     */
    public void setTaxTypeList(List<TaxTypesDTO> taxTypeList) {
        this.taxTypeList = taxTypeList;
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

 
}
