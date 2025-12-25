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

@Entity
@Table(name = "review")
public class Review extends BaseEntity {

    @Column(name = "review_text")
    private String reviewText;
    @Column(name = "item_id")
    private Integer itemId;
    @JoinColumn(name = "inv_organization_id", referencedColumnName = "id")
    @ManyToOne()
    private InvOrganizationSite invOrganizationId;
    @Column(name = "review_stars")
    private Integer reviewStars;
    @Column(name = "review_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date reviewDate;
    @Column(name = "branch_id")
    private Integer branchId;

    @JoinColumn(name = "detail_id", referencedColumnName = "id")
    @ManyToOne()
    private InvPurchaseInvoiceDetail detailId;

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Review)) {
            return false;
        }
        Review other = (Review) object;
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
     * @return the reviewText
     */
    public String getReviewText() {
        return reviewText;
    }

    /**
     * @param reviewText the reviewText to set
     */
    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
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
     * @return the invOrganizationId
     */
    public InvOrganizationSite getInvOrganizationId() {
        return invOrganizationId;
    }

    /**
     * @param invOrganizationId the invOrganizationId to set
     */
    public void setInvOrganizationId(InvOrganizationSite invOrganizationId) {
        this.invOrganizationId = invOrganizationId;
    }

    /**
     * @return the reviewStars
     */
    public Integer getReviewStars() {
        return reviewStars;
    }

    /**
     * @param reviewStars the reviewStars to set
     */
    public void setReviewStars(Integer reviewStars) {
        this.reviewStars = reviewStars;
    }

    /**
     * @return the reviewDate
     */
    public Date getReviewDate() {
        return reviewDate;
    }

    /**
     * @param reviewDate the reviewDate to set
     */
    public void setReviewDate(Date reviewDate) {
        this.reviewDate = reviewDate;
    }

    /**
     * @return the branchId
     */
    public Integer getBranchId() {
        return branchId;
    }

    /**
     * @param branchId the branchId to set
     */
    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
    }

    /**
     * @return the detailId
     */
    public InvPurchaseInvoiceDetail getDetailId() {
        return detailId;
    }

    /**
     * @param detailId the detailId to set
     */
    public void setDetailId(InvPurchaseInvoiceDetail detailId) {
        this.detailId = detailId;
    }

}
