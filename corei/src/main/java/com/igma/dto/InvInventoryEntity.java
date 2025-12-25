/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.igma.dto;

import com.isag.define.InventoryPricesGroupEnum;
import com.isag.entity.CostCenter;
import com.isag.entity.GlAccount;
import com.isag.entity.GlAdminUnit;

/**
 *
 * @author hq002
 */
public class InvInventoryEntity {

    private String code;
    private String name;
    private InventoryPricesGroupEnum sellPriceType;
    private String type;
    private CostCenter costCenterId;
    private GlAdminUnit adminUnitId;
    private GlAccount accountId;
    
    private String daribaValue;
    private String segilValue;
    
    private String leftUp1;
    private String leftUp2;
    private String leftUp3;
    private String rightUp1;
    private String rightUp2;
    private String rightUp3;
    private String rightUp4;
    private String leftUp4;
    
    public String getLeftUp1() {
        return leftUp1;
    }

    public void setLeftUp1(String leftUp1) {
        this.leftUp1 = leftUp1;
    }

    public String getLeftUp2() {
        return leftUp2;
    }

    public void setLeftUp2(String leftUp2) {
        this.leftUp2 = leftUp2;
    }

    public String getLeftUp3() {
        return leftUp3;
    }

    public void setLeftUp3(String leftUp3) {
        this.leftUp3 = leftUp3;
    }

    public String getRightUp1() {
        return rightUp1;
    }

    public void setRightUp1(String rightUp1) {
        this.rightUp1 = rightUp1;
    }

    public String getRightUp2() {
        return rightUp2;
    }

    public void setRightUp2(String rightUp2) {
        this.rightUp2 = rightUp2;
    }

    public String getRightUp3() {
        return rightUp3;
    }

    public void setRightUp3(String rightUp3) {
        this.rightUp3 = rightUp3;
    }

    public String getRightUp4() {
        return rightUp4;
    }

    public void setRightUp4(String rightUp4) {
        this.rightUp4 = rightUp4;
    }

    public String getLeftUp4() {
        return leftUp4;
    }

    public void setLeftUp4(String leftUp4) {
        this.leftUp4 = leftUp4;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public InventoryPricesGroupEnum getSellPriceType() {
        return sellPriceType;
    }

    public void setSellPriceType(InventoryPricesGroupEnum sellPriceType) {
        this.sellPriceType = sellPriceType;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public CostCenter getCostCenterId() {
        return costCenterId;
    }

    public void setCostCenterId(CostCenter costCenterId) {
        this.costCenterId = costCenterId;
    }

    public GlAdminUnit getAdminUnitId() {
        return adminUnitId;
    }

    public void setAdminUnitId(GlAdminUnit adminUnitId) {
        this.adminUnitId = adminUnitId;
    }

    public GlAccount getAccountId() {
        return accountId;
    }

    public void setAccountId(GlAccount accountId) {
        this.accountId = accountId;
    }

    /**
     * @return the daribaValue
     */
    public String getDaribaValue() {
        return daribaValue;
    }

    /**
     * @param daribaValue the daribaValue to set
     */
    public void setDaribaValue(String daribaValue) {
        this.daribaValue = daribaValue;
    }

    /**
     * @return the segilValue
     */
    public String getSegilValue() {
        return segilValue;
    }

    /**
     * @param segilValue the segilValue to set
     */
    public void setSegilValue(String segilValue) {
        this.segilValue = segilValue;
    }
}
