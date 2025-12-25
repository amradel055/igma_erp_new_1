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
@Table(name = "e_invoice_detail")
public class EInvoiceDetail extends BaseEntity {

    @Column(name = "description")
    private String description;

    @Column(name = "item_type")
    private String itemType;

    @Column(name = "item_code")
    private String itemCode;

    @Column(name = "unit_type")
    private String unitType;

    @Column(name = "quantity")
    private BigDecimal quantity;

    @Column(name = "currency_sold")
    private String currencySold;

    @Column(name = "amount_EGP")
    private BigDecimal amountEGP;

    @Column(name = "amount_sold")
    private BigDecimal amountSold;

    @Column(name = "currency_exchange_rate")
    private BigDecimal currencyExchangeRate;

    @Column(name = "sales_total")
    private BigDecimal salesTotal;

    @Column(name = "total")
    private BigDecimal total;

    @Column(name = "value_difference")
    private BigDecimal valueDifference;

    @Column(name = "total_taxable_fees")
    private BigDecimal totalTaxableFees;

    @Column(name = "net_total")
    private BigDecimal netTotal;

    @Column(name = "items_discount")
    private BigDecimal itemsDiscount;

    @Column(name = "discount_rate")
    private BigDecimal discountRate;

    @Column(name = "discount_amount")
    private BigDecimal discountAmount;

    @Column(name = "internal_code")
    private String internalCode;

    @JoinColumn(name = "e_invoice_head_id", referencedColumnName = "id")
    @ManyToOne
    private EInvoiceHead eInvoiceHeadId;

    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof EInvoiceDetail)) {
            return false;
        }
        EInvoiceDetail other = (EInvoiceDetail) object;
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

    /**
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * @return the itemType
     */
    public String getItemType() {
        return itemType;
    }

    /**
     * @param itemType the itemType to set
     */
    public void setItemType(String itemType) {
        this.itemType = itemType;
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
     * @return the unitType
     */
    public String getUnitType() {
        return unitType;
    }

    /**
     * @param unitType the unitType to set
     */
    public void setUnitType(String unitType) {
        this.unitType = unitType;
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
     * @return the currencySold
     */
    public String getCurrencySold() {
        return currencySold;
    }

    /**
     * @param currencySold the currencySold to set
     */
    public void setCurrencySold(String currencySold) {
        this.currencySold = currencySold;
    }

    /**
     * @return the amountEGP
     */
    public BigDecimal getAmountEGP() {
        return amountEGP;
    }

    /**
     * @param amountEGP the amountEGP to set
     */
    public void setAmountEGP(BigDecimal amountEGP) {
        this.amountEGP = amountEGP;
    }

    /**
     * @return the amountSold
     */
    public BigDecimal getAmountSold() {
        return amountSold;
    }

    /**
     * @param amountSold the amountSold to set
     */
    public void setAmountSold(BigDecimal amountSold) {
        this.amountSold = amountSold;
    }

    /**
     * @return the currencyExchangeRate
     */
    public BigDecimal getCurrencyExchangeRate() {
        return currencyExchangeRate;
    }

    /**
     * @param currencyExchangeRate the currencyExchangeRate to set
     */
    public void setCurrencyExchangeRate(BigDecimal currencyExchangeRate) {
        this.currencyExchangeRate = currencyExchangeRate;
    }

    /**
     * @return the salesTotal
     */
    public BigDecimal getSalesTotal() {
        return salesTotal;
    }

    /**
     * @param salesTotal the salesTotal to set
     */
    public void setSalesTotal(BigDecimal salesTotal) {
        this.salesTotal = salesTotal;
    }

    /**
     * @return the total
     */
    public BigDecimal getTotal() {
        return total;
    }

    /**
     * @param total the total to set
     */
    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    /**
     * @return the valueDifference
     */
    public BigDecimal getValueDifference() {
        return valueDifference;
    }

    /**
     * @param valueDifference the valueDifference to set
     */
    public void setValueDifference(BigDecimal valueDifference) {
        this.valueDifference = valueDifference;
    }

    /**
     * @return the totalTaxableFees
     */
    public BigDecimal getTotalTaxableFees() {
        return totalTaxableFees;
    }

    /**
     * @param totalTaxableFees the totalTaxableFees to set
     */
    public void setTotalTaxableFees(BigDecimal totalTaxableFees) {
        this.totalTaxableFees = totalTaxableFees;
    }

    /**
     * @return the netTotal
     */
    public BigDecimal getNetTotal() {
        return netTotal;
    }

    /**
     * @param netTotal the netTotal to set
     */
    public void setNetTotal(BigDecimal netTotal) {
        this.netTotal = netTotal;
    }

    /**
     * @return the itemsDiscount
     */
    public BigDecimal getItemsDiscount() {
        return itemsDiscount;
    }

    /**
     * @param itemsDiscount the itemsDiscount to set
     */
    public void setItemsDiscount(BigDecimal itemsDiscount) {
        this.itemsDiscount = itemsDiscount;
    }

    /**
     * @return the discountRate
     */
    public BigDecimal getDiscountRate() {
        return discountRate;
    }

    /**
     * @param discountRate the discountRate to set
     */
    public void setDiscountRate(BigDecimal discountRate) {
        this.discountRate = discountRate;
    }

    /**
     * @return the discountAmount
     */
    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    /**
     * @param discountAmount the discountAmount to set
     */
    public void setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
    }

    /**
     * @return the internalCode
     */
    public String getInternalCode() {
        return internalCode;
    }

    /**
     * @param internalCode the internalCode to set
     */
    public void setInternalCode(String internalCode) {
        this.internalCode = internalCode;
    }

}
