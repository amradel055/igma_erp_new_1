/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.api.dto;

import java.math.BigDecimal;

public class GeneralInvTransferData {

    /**
     * @return the transTo
     */
    public String getTransTo() {
        return transTo;
    }

    /**
     * @param transTo the transTo to set
     */
    public void setTransTo(String transTo) {
        this.transTo = transTo;
    }

    /**
     * @return the transFrom
     */
    public String getTransFrom() {
        return transFrom;
    }

    /**
     * @param transFrom the transFrom to set
     */
    public void setTransFrom(String transFrom) {
        this.transFrom = transFrom;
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

    private String transTo;
    private String transFrom;
    private  BigDecimal quantity ;
    

  

}
