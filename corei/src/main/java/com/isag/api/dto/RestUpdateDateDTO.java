/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.api.dto;

import java.io.Serializable;
import java.util.Date;

public class RestUpdateDateDTO implements Serializable {

    private Integer id;

    private Integer headPackupId;

    private Date finishDate;

    private Date packingDate;

    private Integer packingBy;

    private Date deliveryDate;

    private Integer deliveryBy;

    private Date deliveryEnd;

    private Date close;

    public Integer getHeadPackupId() {
        return headPackupId;
    }

    public void setHeadPackupId(Integer headPackupId) {
        this.headPackupId = headPackupId;
    }

    public Date getFinishDate() {
        return finishDate;
    }

    public void setFinishDate(Date finishDate) {
        this.finishDate = finishDate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getPackingDate() {
        return packingDate;
    }

    public void setPackingDate(Date packingDate) {
        this.packingDate = packingDate;
    }

    public Integer getPackingBy() {
        return packingBy;
    }

    public void setPackingBy(Integer packingBy) {
        this.packingBy = packingBy;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public Integer getDeliveryBy() {
        return deliveryBy;
    }

    public void setDeliveryBy(Integer deliveryBy) {
        this.deliveryBy = deliveryBy;
    }

    public Date getDeliveryEnd() {
        return deliveryEnd;
    }

    public void setDeliveryEnd(Date deliveryEnd) {
        this.deliveryEnd = deliveryEnd;
    }

    public Date getClose() {
        return close;
    }

    public void setClose(Date close) {
        this.close = close;
    }

}
