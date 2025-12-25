/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import java.math.BigDecimal;

public class AddtionsDTO extends BaseEntityDTO {

    private String name;
    private BigDecimal price;
    private String appName;
    private Integer itemId;
    private Integer additionsGroupId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * @return the appName
     */
    public String getAppName() {
        return appName;
    }

    /**
     * @param appName the appName to set
     */
    public void setAppName(String appName) {
        this.appName = appName;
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
     * @return the additionsGroupId
     */
    public Integer getAdditionsGroupId() {
        return additionsGroupId;
    }

    /**
     * @param additionsGroupId the additionsGroupId to set
     */
    public void setAdditionsGroupId(Integer additionsGroupId) {
        this.additionsGroupId = additionsGroupId;
    }


}
