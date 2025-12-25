/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.api.dto;

import com.isag.dto.ResSalesDetailsAdditionsDTO;
import com.isag.dto.ResSalesDetailsAttributeDTO;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author ahmed
 */
public class SalesDetailDataAPiDTO implements Serializable {

    private String ItemName;
    private BigDecimal quantity;
    private List<ResSalesDetailsAdditionsDTO> resSalesDetailsAdditionsDTOList;
    private List<ResSalesDetailsAttributeDTO> resSalesDetailsAttributeDTOList;
//    private List<AddtionsDTO> addtionsDTOList;

    /**
     * @return the ItemName
     */
    public String getItemName() {
        return ItemName;
    }

    /**
     * @param ItemName the ItemName to set
     */
    public void setItemName(String ItemName) {
        this.ItemName = ItemName;
    }

    /**
     * @return the quantity
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    /**
     * @param quantity the quantity to set
     */
    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

	public List<ResSalesDetailsAdditionsDTO> getResSalesDetailsAdditionsDTOList() {
		return resSalesDetailsAdditionsDTOList;
	}

	public void setResSalesDetailsAdditionsDTOList(List<ResSalesDetailsAdditionsDTO> resSalesDetailsAdditionsDTOList) {
		this.resSalesDetailsAdditionsDTOList = resSalesDetailsAdditionsDTOList;
	}

	public List<ResSalesDetailsAttributeDTO> getResSalesDetailsAttributeDTOList() {
		return resSalesDetailsAttributeDTOList;
	}

	public void setResSalesDetailsAttributeDTOList(List<ResSalesDetailsAttributeDTO> resSalesDetailsAttributeDTOList) {
		this.resSalesDetailsAttributeDTOList = resSalesDetailsAttributeDTOList;
	}

//    /**
//     * @return the addtionsDTOList
//     */
//    public List<AddtionsDTO> getAddtionsDTOList() {
//        return addtionsDTOList;
//    }
//
//    /**
//     * @param addtionsDTOList the addtionsDTOList to set
//     */
//    public void setAddtionsDTOList(List<AddtionsDTO> addtionsDTOList) {
//        this.addtionsDTOList = addtionsDTOList;
//    }

}
