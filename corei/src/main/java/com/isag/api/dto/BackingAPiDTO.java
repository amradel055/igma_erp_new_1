/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.api.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author ahmed
 */
public class BackingAPiDTO implements Serializable {

    private Integer id;
    private Integer serial;
    private Date date;
    private Integer waitingTimePacking;
    private Integer waitingTimeDelivery;

    private Date endDateDelivery;
    private Date endDatePacking;

    private Integer status;

    private List<SalesDetailDataAPiDTO> detailDataAPiDTOList;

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
     * @return the status
     */
    public Integer getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(Integer status) {
        this.status = status;
    }

  

    /**
     * @return the detailDataAPiDTOList
     */
    public List<SalesDetailDataAPiDTO> getDetailDataAPiDTOList() {
        if (detailDataAPiDTOList == null) {
            detailDataAPiDTOList = new ArrayList<>(); 
        }
        return detailDataAPiDTOList;
    }

    /**
     * @param detailDataAPiDTOList the detailDataAPiDTOList to set
     */
    public void setDetailDataAPiDTOList(List<SalesDetailDataAPiDTO> detailDataAPiDTOList) {
        this.detailDataAPiDTOList = detailDataAPiDTOList;
    }

    /**
     * @return the id
     */
    public Integer getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(Integer id) {
        this.id = id;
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
     * @return the endDatePacking
     */
    public Date getEndDatePacking() {
        return endDatePacking;
    }

    /**
     * @param endDatePacking the endDatePacking to set
     */
    public void setEndDatePacking(Date endDatePacking) {
        this.endDatePacking = endDatePacking;
    }

}
