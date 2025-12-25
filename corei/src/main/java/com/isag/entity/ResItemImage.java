/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import javax.persistence.*;

/**
 *
 * @author WIN7
 */
@Entity
@Table(name = "res_item_image")
public class ResItemImage extends BaseEntity {

    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;

    @JoinColumn(name = "item_id", referencedColumnName = "id")
    @ManyToOne
    private ResItem itemId;
    @Column(name = "image")
    private String image;


    public ResItemImage() {
    }

    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    public ResItem getItemId() {
        return itemId;
    }

    public void setItemId(ResItem itemId) {
        this.itemId = itemId;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Branch getBranchId() {
        return branchId;
    }

    public void setBranchId(Branch branchId) {
        this.branchId = branchId;
    }


}
