/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class SalesDetail extends BaseEntityDTO {

    private String name;
    private String code;
    private BigDecimal price;
    private String image;
    private Integer groupId;
    private Integer itemId;
    private BigDecimal net;
    private BigDecimal quantity;
    private BigDecimal number;
    private BigDecimal tax;
    private Integer currencySerial;
    private BigDecimal rate;
    private String remark;
    private Integer appId;
    private Integer resOfferId;
    private Integer resItemVariation;
    private String salesCode;
    private List<AddtionsDTO> additionsList;
    private Integer time;
    private Integer resSalesId;
    private Integer inventoryId;
    private Integer isCloadFinish;
    private Integer headPackupId;
    private Date endDateDelivery ;
    
    private Date endDatePaking ;
    private Integer waitingTimePacking;
    private Integer waitingTimeDelivery;
    

    private List<ResSalesDetailsAttributeDTO> resSalesDetailsAttributeDTOList;
    private List<ResSalesDetailsAttributeDTO> deleteResSalesDetailsAttributeDTOList;
    private List<ResSalesDetailsAdditionsDTO> resSalesDetailsAdditionsDTOList;

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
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
     * @return the price
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * @param price the price to set
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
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
     * @return the groupId
     */
    public Integer getGroupId() {
        return groupId;
    }

    /**
     * @param groupId the groupId to set
     */
    public void setGroupId(Integer groupId) {
        this.groupId = groupId;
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
     * @return the net
     */
    public BigDecimal getNet() {
        return net;
    }

    /**
     * @param net the net to set
     */
    public void setNet(BigDecimal net) {
        this.net = net;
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

    /**
     * @return the number
     */
    public BigDecimal getNumber() {
        return number;
    }

    /**
     * @param number the number to set
     */
    public void setNumber(BigDecimal number) {
        this.number = number;
    }

    /**
     * @return the remark
     */
    public String getRemark() {
        return remark;
    }

    /**
     * @param remark the remark to set
     */
    public void setRemark(String remark) {
        this.remark = remark;
    }

    /**
     * @return the resItemVariation
     */
    public Integer getResItemVariation() {
        return resItemVariation;
    }

    /**
     * @param resItemVariation the resItemVariation to set
     */
    public void setResItemVariation(Integer resItemVariation) {
        this.resItemVariation = resItemVariation;
    }

    /**
     * @return the resOfferId
     */
    public Integer getResOfferId() {
        return resOfferId;
    }

    /**
     * @param resOfferId the resOfferId to set
     */
    public void setResOfferId(Integer resOfferId) {
        this.resOfferId = resOfferId;
    }

    /**
     * @return the appId
     */
    public Integer getAppId() {
        return appId;
    }

    /**
     * @param appId the appId to set
     */
    public void setAppId(Integer appId) {
        this.appId = appId;
    }

    /**
     * @return the tax
     */
    public BigDecimal getTax() {
        return tax;
    }

    /**
     * @param tax the tax to set
     */
    public void setTax(BigDecimal tax) {
        this.tax = tax;
    }

    /**
     * @return the currencySerial
     */
    public Integer getCurrencySerial() {
        return currencySerial;
    }

    /**
     * @param currencySerial the currencySerial to set
     */
    public void setCurrencySerial(Integer currencySerial) {
        this.currencySerial = currencySerial;
    }

    /**
     * @return the rate
     */
    public BigDecimal getRate() {
        return rate;
    }

    /**
     * @param rate the rate to set
     */
    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    /**
     * @return the salesCode
     */
    public String getSalesCode() {
        return salesCode;
    }

    /**
     * @param salesCode the salesCode to set
     */
    public void setSalesCode(String salesCode) {
        this.salesCode = salesCode;
    }

    /**
     * @return the additionsList
     */
    public List<AddtionsDTO> getAdditionsList() {
        return additionsList;
    }

    /**
     * @param additionsList the additionsList to set
     */
    public void setAdditionsList(List<AddtionsDTO> additionsList) {
        this.additionsList = additionsList;
    }

    /**
     * @return the time
     */
    public Integer getTime() {
        return time;
    }

    /**
     * @param time the time to set
     */
    public void setTime(Integer time) {
        this.time = time;
    }

    /**
     * @return the resSalesId
     */
    public Integer getResSalesId() {
        return resSalesId;
    }

    /**
     * @param resSalesId the resSalesId to set
     */
    public void setResSalesId(Integer resSalesId) {
        this.resSalesId = resSalesId;
    }

    /**
     * @return the inventoryId
     */
    public Integer getInventoryId() {
        return inventoryId;
    }

    /**
     * @param inventoryId the inventoryId to set
     */
    public void setInventoryId(Integer inventoryId) {
        this.inventoryId = inventoryId;
    }

    /**
     * @return the isCloadFinish
     */
    public Integer getIsCloadFinish() {
        return isCloadFinish;
    }

    /**
     * @param isCloadFinish the isCloadFinish to set
     */
    public void setIsCloadFinish(Integer isCloadFinish) {
        this.isCloadFinish = isCloadFinish;
    }

    /**
     * @return the headPackupId
     */
    public Integer getHeadPackupId() {
        return headPackupId;
    }

    /**
     * @param headPackupId the headPackupId to set
     */
    public void setHeadPackupId(Integer headPackupId) {
        this.headPackupId = headPackupId;
    }

    /**
     * @return the resSalesDetailsAttributeDTOList
     */
    public List<ResSalesDetailsAttributeDTO> getResSalesDetailsAttributeDTOList() {
        return resSalesDetailsAttributeDTOList;
    }

    /**
     * @param resSalesDetailsAttributeDTOList the resSalesDetailsAttributeDTOList to set
     */
    public void setResSalesDetailsAttributeDTOList(List<ResSalesDetailsAttributeDTO> resSalesDetailsAttributeDTOList) {
        this.resSalesDetailsAttributeDTOList = resSalesDetailsAttributeDTOList;
    }

    /**
     * @return the deleteResSalesDetailsAttributeDTOList
     */
    public List<ResSalesDetailsAttributeDTO> getDeleteResSalesDetailsAttributeDTOList() {
        return deleteResSalesDetailsAttributeDTOList;
    }

    /**
     * @param deleteResSalesDetailsAttributeDTOList the deleteResSalesDetailsAttributeDTOList to set
     */
    public void setDeleteResSalesDetailsAttributeDTOList(List<ResSalesDetailsAttributeDTO> deleteResSalesDetailsAttributeDTOList) {
        this.deleteResSalesDetailsAttributeDTOList = deleteResSalesDetailsAttributeDTOList;
    }

    /**
     * @return the resSalesDetailsAdditionsDTOList
     */
    public List<ResSalesDetailsAdditionsDTO> getResSalesDetailsAdditionsDTOList() {
        return resSalesDetailsAdditionsDTOList;
    }

    /**
     * @param resSalesDetailsAdditionsDTOList the resSalesDetailsAdditionsDTOList to set
     */
    public void setResSalesDetailsAdditionsDTOList(List<ResSalesDetailsAdditionsDTO> resSalesDetailsAdditionsDTOList) {
        this.resSalesDetailsAdditionsDTOList = resSalesDetailsAdditionsDTOList;
    }

    /**
     * @return the endDateDelivery
     */
    public Date getEndDateDelivery() {
        return endDateDelivery;
    }

    /**
     * @param endDateDelivery the endDateDelivery to set
     */
    public void setEndDateDelivery(Date endDateDelivery) {
        this.endDateDelivery = endDateDelivery;
    }

    /**
     * @return the endDatePaking
     */
    public Date getEndDatePaking() {
        return endDatePaking;
    }

    /**
     * @param endDatePaking the endDatePaking to set
     */
    public void setEndDatePaking(Date endDatePaking) {
        this.endDatePaking = endDatePaking;
    }

    /**
     * @return the waitingTimePacking
     */
    public Integer getWaitingTimePacking() {
        return waitingTimePacking;
    }

    /**
     * @param waitingTimePacking the waitingTimePacking to set
     */
    public void setWaitingTimePacking(Integer waitingTimePacking) {
        this.waitingTimePacking = waitingTimePacking;
    }

    /**
     * @return the waitingTimeDelivery
     */
    public Integer getWaitingTimeDelivery() {
        return waitingTimeDelivery;
    }

    /**
     * @param waitingTimeDelivery the waitingTimeDelivery to set
     */
    public void setWaitingTimeDelivery(Integer waitingTimeDelivery) {
        this.waitingTimeDelivery = waitingTimeDelivery;
    }

}
