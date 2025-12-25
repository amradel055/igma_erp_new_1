/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "offers_details")
public class OffersDetails extends BaseEntity {

    @JoinColumn(name = "offer_id", referencedColumnName = "id")
    @ManyToOne()
    private Offers offerId;

    @JoinColumn(name = "item_id", referencedColumnName = "id")
    @ManyToOne()
    private ResItem itemId;



    @JoinColumn(name = "group_id", referencedColumnName = "id")
    @ManyToOne()
    private ResItemGroup groupId;

    @Column(name = "status")
    private Integer status;

    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne()
    private Branch branchId;

 

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof OffersDetails)) {
            return false;
        }
        OffersDetails other = (OffersDetails) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.entity.GeneralJornal[ id=" + id + " ]";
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
     * @return the itemId
     */
    public ResItem getItemId() {
        return itemId;
    }

    /**
     * @param itemId the itemId to set
     */
    public void setItemId(ResItem itemId) {
        this.itemId = itemId;
    }

    /**
     * @return the status
     */
    public Integer getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(Integer status) {
        this.status = status;
    }

    /**
     * @return the offerId
     */
    public Offers getOfferId() {
        return offerId;
    }

    /**
     * @param offerId the offerId to set
     */
    public void setOfferId(Offers offerId) {
        this.offerId = offerId;
    }

    /**
     * @return the groupId
     */
    public ResItemGroup getGroupId() {
        return groupId;
    }

    /**
     * @param groupId the groupId to set
     */
    public void setGroupId(ResItemGroup groupId) {
        this.groupId = groupId;
    }



}
