/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author ahmed
 */
@Entity
@Table(name = "inst_purchase_invoice_detail")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "InstPurchaseInvoiceDetail.findAll", query = "SELECT i FROM InstPurchaseInvoiceDetail i")
    , @NamedQuery(name = "InstPurchaseInvoiceDetail.findById", query = "SELECT i FROM InstPurchaseInvoiceDetail i WHERE i.id = :id")
    , @NamedQuery(name = "InstPurchaseInvoiceDetail.findByCreationDate", query = "SELECT i FROM InstPurchaseInvoiceDetail i WHERE i.creationDate = :creationDate")
    , @NamedQuery(name = "InstPurchaseInvoiceDetail.findByModificationDate", query = "SELECT i FROM InstPurchaseInvoiceDetail i WHERE i.modificationDate = :modificationDate")
    , @NamedQuery(name = "InstPurchaseInvoiceDetail.findByUnitPrice", query = "SELECT i FROM InstPurchaseInvoiceDetail i WHERE i.unitPrice = :unitPrice")
    , @NamedQuery(name = "InstPurchaseInvoiceDetail.findByQuantity", query = "SELECT i FROM InstPurchaseInvoiceDetail i WHERE i.quantity = :quantity")
    , @NamedQuery(name = "InstPurchaseInvoiceDetail.findByItemId", query = "SELECT i FROM InstPurchaseInvoiceDetail i WHERE i.itemId = :itemId")})
public class InstPurchaseInvoiceDetail extends BaseEntity {

    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "unit_price")
    private BigDecimal unitPrice;
    @Column(name = "quantity")
    private BigDecimal quantity;
    @Column(name = "item_id")
    private Integer itemId;
    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;
    @JoinColumn(name = "inst_purchase_invoice_id", referencedColumnName = "id")
    @ManyToOne
    private InstPurchaseInvoice instPurchaseInvoiceId;
     @Column(name = "table_type")
    private Integer tableType;

    public InstPurchaseInvoiceDetail() {
    }

    public InstPurchaseInvoiceDetail(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public Branch getBranchId() {
        return branchId;
    }

    public void setBranchId(Branch branchId) {
        this.branchId = branchId;
    }

    public InstPurchaseInvoice getInstPurchaseInvoiceId() {
        return instPurchaseInvoiceId;
    }

    public void setInstPurchaseInvoiceId(InstPurchaseInvoice instPurchaseInvoiceId) {
        this.instPurchaseInvoiceId = instPurchaseInvoiceId;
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
        if (!(object instanceof InstPurchaseInvoiceDetail)) {
            return false;
        }
        InstPurchaseInvoiceDetail other = (InstPurchaseInvoiceDetail) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.entity.InstPurchaseInvoiceDetail[ id=" + id + " ]";
    }

    /**
     * @return the tableType
     */
    public Integer getTableType() {
        return tableType;
    }

    /**
     * @param tableType the tableType to set
     */
    public void setTableType(Integer tableType) {
        this.tableType = tableType;
    }
    
}
