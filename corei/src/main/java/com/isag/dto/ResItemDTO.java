/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ResItemDTO extends BaseEntityDTO {

    private Integer serial;
    private String name;
    private Integer groupId;
    private BigDecimal price;
    private Integer time;
    private String discribtion;
    private Integer unitId;
    private String remark;
    private String image;
    private String GroupName;
    private String unitName;
    private boolean saleItem;
    private BigDecimal salePrice;
    private String imgUrl;
    private List<AttributeDTO> attributeList;
    private List<VariationDTO> variationsList;
    private List<AddtionsDTO> addtionsDTOList;
    private List<ResItemImageDTO> itemImages;
    private List<OffersDTO> itemOffers;
    private Integer currencySerial;
    private BigDecimal requiredTime;
    private Integer capacity;
    private List<ReviewDTO> reviewsList;
    private BigDecimal reviewsStars;
    private String code;


    private Integer offerId;
    private BigDecimal discountType;
    private BigDecimal discountValue;
    private BigDecimal discountRate;

    public Integer getSerial() {
        return serial;
    }

    public void setSerial(Integer serial) {
        this.serial = serial;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getGroupId() {
        return groupId;
    }

    public void setGroupId(Integer groupId) {
        this.groupId = groupId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getTime() {
        return time;
    }

    public void setTime(Integer time) {
        this.time = time;
    }

    public String getDiscribtion() {
        return discribtion;
    }

    public void setDiscribtion(String discribtion) {
        this.discribtion = discribtion;
    }

    public Integer getUnitId() {
        return unitId;
    }

    public void setUnitId(Integer unitId) {
        this.unitId = unitId;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    /**
     * @return the saleItem
     */
    public boolean isSaleItem() {

        return saleItem;
    }

    /**
     * @param saleItem the saleItem to set
     */
    public void setSaleItem(boolean saleItem) {
        this.saleItem = saleItem;
    }

    /**
     * @return the salePrice
     */
    public BigDecimal getSalePrice() {
        return salePrice;
    }

    /**
     * @param salePrice the salePrice to set
     */
    public void setSalePrice(BigDecimal salePrice) {
        this.salePrice = salePrice;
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
     * @return the attributeList
     */
    public List<AttributeDTO> getAttributeList() {
        return attributeList;
    }

    /**
     * @param attributeList the attributeList to set
     */
    public void setAttributeList(List<AttributeDTO> attributeList) {
        this.attributeList = attributeList;
    }

    /**
     * @return the variationsList
     */
    public List<VariationDTO> getVariationsList() {
        return variationsList;
    }

    /**
     * @param variationsList the variationsList to set
     */
    public void setVariationsList(List<VariationDTO> variationsList) {
        this.variationsList = variationsList;
    }

    /**
     * @return the addtionsDTOList
     */
    public List<AddtionsDTO> getAddtionsDTOList() {
        return addtionsDTOList;
    }

    /**
     * @param addtionsDTOList the addtionsDTOList to set
     */
    public void setAddtionsDTOList(List<AddtionsDTO> addtionsDTOList) {
        this.addtionsDTOList = addtionsDTOList;
    }

    /**
     * @return the itemImages
     */
    public List<ResItemImageDTO> getItemImages() {
        return itemImages;
    }

    /**
     * @param itemImages the itemImages to set
     */
    public void setItemImages(List<ResItemImageDTO> itemImages) {
        this.itemImages = itemImages;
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
     * @return the requiredTime
     */
    public BigDecimal getRequiredTime() {
        return requiredTime;
    }

    /**
     * @param requiredTime the requiredTime to set
     */
    public void setRequiredTime(BigDecimal requiredTime) {
        this.requiredTime = requiredTime;
    }

    /**
     * @return the capacity
     */
    public Integer getCapacity() {
        return capacity;
    }

    /**
     * @param capacity the capacity to set
     */
    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    /**
     * @return the itemOffers
     */
    public List<OffersDTO> getItemOffers() {
        return itemOffers;
    }

    /**
     * @param itemOffers the itemOffers to set
     */
    public void setItemOffers(List<OffersDTO> itemOffers) {
        this.itemOffers = itemOffers;
    }

    /**
     * @return the reviewsList
     */
    public List<ReviewDTO> getReviewsList() {
        if (reviewsList == null) {
            reviewsList = new ArrayList<>();
        }
        return reviewsList;
    }

    /**
     * @param reviewsList the reviewsList to set
     */
    public void setReviewsList(List<ReviewDTO> reviewsList) {
        this.reviewsList = reviewsList;
    }

    /**
     * @return the reviewsStars
     */
    public BigDecimal getReviewsStars() {
        return reviewsStars;
    }

    /**
     * @param reviewsStars the reviewsStars to set
     */
    public void setReviewsStars(BigDecimal reviewsStars) {
        this.reviewsStars = reviewsStars;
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
     * @return the offerId
     */
    public Integer getOfferId() {
        return offerId;
    }

    /**
     * @param offerId the offerId to set
     */
    public void setOfferId(Integer offerId) {
        this.offerId = offerId;
    }

    /**
     * @return the discountType
     */
    public BigDecimal getDiscountType() {
        return discountType;
    }

    /**
     * @param discountType the discountType to set
     */
    public void setDiscountType(BigDecimal discountType) {
        this.discountType = discountType;
    }

    /**
     * @return the discountRate
     */
    public BigDecimal getDiscountRate() {
        return discountRate;
    }

    /**
     * @param discountRate the discountRate to set
     */
    public void setDiscountRate(BigDecimal discountRate) {
        this.discountRate = discountRate;
    }

    /**
     * @return the GroupName
     */
    public String getGroupName() {
        return GroupName;
    }

    /**
     * @param GroupName the GroupName to set
     */
    public void setGroupName(String GroupName) {
        this.GroupName = GroupName;
    }

    /**
     * @return the unitName
     */
    public String getUnitName() {
        return unitName;
    }

    /**
     * @param unitName the unitName to set
     */
    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    /**
     * @return the discountValue
     */
    public BigDecimal getDiscountValue() {
        return discountValue;
    }

    /**
     * @param discountValue the discountValue to set
     */
    public void setDiscountValue(BigDecimal discountValue) {
        this.discountValue = discountValue;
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
     * @return the isSaleItem
     */
}
