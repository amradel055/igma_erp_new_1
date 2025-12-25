package com.igam.eInvoiceTaxTypes;

import com.isag.businessservice.TaxTypesService;
import com.isag.dto.TaxTypesDTO;
import com.isag.isag.BaseFormBean;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

/**
 *
 * @author ITSHOP
 */
@Named(value = "taxTypesFromMB")
@ViewScoped
public class TaxTypesFromMB extends BaseFormBean {

    @EJB
    TaxTypesService taxTypesService;

    private TaxTypesDTO taxTypeDTO;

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
        String msg = taxTypesService.save(getTaxTypeDTO(), getUserData().getUserlogin());
        reset();
        return msg;
    }

    public String reset() {
        setTaxTypeDTO(new TaxTypesDTO());
        return "";
    }

    /**
     * @return the taxTypeDTO
     */
    public TaxTypesDTO getTaxTypeDTO() {
        if(taxTypeDTO == null){
           taxTypeDTO = new TaxTypesDTO();
        }
        return taxTypeDTO;
    }

    /**
     * @param taxTypeDTO the taxTypeDTO to set
     */
    public void setTaxTypeDTO(TaxTypesDTO taxTypeDTO) {
        this.taxTypeDTO = taxTypeDTO;
    }

}
