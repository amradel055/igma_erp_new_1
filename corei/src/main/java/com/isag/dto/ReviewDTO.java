/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;


import java.util.Date;

public class ReviewDTO extends BaseEntityDTO {

    private Integer itemId;
    private Integer invOrganizationId;
    private String customerName ;
    private Integer reviewStars;
    private Date reviewDate;
    private String reviewText;
    private Integer detailId;


    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ReviewDTO)) {
            return false;
        }
        ReviewDTO other = (ReviewDTO) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return reviewText + " " + reviewText;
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
    public Integer getInvOrganizationId() {
        return invOrganizationId;
    }

    /**
     * @param invOrganizationId the invOrganizationId to set
     */
    public void setInvOrganizationId(Integer invOrganizationId) {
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
     * @return the customerName
     */
    public String getCustomerName() {
        return customerName;
    }

    /**
     * @param customerName the customerName to set
     */
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    /**
     * @return the detailId
     */
    public Integer getDetailId() {
        return detailId;
    }

    /**
     * @param detailId the detailId to set
     */
    public void setDetailId(Integer detailId) {
        this.detailId = detailId;
    }

}
