/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.api.dto;

import com.isag.dto.InvInventoryDTO;
import com.isag.dto.InvOrganizationSiteDTO;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 */
public class EntertainmentEventsDTOAPI extends BaseEntityDTOAPI {

    private InvOrganizationSiteDTO organizationSite;
    private List<EntertainmentEventsDTOAPI> entertainmentEventsDTOAPIs;
    private InvInventoryDTO invInventoryId;
    private Integer organizationId;
    private String organizationName;
    private String secondSideSegil;
    private String organizationMobile;
    private BigDecimal area;
    private Integer bothNum;
    private Date periodFrom;
    private Date periodTo;
    private Date date;
    private String cityName;
    private String countryName;
    private String hallName;
    private Integer period;
    private BigDecimal value;
    private String firstAccountNumber;
    private String ibnNumber;
    private String firstSide;
    private String secondSide;
    private String remarks;
    private BigDecimal payedValue;

    public EntertainmentEventsDTOAPI() {
    }

    public EntertainmentEventsDTOAPI(Integer id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof EntertainmentEventsDTOAPI)) {
            return false;
        }
        EntertainmentEventsDTOAPI other = (EntertainmentEventsDTOAPI) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.jcdsystems.mavenproject2.DeliveryInfo[ id=" + id + " ]";
    }

    /**
     * @return the area
     */
    public BigDecimal getArea() {
        return area;
    }

    /**
     * @param area the area to set
     */
    public void setArea(BigDecimal area) {
        this.area = area;
    }

    /**
     * @return the bothNum
     */
    public Integer getBothNum() {
        return bothNum;
    }

    /**
     * @param bothNum the bothNum to set
     */
    public void setBothNum(Integer bothNum) {
        this.bothNum = bothNum;
    }

    /**
     * @return the periodFrom
     */
    public Date getPeriodFrom() {
        return periodFrom;
    }

    /**
     * @param periodFrom the periodFrom to set
     */
    public void setPeriodFrom(Date periodFrom) {
        this.periodFrom = periodFrom;
    }

    /**
     * @return the periodTo
     */
    public Date getPeriodTo() {
        return periodTo;
    }

    /**
     * @param periodTo the periodTo to set
     */
    public void setPeriodTo(Date periodTo) {
        this.periodTo = periodTo;
    }

    /**
     * @return the cityName
     */
    public String getCityName() {
        return cityName;
    }

    /**
     * @param cityName the cityName to set
     */
    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    /**
     * @return the period
     */
    public Integer getPeriod() {
        return period;
    }

    /**
     * @param period the period to set
     */
    public void setPeriod(Integer period) {
        this.period = period;
    }

    /**
     * @return the value
     */
    public BigDecimal getValue() {
        if (value == null) {
            value = BigDecimal.ZERO;
        }
        return value;
    }

    /**
     * @param value the value to set
     */
    public void setValue(BigDecimal value) {
        this.value = value;
    }

    /**
     * @return the firstAccountNumber
     */
    public String getFirstAccountNumber() {
        return firstAccountNumber;
    }

    /**
     * @param firstAccountNumber the firstAccountNumber to set
     */
    public void setFirstAccountNumber(String firstAccountNumber) {
        this.firstAccountNumber = firstAccountNumber;
    }

    /**
     * @return the ibnNumber
     */
    public String getIbnNumber() {
        return ibnNumber;
    }

    /**
     * @param ibnNumber the ibnNumber to set
     */
    public void setIbnNumber(String ibnNumber) {
        this.ibnNumber = ibnNumber;
    }

    /**
     * @return the firstSide
     */
    public String getFirstSide() {
        return firstSide;
    }

    /**
     * @param firstSide the firstSide to set
     */
    public void setFirstSide(String firstSide) {
        this.firstSide = firstSide;
    }

    /**
     * @return the secondSide
     */
    public String getSecondSide() {
        return secondSide;
    }

    /**
     * @param secondSide the secondSide to set
     */
    public void setSecondSide(String secondSide) {
        this.secondSide = secondSide;
    }

    /**
     * @return the organizationId
     */
    public Integer getOrganizationId() {
        return organizationId;
    }

    /**
     * @param organizationId the organizationId to set
     */
    public void setOrganizationId(Integer organizationId) {
        this.organizationId = organizationId;
    }

    /**
     * @return the organizationName
     */
    public String getOrganizationName() {
        return organizationName;
    }

    /**
     * @param organizationName the organizationName to set
     */
    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    /**
     * @return the organizationMobile
     */
    public String getOrganizationMobile() {
        return organizationMobile;
    }

    /**
     * @param organizationMobile the organizationMobile to set
     */
    public void setOrganizationMobile(String organizationMobile) {
        this.organizationMobile = organizationMobile;
    }

    /**
     * @return the date
     */
    public Date getDate() {
        return date;
    }

    /**
     * @param date the date to set
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * @return the secondSideSegil
     */
    public String getSecondSideSegil() {
        return secondSideSegil;
    }

    /**
     * @param secondSideSegil the secondSideSegil to set
     */
    public void setSecondSideSegil(String secondSideSegil) {
        this.secondSideSegil = secondSideSegil;
    }

    /**
     * @return the organizationSite
     */
    public InvOrganizationSiteDTO getOrganizationSite() {
        return organizationSite;
    }

    /**
     * @param organizationSite the organizationSite to set
     */
    public void setOrganizationSite(InvOrganizationSiteDTO organizationSite) {
        this.organizationSite = organizationSite;
    }

    /**
     * @return the remarks
     */
    public String getRemarks() {
        return remarks;
    }

    /**
     * @param remarks the remarks to set
     */
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    /**
     * @return the invInventoryId
     */
    public InvInventoryDTO getInvInventoryId() {
        return invInventoryId;
    }

    /**
     * @param invInventoryId the invInventoryId to set
     */
    public void setInvInventoryId(InvInventoryDTO invInventoryId) {
        this.invInventoryId = invInventoryId;
    }

    /**
     * @return the entertainmentEventsDTOAPIs
     */
    public List<EntertainmentEventsDTOAPI> getEntertainmentEventsDTOAPIs() {
        if (entertainmentEventsDTOAPIs == null) {
            entertainmentEventsDTOAPIs = new ArrayList<>();
        }
        return entertainmentEventsDTOAPIs;
    }

    /**
     * @param entertainmentEventsDTOAPIs the entertainmentEventsDTOAPIs to set
     */
    public void setEntertainmentEventsDTOAPIs(List<EntertainmentEventsDTOAPI> entertainmentEventsDTOAPIs) {
        this.entertainmentEventsDTOAPIs = entertainmentEventsDTOAPIs;
    }

    /**
     * @return the countryName
     */
    public String getCountryName() {
        return countryName;
    }

    /**
     * @param countryName the countryName to set
     */
    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    /**
     * @return the hallName
     */
    public String getHallName() {
        return hallName;
    }

    /**
     * @param hallName the hallName to set
     */
    public void setHallName(String hallName) {
        this.hallName = hallName;
    }

    /**
     * @return the payedValue
     */
    public BigDecimal getPayedValue() {
        if (payedValue == null) {
            payedValue = BigDecimal.ZERO;
        }
        return payedValue;
    }

    /**
     * @param payedValue the payedValue to set
     */
    public void setPayedValue(BigDecimal payedValue) {
        this.payedValue = payedValue;
    }

}
