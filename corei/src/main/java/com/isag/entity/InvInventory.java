/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import com.isag.define.InventoryPricesGroupEnum;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author WIN7
 */
@Entity
@Table(name = "inv_inventory")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "InvInventory.findAll", query = "SELECT i FROM InvInventory i"),
    @NamedQuery(name = "InvInventory.findById", query = "SELECT i FROM InvInventory i WHERE i.id = :id"),
    @NamedQuery(name = "InvInventory.findByCode", query = "SELECT i FROM InvInventory i WHERE i.code = :code"),
    @NamedQuery(name = "InvInventory.findByName", query = "SELECT i FROM InvInventory i WHERE i.name = :name"),
    @NamedQuery(name = "InvInventory.findByTypeItem", query = "SELECT i FROM InvInventory i WHERE i.typeItem = :typeItem"),
    @NamedQuery(name = "InvInventory.findBySellPriceType", query = "SELECT i FROM InvInventory i WHERE i.sellPriceType = :sellPriceType"),
    @NamedQuery(name = "InvInventory.findByModificationDate", query = "SELECT i FROM InvInventory i WHERE i.modificationDate = :modificationDate"),
    @NamedQuery(name = "InvInventory.findByCreationDate", query = "SELECT i FROM InvInventory i WHERE i.creationDate = :creationDate")})
public class InvInventory extends BaseEntity {

    @Column(name = "code")
    private String code;
    @Basic(optional = false)
    @Column(name = "name")
    private String name;
    @Column(name = "type_item")
    private String typeItem;
    @Column(name = "sell_price_type")
    @Enumerated(EnumType.STRING)
    private InventoryPricesGroupEnum sellPriceType;
    @JoinColumn(name = "account_id", referencedColumnName = "id")
    @ManyToOne
    private GlAccount accountId;
    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;
    @JoinColumn(name = "cost_center_id", referencedColumnName = "id")
    @ManyToOne
    private CostCenter costCenterId;
    @JoinColumn(name = "admin_unit_id", referencedColumnName = "id")
    @ManyToOne
    private GlAdminUnit adminUnitId;
    @Column(name = "daribaValue")
    private String daribaValue;
    @Column(name = "segilValue")
    private String segilValue;
    
    @Size(max = 450)
    @Column(name = "left_up_1")
    private String leftUp1;
    @Size(max = 450)
    @Column(name = "left_up_2")
    private String leftUp2;
    @Size(max = 450)
    @Column(name = "left_up_3")
    private String leftUp3;
    @Size(max = 450)
    @Column(name = "right_up_1")
    private String rightUp1;
    @Size(max = 450)
    @Column(name = "right_up_2")
    private String rightUp2;
    @Size(max = 450)
    @Column(name = "right_up_3")
    private String rightUp3;
    @Size(max = 450)
    @Column(name = "right_up_4")
    private String rightUp4;
    @Size(max = 450)
    @Column(name = "left_up_4")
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
    

    public InvInventory() {
    }

    public InvInventory(Integer id) {
        this.id = id;
    }

    public InvInventory(Integer id, String name, Date creationDate) {
        this.id = id;
        this.name = name;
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

    public String getTypeItem() {
        return typeItem;
    }

    public void setTypeItem(String typeItem) {
        this.typeItem = typeItem;
    }

    public GlAccount getAccountId() {
        return accountId;
    }

    public void setAccountId(GlAccount accountId) {
        this.accountId = accountId;
    }

    public Branch getBranchId() {
        return branchId;
    }

    public void setBranchId(Branch branchId) {
        this.branchId = branchId;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof InvInventory)) {
            return false;
        }
        InvInventory other = (InvInventory) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    public InventoryPricesGroupEnum getSellPriceType() {
        return sellPriceType;
    }

    public void setSellPriceType(InventoryPricesGroupEnum sellPriceType) {
        this.sellPriceType = sellPriceType;
    }

    @Override
    public String toString() {
        return name + " " + code;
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
