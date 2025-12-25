/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import java.math.BigDecimal;
import java.util.Date;

public class InventorySetupDTO extends BaseEntityDTO {

    private Boolean negativeSell;
    private Boolean sellBuy;
    private Boolean invSystem;
    private Boolean sellAllow;
    private Boolean transfer;
    private Boolean dateSystem;
    private Integer reservationPeriod;
    private Integer itemCoding;
    private Boolean defaultSalesTax;
    private BigDecimal taxValue;
    private String shopLink;
    private String apiShopUserName;
    private String apiShopPassword;
    private Integer printType;
    private BigDecimal profitValue;
    private Integer recipeForEnd;

    public InventorySetupDTO() {
    }

    public InventorySetupDTO(Integer id) {
        this.id = id;
    }

    public InventorySetupDTO(Integer id, Date creationDate) {
        this.id = id;
    }

    public Boolean getNegativeSell() {
        return negativeSell;
    }

    public void setNegativeSell(Boolean negativeSell) {
        this.negativeSell = negativeSell;
    }

    public Boolean getSellBuy() {
        return sellBuy;
    }

    public void setSellBuy(Boolean sellBuy) {
        this.sellBuy = sellBuy;
    }

    public Boolean getInvSystem() {
        return invSystem;
    }

    public void setInvSystem(Boolean invSystem) {
        this.invSystem = invSystem;
    }

    public Boolean getSellAllow() {
        return sellAllow;
    }

    public void setSellAllow(Boolean sellAllow) {
        this.sellAllow = sellAllow;
    }

    public Boolean getTransfer() {
        return transfer;
    }

    public void setTransfer(Boolean transfer) {
        this.transfer = transfer;
    }

    public Boolean getDateSystem() {
        return dateSystem;
    }

    public void setDateSystem(Boolean dateSystem) {
        this.dateSystem = dateSystem;
    }

    public Integer getReservationPeriod() {
        return reservationPeriod;
    }

    public void setReservationPeriod(Integer reservationPeriod) {
        this.reservationPeriod = reservationPeriod;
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
        if (!(object instanceof InventorySetupDTO)) {
            return false;
        }
        InventorySetupDTO other = (InventorySetupDTO) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.isag.entity.InventorySetup[ id=" + id + " ]";
    }

    public Integer getItemCoding() {
        return itemCoding;
    }

    public void setItemCoding(Integer itemCoding) {
        this.itemCoding = itemCoding;
    }

    public Boolean getDefaultSalesTax() {
        return defaultSalesTax;
    }

    public void setDefaultSalesTax(Boolean defaultSalesTax) {
        this.defaultSalesTax = defaultSalesTax;
    }

    /**
     * @return the taxValue
     */
    public BigDecimal getTaxValue() {
        return taxValue;
    }

    /**
     * @param taxValue the taxValue to set
     */
    public void setTaxValue(BigDecimal taxValue) {
        this.taxValue = taxValue;
    }

    /**
     * @return the shopLink
     */
    public String getShopLink() {
        return shopLink;
    }

    /**
     * @param shopLink the shopLink to set
     */
    public void setShopLink(String shopLink) {
        this.shopLink = shopLink;
    }

    /**
     * @return the apiShopUserName
     */
    public String getApiShopUserName() {
        return apiShopUserName;
    }

    /**
     * @param apiShopUserName the apiShopUserName to set
     */
    public void setApiShopUserName(String apiShopUserName) {
        this.apiShopUserName = apiShopUserName;
    }

    /**
     * @return the apiShopPassword
     */
    public String getApiShopPassword() {
        return apiShopPassword;
    }

    /**
     * @param apiShopPassword the apiShopPassword to set
     */
    public void setApiShopPassword(String apiShopPassword) {
        this.apiShopPassword = apiShopPassword;
    }

    /**
     * @return the printType
     */
    public Integer getPrintType() {
        return printType;
    }

    /**
     * @param printType the printType to set
     */
    public void setPrintType(Integer printType) {
        this.printType = printType;
    }

    /**
     * @return the profitValue
     */
    public BigDecimal getProfitValue() {
        if (profitValue == null) {
            profitValue = BigDecimal.ZERO;
        }
        return profitValue;
    }

    /**
     * @param profitValue the profitValue to set
     */
    public void setProfitValue(BigDecimal profitValue) {
        this.profitValue = profitValue;
    }

    /**
     * @return the recipeForEnd
     */
    public Integer getRecipeForEnd() {
        if (recipeForEnd == null) {
            recipeForEnd = 0;
        }
        return recipeForEnd;
    }

    /**
     * @param recipeForEnd the recipeForEnd to set
     */
    public void setRecipeForEnd(Integer recipeForEnd) {
        this.recipeForEnd = recipeForEnd;
    }

}
