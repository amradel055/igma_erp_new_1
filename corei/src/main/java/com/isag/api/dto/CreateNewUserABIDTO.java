/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.api.dto;

import com.isag.core.UserDataDTO;
import com.isag.define.CompanyActivityClassEnum;
import com.isag.entity.Employee;
import com.isag.entity.IsagCompany;
import com.isag.entity.Symbol;

import java.util.List;

/**
 *
 * @author Lenovo
 */
public class CreateNewUserABIDTO {

    
    private Integer createdBy ; 
    private Integer id;
    private String companyName;
    private String companyNameEn;
    private String companyCode;
    private String screenMode;
    private Integer companyId;
    private String code_bussiness;
    private String resposibility;
    private String phone;
    private String fax;
    private String address;
    private String addressEn;
    private UserDataDTO userData;
    private List<Integer> selectedLanguageIds;
    private List<Symbol> allSupportedLanguages;
    private List<String> selectedLanguagesBackup;
    private List<Symbol> selectedLanguages;
    private IsagCompany companySave;
    private String fileName;
    private String uploadedImage;

    private Integer serial;
    private Integer branchId;
    private String nameAr;
    private String nameEn;
    private String address1;
    private String address2;
    private String address3;
    private String mobile;
    private String faxBranch;
    private String email;
    private String taxCode;
    private String iconPath;
    private byte[] contents;
    private List<IsagCompany> userCompany;
    private Integer selectedCompanyId;
    private CompanyActivityClassEnum companyActivity;
    private String imageName;

    private String userName;
    private String userPassword;
    private String userCode;
    private Symbol userLang;
    private String userCompanyCode;
    private IsagCompany company;
    private Integer userId;
    private Integer selectedLangId;
    private Integer master;
    private List<Symbol> languages;
    private Employee employeeSelected;


    /**
     * @return the companyName
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * @param companyName the companyName to set
     */
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    /**
     * @return the companyNameEn
     */
    public String getCompanyNameEn() {
        return companyNameEn;
    }

    /**
     * @param companyNameEn the companyNameEn to set
     */
    public void setCompanyNameEn(String companyNameEn) {
        this.companyNameEn = companyNameEn;
    }

    /**
     * @return the companyCode
     */
    public String getCompanyCode() {
        return companyCode;
    }

    /**
     * @param companyCode the companyCode to set
     */
    public void setCompanyCode(String companyCode) {
        this.companyCode = companyCode;
    }

    /**
     * @return the screenMode
     */
    public String getScreenMode() {
        return screenMode;
    }

    /**
     * @param screenMode the screenMode to set
     */
    public void setScreenMode(String screenMode) {
        this.screenMode = screenMode;
    }

    /**
     * @return the companyId
     */
    public Integer getCompanyId() {
        return companyId;
    }

    /**
     * @param companyId the companyId to set
     */
    public void setCompanyId(Integer companyId) {
        this.companyId = companyId;
    }

    /**
     * @return the code_bussiness
     */
    public String getCode_bussiness() {
        return code_bussiness;
    }

    /**
     * @param code_bussiness the code_bussiness to set
     */
    public void setCode_bussiness(String code_bussiness) {
        this.code_bussiness = code_bussiness;
    }

    /**
     * @return the resposibility
     */
    public String getResposibility() {
        return resposibility;
    }

    /**
     * @param resposibility the resposibility to set
     */
    public void setResposibility(String resposibility) {
        this.resposibility = resposibility;
    }

    /**
     * @return the phone
     */
    public String getPhone() {
        return phone;
    }

    /**
     * @param phone the phone to set
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * @return the fax
     */
    public String getFax() {
        return fax;
    }

    /**
     * @param fax the fax to set
     */
    public void setFax(String fax) {
        this.fax = fax;
    }

    /**
     * @return the address
     */
    public String getAddress() {
        return address;
    }

    /**
     * @param address the address to set
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * @return the addressEn
     */
    public String getAddressEn() {
        return addressEn;
    }

    /**
     * @param addressEn the addressEn to set
     */
    public void setAddressEn(String addressEn) {
        this.addressEn = addressEn;
    }

    /**
     * @return the userData
     */
    public UserDataDTO getUserData() {
        return userData;
    }

    /**
     * @param userData the userData to set
     */
    public void setUserData(UserDataDTO userData) {
        this.userData = userData;
    }

    /**
     * @return the selectedLanguageIds
     */
    public List<Integer> getSelectedLanguageIds() {
        return selectedLanguageIds;
    }

    /**
     * @param selectedLanguageIds the selectedLanguageIds to set
     */
    public void setSelectedLanguageIds(List<Integer> selectedLanguageIds) {
        this.selectedLanguageIds = selectedLanguageIds;
    }

    /**
     * @return the allSupportedLanguages
     */
    public List<Symbol> getAllSupportedLanguages() {
        return allSupportedLanguages;
    }

    /**
     * @param allSupportedLanguages the allSupportedLanguages to set
     */
    public void setAllSupportedLanguages(List<Symbol> allSupportedLanguages) {
        this.allSupportedLanguages = allSupportedLanguages;
    }

    /**
     * @return the selectedLanguagesBackup
     */
    public List<String> getSelectedLanguagesBackup() {
        return selectedLanguagesBackup;
    }

    /**
     * @param selectedLanguagesBackup the selectedLanguagesBackup to set
     */
    public void setSelectedLanguagesBackup(List<String> selectedLanguagesBackup) {
        this.selectedLanguagesBackup = selectedLanguagesBackup;
    }

    /**
     * @return the selectedLanguages
     */
    public List<Symbol> getSelectedLanguages() {
        return selectedLanguages;
    }

    /**
     * @param selectedLanguages the selectedLanguages to set
     */
    public void setSelectedLanguages(List<Symbol> selectedLanguages) {
        this.selectedLanguages = selectedLanguages;
    }

    /**
     * @return the companySave
     */
    public IsagCompany getCompanySave() {
        return companySave;
    }

    /**
     * @param companySave the companySave to set
     */
    public void setCompanySave(IsagCompany companySave) {
        this.companySave = companySave;
    }

    /**
     * @return the fileName
     */
    public String getFileName() {
        return fileName;
    }

    /**
     * @param fileName the fileName to set
     */
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    /**
     * @return the uploadedImage
     */
    public String getUploadedImage() {
        return uploadedImage;
    }

    /**
     * @param uploadedImage the uploadedImage to set
     */
    public void setUploadedImage(String uploadedImage) {
        this.uploadedImage = uploadedImage;
    }

    /**
     * @return the serial
     */
    public Integer getSerial() {
        return serial;
    }

    /**
     * @param serial the serial to set
     */
    public void setSerial(Integer serial) {
        this.serial = serial;
    }

    /**
     * @return the branchId
     */
    public Integer getBranchId() {
        return branchId;
    }

    /**
     * @param branchId the branchId to set
     */
    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
    }

    /**
     * @return the nameAr
     */
    public String getNameAr() {
        return nameAr;
    }

    /**
     * @param nameAr the nameAr to set
     */
    public void setNameAr(String nameAr) {
        this.nameAr = nameAr;
    }

    /**
     * @return the nameEn
     */
    public String getNameEn() {
        return nameEn;
    }

    /**
     * @param nameEn the nameEn to set
     */
    public void setNameEn(String nameEn) {
        this.nameEn = nameEn;
    }

    /**
     * @return the address1
     */
    public String getAddress1() {
        return address1;
    }

    /**
     * @param address1 the address1 to set
     */
    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    /**
     * @return the address2
     */
    public String getAddress2() {
        return address2;
    }

    /**
     * @param address2 the address2 to set
     */
    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    /**
     * @return the address3
     */
    public String getAddress3() {
        return address3;
    }

    /**
     * @param address3 the address3 to set
     */
    public void setAddress3(String address3) {
        this.address3 = address3;
    }

    /**
     * @return the mobile
     */
    public String getMobile() {
        return mobile;
    }

    /**
     * @param mobile the mobile to set
     */
    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    /**
     * @return the faxBranch
     */
    public String getFaxBranch() {
        return faxBranch;
    }

    /**
     * @param faxBranch the faxBranch to set
     */
    public void setFaxBranch(String faxBranch) {
        this.faxBranch = faxBranch;
    }

    /**
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * @return the taxCode
     */
    public String getTaxCode() {
        return taxCode;
    }

    /**
     * @param taxCode the taxCode to set
     */
    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    /**
     * @return the iconPath
     */
    public String getIconPath() {
        return iconPath;
    }

    /**
     * @param iconPath the iconPath to set
     */
    public void setIconPath(String iconPath) {
        this.iconPath = iconPath;
    }

    /**
     * @return the contents
     */
    public byte[] getContents() {
        return contents;
    }

    /**
     * @param contents the contents to set
     */
    public void setContents(byte[] contents) {
        this.contents = contents;
    }

    /**
     * @return the userCompany
     */
    public List<IsagCompany> getUserCompany() {
        return userCompany;
    }

    /**
     * @param userCompany the userCompany to set
     */
    public void setUserCompany(List<IsagCompany> userCompany) {
        this.userCompany = userCompany;
    }

    /**
     * @return the selectedCompanyId
     */
    public Integer getSelectedCompanyId() {
        return selectedCompanyId;
    }

    /**
     * @param selectedCompanyId the selectedCompanyId to set
     */
    public void setSelectedCompanyId(Integer selectedCompanyId) {
        this.selectedCompanyId = selectedCompanyId;
    }

    /**
     * @return the companyActivity
     */
    public CompanyActivityClassEnum getCompanyActivity() {
        return companyActivity;
    }

    /**
     * @param companyActivity the companyActivity to set
     */
    public void setCompanyActivity(CompanyActivityClassEnum companyActivity) {
        this.companyActivity = companyActivity;
    }

    /**
     * @return the imageName
     */
    public String getImageName() {
        return imageName;
    }

    /**
     * @param imageName the imageName to set
     */
    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    /**
     * @return the id
     */
    public Integer getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * @return the userName
     */
    public String getUserName() {
        return userName;
    }

    /**
     * @param userName the userName to set
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * @return the userPassword
     */
    public String getUserPassword() {
        return userPassword;
    }

    /**
     * @param userPassword the userPassword to set
     */
    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    /**
     * @return the userCode
     */
    public String getUserCode() {
        return userCode;
    }

    /**
     * @param userCode the userCode to set
     */
    public void setUserCode(String userCode) {
        this.userCode = userCode;
    }

    /**
     * @return the userLang
     */
    public Symbol getUserLang() {
        return userLang;
    }

    /**
     * @param userLang the userLang to set
     */
    public void setUserLang(Symbol userLang) {
        this.userLang = userLang;
    }

    /**
     * @return the userCompanyCode
     */
    public String getUserCompanyCode() {
        return userCompanyCode;
    }

    /**
     * @param userCompanyCode the userCompanyCode to set
     */
    public void setUserCompanyCode(String userCompanyCode) {
        this.userCompanyCode = userCompanyCode;
    }

    /**
     * @return the company
     */
    public IsagCompany getCompany() {
        return company;
    }

    /**
     * @param company the company to set
     */
    public void setCompany(IsagCompany company) {
        this.company = company;
    }

    /**
     * @return the userId
     */
    public Integer getUserId() {
        return userId;
    }

    /**
     * @param userId the userId to set
     */
    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    /**
     * @return the selectedLangId
     */
    public Integer getSelectedLangId() {
        return selectedLangId;
    }

    /**
     * @param selectedLangId the selectedLangId to set
     */
    public void setSelectedLangId(Integer selectedLangId) {
        this.selectedLangId = selectedLangId;
    }

    /**
     * @return the master
     */
    public Integer getMaster() {
        return master;
    }

    /**
     * @param master the master to set
     */
    public void setMaster(Integer master) {
        this.master = master;
    }

    /**
     * @return the languages
     */
    public List<Symbol> getLanguages() {
        return languages;
    }

    /**
     * @param languages the languages to set
     */
    public void setLanguages(List<Symbol> languages) {
        this.languages = languages;
    }

    /**
     * @return the employeeSelected
     */
    public Employee getEmployeeSelected() {
        return employeeSelected;
    }

    /**
     * @param employeeSelected the employeeSelected to set
     */
    public void setEmployeeSelected(Employee employeeSelected) {
        this.employeeSelected = employeeSelected;
    }

    /**
     * @return the createdBy
     */
    public Integer getCreatedBy() {
        return createdBy;
    }

    /**
     * @param createdBy the createdBy to set
     */
    public void setCreatedBy(Integer createdBy) {
        this.createdBy = createdBy;
    }

}
