/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 *
 * @author WIN7
 */
@Entity
@Table(name = "addtions")
public class Addtions extends BaseEntity {

    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;

    @Column(name = "name")
    private String name;

    @Column(name = "price")
    private BigDecimal price;



    @JoinColumn(name = "item_id", referencedColumnName = "id")
    @ManyToOne
    private InvPurchaseInvoiceDetail itemId;

   
    
    @JoinColumn(name = "additions_group_id", referencedColumnName = "id")
    @ManyToOne
    private AdditionsGroup additionsGroupId;
    
    

    public Addtions() {
    }

    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Branch getBranchId() {
        return branchId;
    }

    public void setBranchId(Branch branchId) {
        this.branchId = branchId;
    }






 
    /**
     * @return the additionsGroupId
     */
    public AdditionsGroup getAdditionsGroupId() {
        return additionsGroupId;
    }

    /**
     * @param additionsGroupId the additionsGroupId to set
     */
    public void setAdditionsGroupId(AdditionsGroup additionsGroupId) {
        this.additionsGroupId = additionsGroupId;
    }

    /**
     * @return the itemId
     */
    public InvPurchaseInvoiceDetail getItemId() {
        return itemId;
    }

    /**
     * @param itemId the itemId to set
     */
    public void setItemId(InvPurchaseInvoiceDetail itemId) {
        this.itemId = itemId;
    }

}
