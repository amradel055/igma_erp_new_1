/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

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
 * @author AhmedEssam <ahmedEssam.com>
 */
@Entity
@Table(name = "res_item_group")
public class ResItemGroup extends BaseEntity {

    @Column(name = "serial")
    private Integer serial;
    @Column(name = "name")
    private String name;
    @Column(name = "parent")
    private Integer parent;
    @Column(name = "group_type")
    private Integer groupType;

    @Column(name = "image")
    private String image;
    
    @Column(name = "deliveryTime")
    private Integer deliveryTime;

    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;

    @Column(name = "from_open")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fromOpen;
    @Column(name = "to_open")
    @Temporal(TemporalType.TIMESTAMP)
    private Date toOpen;

    public ResItemGroup() {
    }

    public ResItemGroup(Integer id) {
        this.id = id;
    }

    public Integer getSerial() {
        return serial;
    }

    public void setSerial(Integer serial) {
        this.serial = serial;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getParent() {
        return parent;
    }

    public void setParent(Integer parent) {
        this.parent = parent;
    }

    public Branch getBranchId() {
        return branchId;
    }

    public void setBranchId(Branch branchId) {
        this.branchId = branchId;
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
        if (!(object instanceof ResItemGroup)) {
            return false;
        }
        ResItemGroup other = (ResItemGroup) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.jcdsystems.mavenproject2.ResItemGroup[ id=" + id + " ]";
    }

    /**
     * @return the groupType
     */
    public Integer getGroupType() {
        return groupType;
    }

    /**
     * @param groupType the groupType to set
     */
    public void setGroupType(Integer groupType) {
        this.groupType = groupType;
    }

    /**
     * @return the fromOpen
     */
    public Date getFromOpen() {
        return fromOpen;
    }

    /**
     * @param fromOpen the fromOpen to set
     */
    public void setFromOpen(Date fromOpen) {
        this.fromOpen = fromOpen;
    }

    /**
     * @return the toOpen
     */
    public Date getToOpen() {
        return toOpen;
    }

    /**
     * @param toOpen the toOpen to set
     */
    public void setToOpen(Date toOpen) {
        this.toOpen = toOpen;
    }

    /**
     * @return the image
     */
    public String getImage() {
        return image;
    }

    /**
     * @param image the image to set
     */
    public void setImage(String image) {
        this.image = image;
    }

    /**
     * @return the deliveryTime
     */
    public Integer getDeliveryTime() {
        return deliveryTime;
    }

    /**
     * @param deliveryTime the deliveryTime to set
     */
    public void setDeliveryTime(Integer deliveryTime) {
        this.deliveryTime = deliveryTime;
    }

}
