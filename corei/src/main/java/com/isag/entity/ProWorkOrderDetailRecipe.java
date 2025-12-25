/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author IT Shop
 */
@Entity
@Table(name = "pro_work_order_detail_recipe")
public class ProWorkOrderDetailRecipe extends BaseEntity {

    @Column(name = "serial")
    private Integer serial;
    @JoinColumn(name = "item_id", referencedColumnName = "id")
    @ManyToOne
    private InvItem itemId;
    @Column(name = "quantity")
    private BigDecimal quantity;
    @Column(name = "cost")
    private BigDecimal cost;
    @Column(name = "item_code")
    private String itemCode;
    @JoinColumn(name = "symbol_id", referencedColumnName = "id")
    @ManyToOne
    private Symbol symbolId;
    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;
    @JoinColumn(name = "deleted_by", referencedColumnName = "id")
    @ManyToOne
    private IsagUser deletedBy;
    @Column(name = "deletion_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date deletionDate;
    @JoinColumn(name = "pro_work_order_detail_id", referencedColumnName = "id")
    @ManyToOne
    private ProWorkOrderDetail1 proWorkOrderDetailId;
    @Column(name = "screwing")
    private BigDecimal screwing;
    @Column(name = "cost_avarage")
    private BigDecimal costAvarage;

    public ProWorkOrderDetailRecipe() {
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
        if (!(object instanceof ProWorkOrderDetailRecipe)) {
            return false;
        }
        ProWorkOrderDetailRecipe other = (ProWorkOrderDetailRecipe) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.entity.GmSubscriptions[ id=" + id + " ]";
    }

    /**
     * @return the deletedBy
     */
    public IsagUser getDeletedBy() {
        return deletedBy;
    }

    /**
     * @param deletedBy the deletedBy to set
     */
    public void setDeletedBy(IsagUser deletedBy) {
        this.deletedBy = deletedBy;
    }

    /**
     * @return the deletionDate
     */
    public Date getDeletionDate() {
        return deletionDate;
    }

    /**
     * @param deletionDate the deletionDate to set
     */
    public void setDeletionDate(Date deletionDate) {
        this.deletionDate = deletionDate;
    }

    /**
     * @return the itemId
     */
    public InvItem getItemId() {
        return itemId;
    }

    /**
     * @param itemId the itemId to set
     */
    public void setItemId(InvItem itemId) {
        this.itemId = itemId;
    }

    /**
     * @return the quantity
     */
    public BigDecimal getQuantity() {
        if(quantity == null){
            quantity = BigDecimal.ZERO;
        }
        return quantity;
    }

    /**
     * @param quantity the quantity to set
     */
    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    /**
     * @return the symbolId
     */
    public Symbol getSymbolId() {
        return symbolId;
    }

    /**
     * @param symbolId the symbolId to set
     */
    public void setSymbolId(Symbol symbolId) {
        this.symbolId = symbolId;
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
     * @return the cost
     */
    public BigDecimal getCost() {
        return cost;
    }

    /**
     * @param cost the cost to set
     */
    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    /**
     * @return the proWorkOrderDetailId
     */
    public ProWorkOrderDetail1 getProWorkOrderDetailId() {
        return proWorkOrderDetailId;
    }

    /**
     * @param proWorkOrderDetailId the proWorkOrderDetailId to set
     */
    public void setProWorkOrderDetailId(ProWorkOrderDetail1 proWorkOrderDetailId) {
        this.proWorkOrderDetailId = proWorkOrderDetailId;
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
     * @return the screwing
     */
    public BigDecimal getScrewing() {
        if (screwing == null) {
            screwing = BigDecimal.ONE;
        }
        return screwing;
    }

    /**
     * @param screwing the screwing to set
     */
    public void setScrewing(BigDecimal screwing) {
        this.screwing = screwing;
    }

    /**
     * @return the costAvarage
     */
    public BigDecimal getCostAvarage() {
        if(costAvarage == null){
            costAvarage = BigDecimal.ZERO;
        }
        return costAvarage;
    }

    /**
     * @param costAvarage the costAvarage to set
     */
    public void setCostAvarage(BigDecimal costAvarage) {
        this.costAvarage = costAvarage;
    }

}
