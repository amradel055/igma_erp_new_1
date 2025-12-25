package com.isag.dto;

/**
 * Response DTO containing the IDs of all created entities
 */
public class CompanyCreationResponse {

    private Integer companyId;
    private Integer branchId;
    private Integer glYearId;
    private Integer inventoryId;
    private Integer bankId;
    private Integer currencyId;
    private Integer roleId;
    private Integer userId;
    private Integer globalItemId;
    private Integer purchaseDelegatorId;
    private Integer salesDelegatorId;
    private Integer cashClientId;
    private Integer cashSupplierId;
    private String username;
    private String message;
    private boolean success;

    // Constructors
    public CompanyCreationResponse() {
    }

    public CompanyCreationResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // Getters and Setters
    public Integer getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Integer companyId) {
        this.companyId = companyId;
    }

    public Integer getBranchId() {
        return branchId;
    }

    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
    }

    public Integer getGlYearId() {
        return glYearId;
    }

    public void setGlYearId(Integer glYearId) {
        this.glYearId = glYearId;
    }

    public Integer getInventoryId() {
        return inventoryId;
    }

    public void setInventoryId(Integer inventoryId) {
        this.inventoryId = inventoryId;
    }

    public Integer getBankId() {
        return bankId;
    }

    public void setBankId(Integer bankId) {
        this.bankId = bankId;
    }

    public Integer getCurrencyId() {
        return currencyId;
    }

    public void setCurrencyId(Integer currencyId) {
        this.currencyId = currencyId;
    }

    public Integer getRoleId() {
        return roleId;
    }

    public void setRoleId(Integer roleId) {
        this.roleId = roleId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getGlobalItemId() {
        return globalItemId;
    }

    public void setGlobalItemId(Integer globalItemId) {
        this.globalItemId = globalItemId;
    }

    public Integer getPurchaseDelegatorId() {
        return purchaseDelegatorId;
    }

    public void setPurchaseDelegatorId(Integer purchaseDelegatorId) {
        this.purchaseDelegatorId = purchaseDelegatorId;
    }

    public Integer getSalesDelegatorId() {
        return salesDelegatorId;
    }

    public void setSalesDelegatorId(Integer salesDelegatorId) {
        this.salesDelegatorId = salesDelegatorId;
    }

    public Integer getCashClientId() {
        return cashClientId;
    }

    public void setCashClientId(Integer cashClientId) {
        this.cashClientId = cashClientId;
    }

    public Integer getCashSupplierId() {
        return cashSupplierId;
    }

    public void setCashSupplierId(Integer cashSupplierId) {
        this.cashSupplierId = cashSupplierId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    @Override
    public String toString() {
        return "CompanyCreationResponse{" +
                "companyId=" + companyId +
                ", branchId=" + branchId +
                ", glYearId=" + glYearId +
                ", inventoryId=" + inventoryId +
                ", bankId=" + bankId +
                ", currencyId=" + currencyId +
                ", roleId=" + roleId +
                ", userId=" + userId +
                ", globalItemId=" + globalItemId +
                ", purchaseDelegatorId=" + purchaseDelegatorId +
                ", salesDelegatorId=" + salesDelegatorId +
                ", cashClientId=" + cashClientId +
                ", cashSupplierId=" + cashSupplierId +
                ", username='" + username + '\'' +
                ", message='" + message + '\'' +
                ", success=" + success +
                '}';
    }
}
