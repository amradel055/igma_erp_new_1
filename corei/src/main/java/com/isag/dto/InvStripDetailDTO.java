/*
 * DTO (Data Transfer Object) for InvStripDetail
 */
package com.isag.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class InvStripDetailDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer serial;
    private Integer stripId;
    private Integer itemId;

    private String itemCode;
    private String itemName;
    private String itemNameEn;

    private BigDecimal bookBalance;
    private BigDecimal actualAmount;
    private BigDecimal difference;

    private boolean markEdit;
    private BigDecimal currentQuantityInStore;

    // Additional fields for service compatibility
    private InvStripDTO invStripId;
    private InvItemDTO invItemId;
    private Integer index;
    private Integer createdBy;
    private Date createdDate;
    private Integer companyId;

    public InvStripDetailDTO() {
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getSerial() { return serial; }
    public void setSerial(Integer serial) { this.serial = serial; }

    public Integer getStripId() { return stripId; }
    public void setStripId(Integer stripId) { this.stripId = stripId; }

    public Integer getItemId() { return itemId; }
    public void setItemId(Integer itemId) { this.itemId = itemId; }

    public String getItemCode() { return itemCode; }
    public void setItemCode(String itemCode) { this.itemCode = itemCode; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getItemNameEn() { return itemNameEn; }
    public void setItemNameEn(String itemNameEn) { this.itemNameEn = itemNameEn; }

    public BigDecimal getBookBalance() { return bookBalance; }
    public void setBookBalance(BigDecimal bookBalance) { this.bookBalance = bookBalance; }

    public BigDecimal getActualAmount() { return actualAmount; }
    public void setActualAmount(BigDecimal actualAmount) {
        this.actualAmount = actualAmount;
        if (this.bookBalance != null && actualAmount != null) {
            this.difference = this.bookBalance.subtract(actualAmount);
        }
    }

    public BigDecimal getDifference() {
        if (difference == null && bookBalance != null && actualAmount != null) {
            difference = bookBalance.subtract(actualAmount);
        }
        return difference;
    }
    public void setDifference(BigDecimal difference) { this.difference = difference; }

    public boolean isMarkEdit() { return markEdit; }
    public void setMarkEdit(boolean markEdit) { this.markEdit = markEdit; }

    public BigDecimal getCurrentQuantityInStore() { return currentQuantityInStore; }
    public void setCurrentQuantityInStore(BigDecimal currentQuantityInStore) { this.currentQuantityInStore = currentQuantityInStore; }

    public InvStripDTO getInvStripId() { return invStripId; }
    public void setInvStripId(InvStripDTO invStripId) { this.invStripId = invStripId; }

    public InvItemDTO getInvItemId() { return invItemId; }
    public void setInvItemId(InvItemDTO invItemId) { this.invItemId = invItemId; }

    public Integer getIndex() { return index; }
    public void setIndex(Integer index) { this.index = index; }

    public Integer getCreatedBy() { return createdBy; }
    public void setCreatedBy(Integer createdBy) { this.createdBy = createdBy; }

    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }

    public Integer getCompanyId() { return companyId; }
    public void setCompanyId(Integer companyId) { this.companyId = companyId; }
}
