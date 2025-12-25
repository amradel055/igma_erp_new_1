/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "tax_sub_types")
public class TaxSubTypes extends BaseEntity {

    @Column(name = "code")
    private String code;

    @Column(name = "english_description")
    private String englishDescription;

    @Column(name = "arabic_description")
    private String arabicDescription;

    @JoinColumn(name = "tax_type_id", referencedColumnName = "id")
    @ManyToOne
    private TaxTypes taxTypeId;

    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TaxSubTypes)) {
            return false;
        }
        TaxSubTypes other = (TaxSubTypes) object;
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
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * @param code the code to set
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * @return the englishDescription
     */
    public String getEnglishDescription() {
        return englishDescription;
    }

    /**
     * @param englishDescription the englishDescription to set
     */
    public void setEnglishDescription(String englishDescription) {
        this.englishDescription = englishDescription;
    }

    /**
     * @return the arabicDescription
     */
    public String getArabicDescription() {
        return arabicDescription;
    }

    /**
     * @param arabicDescription the arabicDescription to set
     */
    public void setArabicDescription(String arabicDescription) {
        this.arabicDescription = arabicDescription;
    }

    /**
     * @return the taxTypeId
     */
    public TaxTypes getTaxTypeId() {
        return taxTypeId;
    }

    /**
     * @param taxTypeId the taxTypeId to set
     */
    public void setTaxTypeId(TaxTypes taxTypeId) {
        this.taxTypeId = taxTypeId;
    }

}
