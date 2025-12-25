/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

/**
 *
 * @author IT Shop
 */
public class RecipeDTO extends BaseEntityDTO {

    private Integer itemId;
    private Integer itemMasterId;
    private String itemCode;
    private String itemCodeMaster;
    private Integer number;
    private Integer symbolId;

    public RecipeDTO() {
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RecipeDTO)) {
            return false;
        }
        RecipeDTO other = (RecipeDTO) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.entity.Recibe[ id=" + id + " ]";
    }

    /**
     * @return the itemId
     */
    public Integer getItemId() {
        return itemId;
    }

    /**
     * @param itemId the itemId to set
     */
    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    /**
     * @return the number
     */
    public Integer getNumber() {
        return number;
    }

    /**
     * @param number the number to set
     */
    public void setNumber(Integer number) {
        this.number = number;
    }

    /**
     * @return the symbolId
     */
    public Integer getSymbolId() {
        return symbolId;
    }

    /**
     * @param symbolId the symbolId to set
     */
    public void setSymbolId(Integer symbolId) {
        this.symbolId = symbolId;
    }

    /**
     * @return the itemMasterId
     */
    public Integer getItemMasterId() {
        return itemMasterId;
    }

    /**
     * @param itemMasterId the itemMasterId to set
     */
    public void setItemMasterId(Integer itemMasterId) {
        this.itemMasterId = itemMasterId;
    }

    /**
     * @return the itemCode
     */
    public String getItemCode() {
        return itemCode;
    }

    /**
     * @param itemCode the itemCode to set
     */
    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    /**
     * @return the itemCodeMaster
     */
    public String getItemCodeMaster() {
        return itemCodeMaster;
    }

    /**
     * @param itemCodeMaster the itemCodeMaster to set
     */
    public void setItemCodeMaster(String itemCodeMaster) {
        this.itemCodeMaster = itemCodeMaster;
    }

}
