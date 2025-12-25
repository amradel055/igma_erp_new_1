/*
 * DTO (Data Transfer Object) for InvStrip
 * Generated for: AdjustInventoryFormMB
 */
package com.isag.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class InvStripDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;
    private String stripDocument;
    private Date stripDate;
    private String remarks;
    private Integer serial;
    private Integer type;

    private InvInventoryDTO inventoryId;
    private Integer companyId;
    private Integer branchId;

    private String inventoryName;
    private String inventoryCode;

    private Integer createdBy;
    private Date createdDate;
    private Date creationDate;
    private Integer modifiedBy;
    private Date modificationDate;

    private Integer index;
    private String msg;

    private List<InvStripDetailDTO> details;

    private BigDecimal totalActualQuantity;
    private BigDecimal totalBookBalance;
    private BigDecimal totalDifference;

    private String statusLabel;
    private boolean canEdit;
    private boolean canDelete;
    private boolean canApprove;
    private boolean canPost;

    public InvStripDTO() {
        this.type = 1;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getStripDocument() { return stripDocument; }
    public void setStripDocument(String stripDocument) { this.stripDocument = stripDocument; }

    public Date getStripDate() { return stripDate; }
    public void setStripDate(Date stripDate) { this.stripDate = stripDate; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public Integer getSerial() { return serial; }
    public void setSerial(Integer serial) { this.serial = serial; }

    public Integer getType() { return type; }
    public void setType(Integer type) { this.type = type; }

    public InvInventoryDTO getInventoryId() { return inventoryId; }
    public void setInventoryId(InvInventoryDTO inventoryId) { this.inventoryId = inventoryId; }

    public Integer getCompanyId() { return companyId; }
    public void setCompanyId(Integer companyId) { this.companyId = companyId; }

    public Integer getBranchId() { return branchId; }
    public void setBranchId(Integer branchId) { this.branchId = branchId; }

    public String getInventoryName() { return inventoryName; }
    public void setInventoryName(String inventoryName) { this.inventoryName = inventoryName; }

    public String getInventoryCode() { return inventoryCode; }
    public void setInventoryCode(String inventoryCode) { this.inventoryCode = inventoryCode; }

    public Integer getCreatedBy() { return createdBy; }
    public void setCreatedBy(Integer createdBy) { this.createdBy = createdBy; }

    public Date getCreationDate() { return creationDate; }
    public void setCreationDate(Date creationDate) { this.creationDate = creationDate; }

    public Integer getModifiedBy() { return modifiedBy; }
    public void setModifiedBy(Integer modifiedBy) { this.modifiedBy = modifiedBy; }

    public Date getModificationDate() { return modificationDate; }
    public void setModificationDate(Date modificationDate) { this.modificationDate = modificationDate; }

    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }

    public Integer getIndex() { return index; }
    public void setIndex(Integer index) { this.index = index; }

    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }

    public List<InvStripDetailDTO> getDetails() { return details; }
    public void setDetails(List<InvStripDetailDTO> details) { this.details = details; }

    public BigDecimal getTotalActualQuantity() { return totalActualQuantity; }
    public void setTotalActualQuantity(BigDecimal totalActualQuantity) { this.totalActualQuantity = totalActualQuantity; }

    public BigDecimal getTotalBookBalance() { return totalBookBalance; }
    public void setTotalBookBalance(BigDecimal totalBookBalance) { this.totalBookBalance = totalBookBalance; }

    public BigDecimal getTotalDifference() {
        if (totalBookBalance != null && totalActualQuantity != null) {
            return totalBookBalance.subtract(totalActualQuantity);
        }
        return totalDifference;
    }
    public void setTotalDifference(BigDecimal totalDifference) { this.totalDifference = totalDifference; }

    public String getStatusLabel() { return statusLabel; }
    public void setStatusLabel(String statusLabel) { this.statusLabel = statusLabel; }

    public boolean isCanEdit() { return canEdit; }
    public void setCanEdit(boolean canEdit) { this.canEdit = canEdit; }

    public boolean isCanDelete() { return canDelete; }
    public void setCanDelete(boolean canDelete) { this.canDelete = canDelete; }

    public boolean isCanApprove() { return canApprove; }
    public void setCanApprove(boolean canApprove) { this.canApprove = canApprove; }

    public boolean isCanPost() { return canPost; }
    public void setCanPost(boolean canPost) { this.canPost = canPost; }
    

}
