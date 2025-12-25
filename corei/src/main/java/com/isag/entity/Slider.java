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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;


@Entity
@Table(name = "slider")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Slider.findAll", query = "SELECT r FROM Slider r")
    , @NamedQuery(name = "Slider.findById", query = "SELECT r FROM Slider r WHERE r.id = :id")
    , @NamedQuery(name = "Slider.findByName", query = "SELECT r FROM Slider r WHERE r.name = :name")
    , @NamedQuery(name = "Slider.findByModificationDate", query = "SELECT r FROM Slider r WHERE r.modificationDate = :modificationDate")
    , @NamedQuery(name = "Slider.findByCreationDate", query = "SELECT r FROM Slider r WHERE r.creationDate = :creationDate")})
public class Slider extends BaseEntity {

    @Column(name = "date_from")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateFrom;

    @Column(name = "date_to")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateTo;

    @Column(name = "name")
    private String name;
    @Column(name = "img_url")
    private String imgUrl;
    @ManyToOne
    private IsagScreen pageNumber;
    @Column(name = "position_number")
    private Integer positionNumber;
    @Column(name = "title")
    private String title;
    @Column(name = "item_type")
    private Integer itemType;
    @Column(name = "item_id")
    private Integer itemId;

    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;

    public Slider() {
    }

    public Slider(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
        if (!(object instanceof Slider)) {
            return false;
        }
        Slider other = (Slider) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.jcdsystems.mavenproject2.Slider[ id=" + id + " ]";
    }

    /**
     * @return the imgUrl
     */
    public String getImgUrl() {
        return imgUrl;
    }

    /**
     * @param imgUrl the imgUrl to set
     */
    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    

    /**
     * @return the pageNumber
     */
    public IsagScreen getPageNumber() {
        return pageNumber;
    }

    /**
     * @param pageNumber the pageNumber to set
     */
    public void setPageNumber(IsagScreen pageNumber) {
        this.pageNumber = pageNumber;
    }

    /**
     * @return the positionNumber
     */
    public Integer getPositionNumber() {
        return positionNumber;
    }

    /**
     * @param positionNumber the positionNumber to set
     */
    public void setPositionNumber(Integer positionNumber) {
        this.positionNumber = positionNumber;
    }

    /**
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * @param title the title to set
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * @return the itemType
     */
    public Integer getItemType() {
        return itemType;
    }

    /**
     * @param itemType the itemType to set
     */
    public void setItemType(Integer itemType) {
        this.itemType = itemType;
    }

    /**
     * @return the itemId
     */
    public Integer getItemId() {
        return itemId;
    }

    /**
     * @param itemId the itemId to set
     */
    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    /**
     * @return the dateFrom
     */
    public Date getDateFrom() {
        return dateFrom;
    }

    /**
     * @param dateFrom the dateFrom to set
     */
    public void setDateFrom(Date dateFrom) {
        this.dateFrom = dateFrom;
    }

    /**
     * @return the dateTo
     */
    public Date getDateTo() {
        return dateTo;
    }

    /**
     * @param dateTo the dateTo to set
     */
    public void setDateTo(Date dateTo) {
        this.dateTo = dateTo;
    }

}
