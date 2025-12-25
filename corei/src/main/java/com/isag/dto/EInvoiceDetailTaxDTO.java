/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import com.isag.entity.*;
import java.math.BigDecimal;
import java.util.Objects;


public class EInvoiceDetailTaxDTO extends BaseEntityDTO{
    

    private Integer taxId;
    
    private Integer subTaxId;
    
    private Integer detailId;

    private BigDecimal amount;

    private BigDecimal rate;
 

    
    
    
    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof EInvoiceHeadTax)) {
            return false;
        }
        EInvoiceHeadTax other = (EInvoiceHeadTax) object;
        return !((this.getId() == null && other.getId() != null) || (this.getId() != null && !this.id.equals(other.getId())));
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 71 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public String toString() {
        return "com.entity.GeneralJornal[ id=" + getId() + " ]";
    }



    /**
     * @return the detailId
     */
    public Integer getDetailId() {
        return detailId;
    }

    /**
     * @param detailId the detailId to set
     */
    public void setDetailId(Integer detailId) {
        this.detailId = detailId;
    }

    /**
     * @return the amount
     */
    public BigDecimal getAmount() {
        return amount;
    }

    /**
     * @param amount the amount to set
     */
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    /**
     * @return the rate
     */
    public BigDecimal getRate() {
        return rate;
    }

    /**
     * @param rate the rate to set
     */
    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    /**
     * @return the taxId
     */
    public Integer getTaxId() {
        return taxId;
    }

    /**
     * @param taxId the taxId to set
     */
    public void setTaxId(Integer taxId) {
        this.taxId = taxId;
    }

    /**
     * @return the subTaxId
     */
    public Integer getSubTaxId() {
        return subTaxId;
    }

    /**
     * @param subTaxId the subTaxId to set
     */
    public void setSubTaxId(Integer subTaxId) {
        this.subTaxId = subTaxId;
    }


    
}
