/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OffersDTO extends BaseEntityDTO {

    private String name;

    private List<OffersDetailsDTO> offersDetailsDTOList;

    private String describtion;

    private Date dateFrom;

    private Date dateTo;

    private Integer offerType;

    private String offerTypeName;

    private BigDecimal offerMin;

    private BigDecimal offerMax;

    private BigDecimal offerValue;

    private Integer offerLimit;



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
     * @return the describtion
     */
    public String getDescribtion() {
        return describtion;
    }

    /**
     * @param describtion the describtion to set
     */
    public void setDescribtion(String describtion) {
        this.describtion = describtion;
    }

    /**
     * @return the dateFrom
     */
    public Date getDateFrom() {
        return dateFrom;
    }

    /**
     * @param dateFrom the dateFrom to set
     */
    public void setDateFrom(Date dateFrom) {
        this.dateFrom = dateFrom;
    }

    /**
     * @return the dateTo
     */
    public Date getDateTo() {
        return dateTo;
    }

    /**
     * @param dateTo the dateTo to set
     */
    public void setDateTo(Date dateTo) {
        this.dateTo = dateTo;
    }

    /**
     * @return the offerMax
     */
    public BigDecimal getOfferMax() {
        return offerMax;
    }

    /**
     * @param offerMax the offerMax to set
     */
    public void setOfferMax(BigDecimal offerMax) {
        this.offerMax = offerMax;
    }

    /**
     * @return the offerLimit
     */
    public Integer getOfferLimit() {
        return offerLimit;
    }

    /**
     * @param offerLimit the offerLimit to set
     */
    public void setOfferLimit(Integer offerLimit) {
        this.offerLimit = offerLimit;
    }

    /**
     * @return the offerType
     */
    public Integer getOfferType() {
        return offerType;
    }

    /**
     * @param offerType the offerType to set
     */
    public void setOfferType(Integer offerType) {
        this.offerType = offerType;
    }

    /**
     * @return the offerMin
     */
    public BigDecimal getOfferMin() {
        return offerMin;
    }

    /**
     * @param offerMin the offerMin to set
     */
    public void setOfferMin(BigDecimal offerMin) {
        this.offerMin = offerMin;
    }

    /**
     * @return the offerValue
     */
    public BigDecimal getOfferValue() {
        return offerValue;
    }

    /**
     * @param offerValue the offerValue to set
     */
    public void setOfferValue(BigDecimal offerValue) {
        this.offerValue = offerValue;
    }

    /**
     * @return the offersDetailsDTOList
     */
    public List<OffersDetailsDTO> getOffersDetailsDTOList() {
        if (offersDetailsDTOList == null) {
           
            offersDetailsDTOList = new ArrayList<>();
        }
        return offersDetailsDTOList;
    }

    /**
     * @param offersDetailsDTOList the offersDetailsDTOList to set
     */
    public void setOffersDetailsDTOList(List<OffersDetailsDTO> offersDetailsDTOList) {
        this.offersDetailsDTOList = offersDetailsDTOList;
    }  
    /**
     * @return the offerTypeName
     */
    public String getOfferTypeName() {
        return offerTypeName;
    }

    /**
     * @param offerTypeName the offerTypeName to set
     */
    public void setOfferTypeName(String offerTypeName) {
        this.offerTypeName = offerTypeName;
    }

}
