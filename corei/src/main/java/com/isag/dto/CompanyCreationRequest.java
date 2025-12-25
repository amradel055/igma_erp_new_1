package com.isag.dto;

/**
 * Request DTO for creating a new company with all required setup
 */
public class CompanyCreationRequest {

    private String companyName;
    private String companyNameEn;
    private String companyCode;
    private String branchName;
    private String adminUsername;
    private String adminPassword;
    private String adminName;
    private Integer createdBy;

    // Constructors
    public CompanyCreationRequest() {
    }

    public CompanyCreationRequest(String companyName, String companyNameEn, String companyCode,
                                   String branchName, String adminUsername, String adminPassword,
                                   String adminName, Integer createdBy) {
        this.companyName = companyName;
        this.companyNameEn = companyNameEn;
        this.companyCode = companyCode;
        this.branchName = branchName;
        this.adminUsername = adminUsername;
        this.adminPassword = adminPassword;
        this.adminName = adminName;
        this.createdBy = createdBy;
    }

    // Getters and Setters
    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyNameEn() {
        return companyNameEn;
    }

    public void setCompanyNameEn(String companyNameEn) {
        this.companyNameEn = companyNameEn;
    }

    public String getCompanyCode() {
        return companyCode;
    }

    public void setCompanyCode(String companyCode) {
        this.companyCode = companyCode;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getAdminUsername() {
        return adminUsername;
    }

    public void setAdminUsername(String adminUsername) {
        this.adminUsername = adminUsername;
    }

    public String getAdminPassword() {
        return adminPassword;
    }

    public void setAdminPassword(String adminPassword) {
        this.adminPassword = adminPassword;
    }

    public String getAdminName() {
        return adminName;
    }

    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }

    public Integer getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Integer createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    public String toString() {
        return "CompanyCreationRequest{" +
                "companyName='" + companyName + '\'' +
                ", companyNameEn='" + companyNameEn + '\'' +
                ", companyCode='" + companyCode + '\'' +
                ", branchName='" + branchName + '\'' +
                ", adminUsername='" + adminUsername + '\'' +
                ", adminName='" + adminName + '\'' +
                ", createdBy=" + createdBy +
                '}';
    }
}
