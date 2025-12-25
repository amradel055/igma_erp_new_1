/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.api.dto;

import java.math.BigDecimal;

/**
 *
 * @author ahmedEssam
 */
public class ProWorkOrderDetailRecipeAPI extends BaseEntityDTOAPI {

    private Integer itemIdRecipe;
    private String itemNameRecipe;
    private String code;
    private Integer unitId;
    private BigDecimal screwing;
    private BigDecimal qyantity;
    private Integer detailId;
//    private Integer id;
    private BigDecimal cost;
    private BigDecimal costAvarage;

    /**
     * @return the itemIdRecipe
     */
    public Integer getItemIdRecipe() {
        return itemIdRecipe;
    }

    /**
     * @param itemIdRecipe the itemIdRecipe to set
     */
    public void setItemIdRecipe(Integer itemIdRecipe) {
        this.itemIdRecipe = itemIdRecipe;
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
     * @return the itemNameRecipe
     */
    public String getItemNameRecipe() {
        return itemNameRecipe;
    }

    /**
     * @param itemNameRecipe the itemNameRecipe to set
     */
    public void setItemNameRecipe(String itemNameRecipe) {
        this.itemNameRecipe = itemNameRecipe;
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

}
