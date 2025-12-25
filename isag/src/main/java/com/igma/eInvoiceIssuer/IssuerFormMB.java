
package com.igma.eInvoiceIssuer;

import com.isag.businessservice.EInvoiceIssuerService;
import com.isag.dto.EInvoiceIssuerDTO;
import com.isag.isag.BaseFormBean;
import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

/**
 *
 * @author ITSHOP
 */
@Named(value = "issuerFromMB")
@ViewScoped
public class IssuerFormMB extends BaseFormBean {

    @EJB
    EInvoiceIssuerService issuerService;
    
    private EInvoiceIssuerDTO issuerDTO ;

    @Override
    public String save() {
      issuerService.save(getIssuerDTO(), getUserData().getUserlogin());
      return "";
    }

    @Override
//    @PostConstruct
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

    /**
     * @return the issuerDTO
     */
    public EInvoiceIssuerDTO getIssuerDTO() {
        if(issuerDTO == null){
        issuerDTO = new EInvoiceIssuerDTO();
        }
        return issuerDTO;
    }

    /**
     * @param issuerDTO the issuerDTO to set
     */
    public void setIssuerDTO(EInvoiceIssuerDTO issuerDTO) {
        this.issuerDTO = issuerDTO;
    }
    
     public void reset() {
         setIssuerDTO(new EInvoiceIssuerDTO());
    }
 
}
