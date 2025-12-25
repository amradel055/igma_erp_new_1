/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import java.util.Objects;


public class TaxSubTypesDTO extends BaseEntityDTO {

    private String code;

    private String englishDescription;

    private String arabicDescription;

    private Integer taxTypeId;


    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TaxSubTypesDTO)) {
            return false;
        }
        TaxSubTypesDTO other = (TaxSubTypesDTO) object;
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
    public Integer getTaxTypeId() {
        return taxTypeId;
    }

    /**
     * @param taxTypeId the taxTypeId to set
     */
    public void setTaxTypeId(Integer taxTypeId) {
        this.taxTypeId = taxTypeId;
    }

}
