/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import com.isag.views.ItemsBarcodesDetailsView;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author IT Shop
 */
public class proWorkOrderDetailDTO extends BaseEntityDTO {

    private Integer itemId;
    private BigDecimal quantity;
    private Integer symbolId;
    private List<ProWorkOrderDetailRecipeDTO> proWorkOrderDetailRecipeDTOList;
    private Integer serial;
    private ItemsBarcodesDetailsView itemsBarcodesDetail;
    private ItemsBarcodesDetailsView itemsBarcodesDetailTrans;
    private Boolean isEdit;

    public proWorkOrderDetailDTO() {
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
        if (!(object instanceof proWorkOrderDetailDTO)) {
            return false;
        }
        proWorkOrderDetailDTO other = (proWorkOrderDetailDTO) object;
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
     * @return the quantity
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    /**
     * @param quantity the quantity to set
     */
    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    /**
     * @return the proWorkOrderDetailRecipeDTOList
     */
    public List<ProWorkOrderDetailRecipeDTO> getProWorkOrderDetailRecipeDTOList() {
        if (proWorkOrderDetailRecipeDTOList == null) {
            proWorkOrderDetailRecipeDTOList = new ArrayList<>();
        }
        return proWorkOrderDetailRecipeDTOList;
    }

    /**
     * @param proWorkOrderDetailRecipeDTOList the
     * proWorkOrderDetailRecipeDTOList to set
     */
    public void setProWorkOrderDetailRecipeDTOList(List<ProWorkOrderDetailRecipeDTO> proWorkOrderDetailRecipeDTOList) {
        this.proWorkOrderDetailRecipeDTOList = proWorkOrderDetailRecipeDTOList;
    }

    /**
     * @return the serial
     */
    public Integer getSerial() {
        return serial;
    }

    /**
     * @param serial the serial to set
     */
    public void setSerial(Integer serial) {
        this.serial = serial;
    }

    /**
     * @return the itemsBarcodesDetail
     */
    public ItemsBarcodesDetailsView getItemsBarcodesDetail() {
        return itemsBarcodesDetail;
    }

    /**
     * @param itemsBarcodesDetail the itemsBarcodesDetail to set
     */
    public void setItemsBarcodesDetail(ItemsBarcodesDetailsView itemsBarcodesDetail) {
        this.itemsBarcodesDetail = itemsBarcodesDetail;
    }

    /**
     * @return the itemsBarcodesDetailTrans
     */
    public ItemsBarcodesDetailsView getItemsBarcodesDetailTrans() {
        return itemsBarcodesDetailTrans;
    }

    /**
     * @param itemsBarcodesDetailTrans the itemsBarcodesDetailTrans to set
     */
    public void setItemsBarcodesDetailTrans(ItemsBarcodesDetailsView itemsBarcodesDetailTrans) {
        this.itemsBarcodesDetailTrans = itemsBarcodesDetailTrans;
    }
      /**
     * @return the isEdit
     */
    public Boolean getIsEdit() {
        if (isEdit == null) {
            isEdit = false;
        }
        return isEdit;
    }

    /**
     * @param isEdit the isEdit to set
     */
    public void setIsEdit(Boolean isEdit) {
        this.isEdit = isEdit;
    }

}
