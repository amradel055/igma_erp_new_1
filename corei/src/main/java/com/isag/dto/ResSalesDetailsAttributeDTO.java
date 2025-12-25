/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

public class ResSalesDetailsAttributeDTO extends BaseEntityDTO {

	private Integer attributeHeadId;
	private Integer attributeDetailsId;
	private Integer resSalesDetailsId;
	private String attributeDetailsName;
	private Integer isCloud;
	private Integer headPackUpId;

	@Override
	public boolean equals(Object object) {
		// TODO: Warning - this method won't work in the case the id fields are not set
		if (!(object instanceof ResSalesDetailsAttributeDTO)) {
			return false;
		}
		ResSalesDetailsAttributeDTO other = (ResSalesDetailsAttributeDTO) object;
		if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
			return false;
		}
		return true;
	}

	@Override
	public String toString() {
		return "com.entity.ResSalesDetailsAttributeDTO[ id=" + id + " ]";
	}

	public Integer getAttributeHeadId() {
		return attributeHeadId;
	}

	public void setAttributeHeadId(Integer attributeHeadId) {
		this.attributeHeadId = attributeHeadId;
	}

	public Integer getAttributeDetailsId() {
		return attributeDetailsId;
	}

	public void setAttributeDetailsId(Integer attributeDetailsId) {
		this.attributeDetailsId = attributeDetailsId;
	}

	public Integer getResSalesDetailsId() {
		return resSalesDetailsId;
	}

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

	public String getAttributeDetailsName() {
		return attributeDetailsName;
	}

	public void setAttributeDetailsName(String attributeDetailsName) {
		this.attributeDetailsName = attributeDetailsName;
	}

}
