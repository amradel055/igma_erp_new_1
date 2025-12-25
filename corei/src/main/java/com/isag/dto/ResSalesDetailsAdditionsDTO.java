/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import java.math.BigDecimal;

public class ResSalesDetailsAdditionsDTO extends BaseEntityDTO {

    private Integer resSalesDetailsId;
    private Integer additionId;
    private String additionName;
    private Integer isCloud;
    private Integer headPackUpId;
    private BigDecimal price;
    private BigDecimal discount;
    private Integer discountType;
    private BigDecimal salePrice;



    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ResSalesDetailsAdditionsDTO)) {
            return false;
        }
        ResSalesDetailsAdditionsDTO other = (ResSalesDetailsAdditionsDTO) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return additionName + " ";
    }

    /**
     * @return the additionId
     */
    public Integer getAdditionId() {
        return additionId;
    }

    /**
     * @param additionId the additionId to set
     */
    public void setAdditionId(Integer additionId) {
        this.additionId = additionId;
    }

    /**
     * @return the additionName
     */
    public String getAdditionName() {
        return additionName;
    }

    /**
     * @param additionName the additionName to set
     */
    public void setAdditionName(String additionName) {
        this.additionName = additionName;
    }

    /**
     * @return the resSalesDetailsId
     */
    public Integer getResSalesDetailsId() {
        return resSalesDetailsId;
    }

    /**
     * @param resSalesDetailsId the resSalesDetailsId to set
     */
    public void setResSalesDetailsId(Integer resSalesDetailsId) {
        this.resSalesDetailsId = resSalesDetailsId;
    }

    /**
     * @return the isCloud
     */
    public Integer getIsCloud() {
        return isCloud;
    }

    /**
     * @param isCloud the isCloud to set
     */
    public void setIsCloud(Integer isCloud) {
        this.isCloud = isCloud;
    }

    /**
     * @return the headPackUpId
     */
    public Integer getHeadPackUpId() {
        return headPackUpId;
    }

    /**
     * @param headPackUpId the headPackUpId to set
     */
    public void setHeadPackUpId(Integer headPackUpId) {
        this.headPackUpId = headPackUpId;
    }

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public BigDecimal getDiscount() {
		return discount;
	}

	public void setDiscount(BigDecimal discount) {
		this.discount = discount;
	}

	public Integer getDiscountType() {
		return discountType;
	}

	public void setDiscountType(Integer discountType) {
		this.discountType = discountType;
	}

	public BigDecimal getSalePrice() {
		return salePrice;
	}

	public void setSalePrice(BigDecimal salePrice) {
		this.salePrice = salePrice;
	}

}
