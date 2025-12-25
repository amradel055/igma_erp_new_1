/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import com.isag.define.InventoryPricesGroupEnum;

/**
 *
 * @author amr
 */
public class InvInventoryDTO extends BaseEntityDTO {

    private String msg;
    private String code;
    private String name;
    private String typeItem;
    private InventoryPricesGroupEnum sellPriceType;
    private GlAccountDTO accountId;
    private CostCenterDTO costCenterId;
    private GlAdminUnitDTO adminUnitId;
    private Integer invName;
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
     * @return the typeItem
     */
    public String getTypeItem() {
        return typeItem;
    }

    /**
     * @param typeItem the typeItem to set
     */
    public void setTypeItem(String typeItem) {
        this.typeItem = typeItem;
    }

    /**
     * @return the sellPriceType
     */
    public InventoryPricesGroupEnum getSellPriceType() {
        return sellPriceType;
    }

    /**
     * @param sellPriceType the sellPriceType to set
     */
    public void setSellPriceType(InventoryPricesGroupEnum sellPriceType) {
        this.sellPriceType = sellPriceType;
    }

    /**
     * @return the accountId
     */
    public GlAccountDTO getAccountId() {
        return accountId;
    }

    /**
     * @param accountId the accountId to set
     */
    public void setAccountId(GlAccountDTO accountId) {
        this.accountId = accountId;
    }

    /**
     * @return the costCenterId
     */
    public CostCenterDTO getCostCenterId() {
        return costCenterId;
    }

    /**
     * @param costCenterId the costCenterId to set
     */
    public void setCostCenterId(CostCenterDTO costCenterId) {
        this.costCenterId = costCenterId;
    }

    /**
     * @return the adminUnitId
     */
    public GlAdminUnitDTO getAdminUnitId() {
        return adminUnitId;
    }

    /**
     * @param adminUnitId the adminUnitId to set
     */
    public void setAdminUnitId(GlAdminUnitDTO adminUnitId) {
        this.adminUnitId = adminUnitId;
    }

    /**
     * @return the msg
     */
    public String getMsg() {
        return msg;
    }

    /**
     * @param msg the msg to set
     */
    public void setMsg(String msg) {
        this.msg = msg;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (getId() != null ? getId().hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof InvInventoryDTO)) {
            return false;
        }
        InvInventoryDTO other = (InvInventoryDTO) object;
        if ((this.getId() == null && other.getId() != null) || (this.getId() != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return name + " " + code;
    }

    /**
     * @return the invName
     */
    public Integer getInvName() {
        return invName;
    }

    /**
     * @param invName the invName to set
     */
    public void setInvName(Integer invName) {
        this.invName = invName;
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
