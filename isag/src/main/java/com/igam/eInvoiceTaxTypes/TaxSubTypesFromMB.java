package com.igam.eInvoiceTaxTypes;

import com.isag.businessservice.TaxSubTypesService;
import com.isag.dto.TaxSubTypesDTO;
import com.isag.isag.BaseFormBean;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

/**
 *
 * @author ITSHOP
 */
@Named(value = "taxSubTypesFromMB")
@ViewScoped
public class TaxSubTypesFromMB extends BaseFormBean {

    @EJB
    TaxSubTypesService taxSubTypesService;

    private TaxSubTypesDTO taxSubTypeDTO;

    @Override
    @PostConstruct
    public void init() {
    }

    @Override
    public void load() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getScreenName() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String save() {
        String msg = taxSubTypesService.save(getTaxSubTypeDTO(), getUserData().getUserlogin());
        reset();
        return msg;
    }

    public String reset() {
        setTaxSubTypeDTO(new TaxSubTypesDTO());
        return "";
    }


    /**
     * @return the taxSubTypeDTO
     */
    public TaxSubTypesDTO getTaxSubTypeDTO() {
          if(taxSubTypeDTO == null){
           taxSubTypeDTO = new TaxSubTypesDTO();
        }
        return taxSubTypeDTO;
    }

    /**
     * @param taxSubTypeDTO the taxSubTypeDTO to set
     */
    public void setTaxSubTypeDTO(TaxSubTypesDTO taxSubTypeDTO) {
        this.taxSubTypeDTO = taxSubTypeDTO;
    }

}
