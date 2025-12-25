/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import java.util.Date;

/**
 *
 * @author Ahmed Shaaban
 */
public class ResItemGroupDTO extends BaseEntityDTO {

    private Integer serial;
    private String name;
    private ResItemGroupDTO parent;
    private Integer groupType;
    private Date fromOpen;
    private Date toOpen;
    private String image;
    private Integer deliveryTime;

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

    /**
     * @return the parent
     */
    public ResItemGroupDTO getParent() {
        return parent;
    }

    /**
     * @param parent the parent to set
     */
    public void setParent(ResItemGroupDTO parent) {
        this.parent = parent;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (getIndex() != null ? getIndex().hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ResItemGroupDTO)) {
            return false;
        }
        ResItemGroupDTO other = (ResItemGroupDTO) object;
        if ((this.getIndex() == null && other.getIndex() != null) || (this.getIndex() != null && !this.getIndex().equals(other.getIndex()))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return name + " " + serial;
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
