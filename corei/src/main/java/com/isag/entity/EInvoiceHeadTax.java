/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import java.math.BigDecimal;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "e_invoice_head_tax")
public class EInvoiceHeadTax extends BaseEntity {

    @JoinColumn(name = "tax_id", referencedColumnName = "id")
    @ManyToOne
    private TaxTypes taxId;

    @JoinColumn(name = "e_invoice_head_id", referencedColumnName = "id")
    @ManyToOne
    private EInvoiceHead eInvoiceHeadId;

    @Column(name = "amount")
    private BigDecimal amount;

    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof EInvoiceHeadTax)) {
            return false;
        }
        EInvoiceHeadTax other = (EInvoiceHeadTax) object;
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
     * @return the branchId
     */
    public Branch getBranchId() {
        return branchId;
    }

    /**
     * @param branchId the branchId to set
     */
    public void setBranchId(Branch branchId) {
        this.branchId = branchId;
    }

    /**
     * @return the taxId
     */
    public TaxTypes getTaxId() {
        return taxId;
    }

    /**
     * @param taxId the taxId to set
     */
    public void setTaxId(TaxTypes taxId) {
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
    public EInvoiceHead geteInvoiceHeadId() {
        return eInvoiceHeadId;
    }

    /**
     * @param eInvoiceHeadId the eInvoiceHeadId to set
     */
    public void seteInvoiceHeadId(EInvoiceHead eInvoiceHeadId) {
        this.eInvoiceHeadId = eInvoiceHeadId;
    }

}
