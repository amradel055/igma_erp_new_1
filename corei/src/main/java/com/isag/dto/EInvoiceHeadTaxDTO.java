/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import java.math.BigDecimal;
import java.util.Objects;


public class EInvoiceHeadTaxDTO extends BaseEntityDTO{
    
    private Integer eInvoiceHeadId;

    private Integer taxId;


    private BigDecimal amount;

    
    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof EInvoiceHeadTaxDTO)) {
            return false;
        }
        EInvoiceHeadTaxDTO other = (EInvoiceHeadTaxDTO) object;
        return !((this.getId() == null && other.getId() != null) || (this.getId() != null && !this.id.equals(other.id)));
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
     * @return the eInvoiceHeadId
     */
    public Integer geteInvoiceHeadId() {
        return eInvoiceHeadId;
    }

    /**
     * @param eInvoiceHeadId the eInvoiceHeadId to set
     */
    public void seteInvoiceHeadId(Integer eInvoiceHeadId) {
        this.eInvoiceHeadId = eInvoiceHeadId;
    }

    
}
