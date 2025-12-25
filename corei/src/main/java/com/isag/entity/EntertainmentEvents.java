/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 */
@Entity
@Table(name = "entertainment_events")
public class EntertainmentEvents extends BaseEntity {

    @Column(name = "serial")
    private Integer serial;
    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;
    @JoinColumn(name = "organization_id", referencedColumnName = "id")
    @ManyToOne
    private InvOrganizationSite organizationId;
    @Column(name = "area")
    private BigDecimal area;
    @Column(name = "both_num")
    private Integer bothNum;
    @Column(name = "date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date date;
    @Column(name = "period_from")
    @Temporal(TemporalType.TIMESTAMP)
    private Date periodFrom;
    @Column(name = "period_to")
    @Temporal(TemporalType.TIMESTAMP)
    private Date periodTo;
    @Column(name = "city_name")
    private String cityName;
    @Column(name = "period")
    private Integer period;
    @Column(name = "value")
    private BigDecimal value;
    @Column(name = "payedValue")
    private BigDecimal payedValue;
    @Column(name = "first_account_number")
    private String firstAccountNumber;
    @Column(name = "ibn_number")
    private String ibnNumber;
    @Column(name = "first_side")
    private String firstSide;
    @Column(name = "second_side")
    private String secondSide;
    @Column(name = "remarks")
    private String remarks;
    @Column(name = "country_name")
    private String countryName;
    @Column(name = "hall_name")
    private String hallName;

    public EntertainmentEvents() {
    }

    public EntertainmentEvents(Integer id) {
        this.id = id;
    }

 

    public Branch getBranchId() {
        return branchId;
    }

    public void setBranchId(Branch branchId) {
        this.branchId = branchId;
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
        if (!(object instanceof EntertainmentEvents)) {
            return false;
        }
        EntertainmentEvents other = (EntertainmentEvents) object;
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
     * @return the organizationId
     */
    public InvOrganizationSite getOrganizationId() {
        return organizationId;
    }

    /**
     * @param organizationId the organizationId to set
     */
    public void setOrganizationId(InvOrganizationSite organizationId) {
        this.organizationId = organizationId;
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
     * @return the serial
     */
    public Integer getSerial() {
        return serial;
    }

    /**
     * @param serial the serial to set
     */
    public void setSerial(Integer serial) {
        this.serial = serial;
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
        return payedValue;
    }

    /**
     * @param payedValue the payedValue to set
     */
    public void setPayedValue(BigDecimal payedValue) {
        this.payedValue = payedValue;
    }

}
