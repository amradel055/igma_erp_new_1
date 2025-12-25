/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.api.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ahmedEssam
 */
public class ProWorkOrderDetailAPI extends BaseEntityDTOAPI  {

//    private Integer id;
    private Integer itemId;
    private String itemName;
    private String code;
    private Integer unitId;
    private BigDecimal screwing;
    private BigDecimal qyantity;
    private BigDecimal cost;
    private BigDecimal costAvarage;
    private Integer proWorkHead;
    private List<ProWorkOrderDetailRecipeAPI>proWorkOrderDetailRecipeAPIList ; 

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
     * @return the itemName
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * @param itemName the itemName to set
     */
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    /**
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * @param code the code to set
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * @return the unitId
     */
    public Integer getUnitId() {
        return unitId;
    }

    /**
     * @param unitId the unitId to set
     */
    public void setUnitId(Integer unitId) {
        this.unitId = unitId;
    }

    /**
     * @return the screwing
     */
    public BigDecimal getScrewing() {
        return screwing;
    }

    /**
     * @param screwing the screwing to set
     */
    public void setScrewing(BigDecimal screwing) {
        this.screwing = screwing;
    }

    /**
     * @return the qyantity
     */
    public BigDecimal getQyantity() {
        return qyantity;
    }

    /**
     * @param qyantity the qyantity to set
     */
    public void setQyantity(BigDecimal qyantity) {
        this.qyantity = qyantity;
    }

    /**
     * @return the cost
     */
    public BigDecimal getCost() {
        return cost;
    }

    /**
     * @param cost the cost to set
     */
    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    /**
     * @return the costAvarage
     */
    public BigDecimal getCostAvarage() {
        return costAvarage;
    }

    /**
     * @param costAvarage the costAvarage to set
     */
    public void setCostAvarage(BigDecimal costAvarage) {
        this.costAvarage = costAvarage;
    }

//    /**
//     * @return the id
//     */
//    public Integer getId() {
//        return id;
//    }
//
//    /**
//     * @param id the id to set
//     */
//    public void setId(Integer id) {
//        this.id = id;
//    }

    /**
     * @return the proWorkHead
     */
    public Integer getProWorkHead() {
        return proWorkHead;
    }

    /**
     * @param proWorkHead the proWorkHead to set
     */
    public void setProWorkHead(Integer proWorkHead) {
        this.proWorkHead = proWorkHead;
    }

    /**
     * @return the proWorkOrderDetailRecipeAPIList
     */
    public List<ProWorkOrderDetailRecipeAPI> getProWorkOrderDetailRecipeAPIList() {
        if(proWorkOrderDetailRecipeAPIList == null){
            proWorkOrderDetailRecipeAPIList = new ArrayList<>() ;
        }
        return proWorkOrderDetailRecipeAPIList;
    }

    /**
     * @param proWorkOrderDetailRecipeAPIList the proWorkOrderDetailRecipeAPIList to set
     */
    public void setProWorkOrderDetailRecipeAPIList(List<ProWorkOrderDetailRecipeAPI> proWorkOrderDetailRecipeAPIList) {
        this.proWorkOrderDetailRecipeAPIList = proWorkOrderDetailRecipeAPIList;
    }

}
