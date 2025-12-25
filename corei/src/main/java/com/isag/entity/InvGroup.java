/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author hq003
 */
@Entity
@Table(name = "inv_group")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "InvGroup.findAll", query = "SELECT i FROM InvGroup i"),
    @NamedQuery(name = "InvGroup.findById", query = "SELECT i FROM InvGroup i WHERE i.id = :id"),
    @NamedQuery(name = "InvGroup.findByName", query = "SELECT i FROM InvGroup i WHERE i.name = :name"),
    @NamedQuery(name = "InvGroup.findByLevel", query = "SELECT i FROM InvGroup i WHERE i.level = :level"),
    @NamedQuery(name = "InvGroup.findByModificationDate", query = "SELECT i FROM InvGroup i WHERE i.modificationDate = :modificationDate"),
    @NamedQuery(name = "InvGroup.findByCreationDate", query = "SELECT i FROM InvGroup i WHERE i.creationDate = :creationDate")})
public class InvGroup extends BaseEntity {

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 45)
    @Column(name = "name")
    private String name;
    @Column(name = "level")
    private Integer level;
    @Column(name = "code")
    private Integer code;
    @Column(name = "show_app")
    private Integer showApp;
    @OneToMany(mappedBy = "groupId")
    private Collection<InvItem> invItemCollection;
    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;
    @OneToMany(mappedBy = "parent" , fetch = FetchType.EAGER)
    private Collection<InvGroup> invGroupCollection;
    @JoinColumn(name = "parent", referencedColumnName = "id")
    @ManyToOne
    private InvGroup parent;
    
    
    @Column(name = "group_type")
    private Integer groupType;

    @Column(name = "image")
    private String image;
    
    @Column(name = "deliveryTime")
    private Integer deliveryTime;

    @Column(name = "from_open")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fromOpen;
    @Column(name = "to_open")
    @Temporal(TemporalType.TIMESTAMP)
    private Date toOpen;

    
    
    
    
    
    
    
    
    
    

    public InvGroup() {
    }

    public InvGroup(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    @XmlTransient
    public Collection<InvItem> getInvItemCollection() {
        return invItemCollection;
    }

    public void setInvItemCollection(Collection<InvItem> invItemCollection) {
        this.invItemCollection = invItemCollection;
    }

    public Branch getBranchId() {
        return branchId;
    }

    public void setBranchId(Branch branchId) {
        this.branchId = branchId;
    }

    @XmlTransient
    public Collection<InvGroup> getInvGroupCollection() {
        return invGroupCollection;
    }

    public void setInvGroupCollection(Collection<InvGroup> invGroupCollection) {
        this.invGroupCollection = invGroupCollection;
    }

    public InvGroup getParent() {
        return parent;
    }

    public void setParent(InvGroup parent) {
        this.parent = parent;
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
        if (!(object instanceof InvGroup)) {
            return false;
        }
        InvGroup other = (InvGroup) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return name + " " + code;
    }

    /**
     * @return the code
     */
    public Integer getCode() {
        return code;
    }

    /**
     * @param code the code to set
     */
    public void setCode(Integer code) {
        this.code = code;
    }

    /**
     * @return the showApp
     */
    public Integer getShowApp() {
        return showApp;
    }

    /**
     * @param showApp the showApp to set
     */
    public void setShowApp(Integer showApp) {
        this.showApp = showApp;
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

}
