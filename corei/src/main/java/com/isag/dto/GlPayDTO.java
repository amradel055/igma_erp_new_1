/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import java.math.BigDecimal;

/**
 *
 * @author amr
 */
public class GlPayDTO  {

    private GlBankDTO bank;
    private BigDecimal value;


    public GlPayDTO() {
    }

    /**
     * @return the bank
     */
    public GlBankDTO getBank() {
        return bank;
    }

    /**
     * @param bank the bank to set
     */
    public void setBank(GlBankDTO bank) {
        this.bank = bank;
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

    

  

}
