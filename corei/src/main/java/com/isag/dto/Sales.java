/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import com.isag.api.dto.RestUpdateDateDTO;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Sales extends BaseEntityDTO {

    private String customerName;
    private String customerMobile;
    private String gallaryName;
    private Date invoiceDate;
    private Date takeDate;
    private String status;
    private String invoiceNumber;
    private String remarks;
    private Integer customerId;
    private Integer deliveryPlace;
    private Integer deliveryBy;
    private Integer tableNumber;
    private String address;
    private Integer offerId;
    private Integer type;
    private BigDecimal tax;
    private Integer deliveryInfId;
    private List<SalesDetail> salesDetialList;
    private List<SalesDetail> salesDetialListDeleted;
    private Integer time;
    private List<GlBankDTO> banksList;
    private Integer orderStatus;
    private BigDecimal totalPrice;
    private String allDetailsName;
    private Integer isCloud;
    private Integer headPackUpId;
    private Integer typeSave;
    private Integer currencySerial;
    private List<RestUpdateDateDTO> listRestUpdateDateDTO;

    private Integer orderType;
    private String orderTypeValue;
    private Integer isOpen;
    private Integer inventoryId;
    private Integer bankId;
    private Integer serial;

    private Boolean isRecipe;

    private Integer packingBy;
    private Date packingDate;
    private Integer isCloudPacking;

    private List<Integer> bankList;
    private List<Integer> salesList;

    private Date dateFrom;
    private Date dateTo;

    /**
     * @return the customerName
     */
    public String getCustomerName() {
        return customerName;
    }

    /**
     * @param customerName the customerName to set
     */
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    /**
     * @return the gallaryName
     */
    public String getGallaryName() {
        return gallaryName;
    }

    /**
     * @param gallaryName the gallaryName to set
     */
    public void setGallaryName(String gallaryName) {
        this.gallaryName = gallaryName;
    }

    /**
     * @return the invoiceDate
     */
    public Date getInvoiceDate() {
        return invoiceDate;
    }

    /**
     * @param invoiceDate the invoiceDate to set
     */
    public void setInvoiceDate(Date invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    /**
     * @return the takeDate
     */
    public Date getTakeDate() {
        return takeDate;
    }

    /**
     * @param takeDate the takeDate to set
     */
    public void setTakeDate(Date takeDate) {
        this.takeDate = takeDate;
    }

    /**
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * @return the invoiceNumber
     */
    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    /**
     * @param invoiceNumber the invoiceNumber to set
     */
    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    /**
     * @return the remarks
     */
    public String getRemarks() {
        return remarks;
    }

    /**
     * @param remarks the remarks to set
     */
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    /**
     * @return the customerMobile
     */
    public String getCustomerMobile() {
        return customerMobile;
    }

    /**
     * @param customerMobile the customerMobile to set
     */
    public void setCustomerMobile(String customerMobile) {
        this.customerMobile = customerMobile;
    }

    /**
     * @return the customerId
     */
    public Integer getCustomerId() {
        return customerId;
    }

    /**
     * @param customerId the customerId to set
     */
    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    /**
     * @return the salesDetialList
     */
    public List<SalesDetail> getSalesDetialList() {
        return salesDetialList;
    }

    /**
     * @param salesDetialList the salesDetialList to set
     */
    public void setSalesDetialList(List<SalesDetail> salesDetialList) {
        this.salesDetialList = salesDetialList;
    }

    /**
     * @return the deliveryPlace
     */
    public Integer getDeliveryPlace() {
        return deliveryPlace;
    }

    /**
     * @param deliveryPlace the deliveryPlace to set
     */
    public void setDeliveryPlace(Integer deliveryPlace) {
        this.deliveryPlace = deliveryPlace;
    }

    /**
     * @return the offerId
     */
    public Integer getOfferId() {
        return offerId;
    }

    /**
     * @param offerId the offerId to set
     */
    public void setOfferId(Integer offerId) {
        this.offerId = offerId;
    }

    /**
     * @return the tax
     */
    public BigDecimal getTax() {
        return tax;
    }

    /**
     * @param tax the tax to set
     */
    public void setTax(BigDecimal tax) {
        this.tax = tax;
    }

    /**
     * @return the salesDetialListDeleted
     */
    public List<SalesDetail> getSalesDetialListDeleted() {
        return salesDetialListDeleted;
    }

    /**
     * @param salesDetialListDeleted the salesDetialListDeleted to set
     */
    public void setSalesDetialListDeleted(List<SalesDetail> salesDetialListDeleted) {
        this.salesDetialListDeleted = salesDetialListDeleted;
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
     * @return the tableNumber
     */
    public Integer getTableNumber() {
        return tableNumber;
    }

    /**
     * @param tableNumber the tableNumber to set
     */
    public void setTableNumber(Integer tableNumber) {
        this.tableNumber = tableNumber;
    }

    /**
     * @return the type
     */
    public Integer getType() {
        return type;
    }

    /**
     * @param type the type to set
     */
    public void setType(Integer type) {
        this.type = type;
    }

    /**
     * @return the deliveryInfId
     */
    public Integer getDeliveryInfId() {
        return deliveryInfId;
    }

    /**
     * @param deliveryInfId the deliveryInfId to set
     */
    public void setDeliveryInfId(Integer deliveryInfId) {
        this.deliveryInfId = deliveryInfId;
    }

    /**
     * @return the time
     */
    public Integer getTime() {
        return time;
    }

    /**
     * @param time the time to set
     */
    public void setTime(Integer time) {
        this.time = time;
    }

    /**
     * @return the banksList
     */
    public List<GlBankDTO> getBanksList() {
        return banksList;
    }

    /**
     * @param banksList the banksList to set
     */
    public void setBanksList(List<GlBankDTO> banksList) {
        this.banksList = banksList;
    }

    /**
     * @return the orderStatus
     */
    public Integer getOrderStatus() {
        return orderStatus;
    }

    /**
     * @param orderStatus the orderStatus to set
     */
    public void setOrderStatus(Integer orderStatus) {
        this.orderStatus = orderStatus;
    }

    /**
     * @return the totalPrice
     */
    public BigDecimal getTotalPrice() {
        if (totalPrice == null) {
            return BigDecimal.ZERO;
        }
        return totalPrice;
    }

    /**
     * @param totalPrice the totalPrice to set
     */
    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    /**
     * @return the allDetailsName
     */
    public String getAllDetailsName() {
        return allDetailsName;
    }

    /**
     * @param allDetailsName the allDetailsName to set
     */
    public void setAllDetailsName(String allDetailsName) {
        this.allDetailsName = allDetailsName;
    }

    /**
     * @return the isCloud
     */
    public Integer getIsCloud() {
        return isCloud;
    }

    /**
     * @param isCloud the isCloud to set
     */
    public void setIsCloud(Integer isCloud) {
        this.isCloud = isCloud;
    }

    /**
     * @return the headPackUpId
     */
    public Integer getHeadPackUpId() {
        return headPackUpId;
    }

    /**
     * @param headPackUpId the headPackUpId to set
     */
    public void setHeadPackUpId(Integer headPackUpId) {
        this.headPackUpId = headPackUpId;
    }

    /**
     * @return the typeSave
     */
    public Integer getTypeSave() {
        return typeSave;
    }

    /**
     * @param typeSave the typeSave to set
     */
    public void setTypeSave(Integer typeSave) {
        this.typeSave = typeSave;
    }

    /**
     * @return the orderType
     */
    public Integer getOrderType() {
        return orderType;
    }

    /**
     * @param orderType the orderType to set
     */
    public void setOrderType(Integer orderType) {
        this.orderType = orderType;
    }

    /**
     * @return the orderTypeValue
     */
    public String getOrderTypeValue() {
        return orderTypeValue;
    }

    /**
     * @param orderTypeValue the orderTypeValue to set
     */
    public void setOrderTypeValue(String orderTypeValue) {
        this.orderTypeValue = orderTypeValue;
    }

    /**
     * @return the isOpen
     */
    public Integer getIsOpen() {
        return isOpen;
    }

    /**
     * @param isOpen the isOpen to set
     */
    public void setIsOpen(Integer isOpen) {
        this.isOpen = isOpen;
    }

    /**
     * @return the currencySerial
     */
    public Integer getCurrencySerial() {
        return currencySerial;
    }

    /**
     * @param currencySerial the currencySerial to set
     */
    public void setCurrencySerial(Integer currencySerial) {
        this.currencySerial = currencySerial;
    }

    /**
     * @return the inventoryId
     */
    public Integer getInventoryId() {
        return inventoryId;
    }

    /**
     * @param inventoryId the inventoryId to set
     */
    public void setInventoryId(Integer inventoryId) {
        this.inventoryId = inventoryId;
    }

    /**
     * @return the bankId
     */
    public Integer getBankId() {
        return bankId;
    }

    /**
     * @param bankId the bankId to set
     */
    public void setBankId(Integer bankId) {
        this.bankId = bankId;
    }

    /**
     * @return the isRecipe
     */
    public Boolean getIsRecipe() {
        if (isRecipe == null) {
            isRecipe = Boolean.FALSE;
        }
        return isRecipe;
    }

    /**
     * @param isRecipe the isRecipe to set
     */
    public void setIsRecipe(Boolean isRecipe) {
        this.isRecipe = isRecipe;
    }

    /**
     * @return the listRestUpdateDateDTO
     */
    public List<RestUpdateDateDTO> getListRestUpdateDateDTO() {
        if (listRestUpdateDateDTO == null) {
            listRestUpdateDateDTO = new ArrayList<>();

        }
        return listRestUpdateDateDTO;
    }

    /**
     * @param listRestUpdateDateDTO the listRestUpdateDateDTO to set
     */
    public void setListRestUpdateDateDTO(List<RestUpdateDateDTO> listRestUpdateDateDTO) {
        this.listRestUpdateDateDTO = listRestUpdateDateDTO;
    }

    /**
     * @return the packingBy
     */
    public Integer getPackingBy() {
        return packingBy;
    }

    /**
     * @param packingBy the packingBy to set
     */
    public void setPackingBy(Integer packingBy) {
        this.packingBy = packingBy;
    }

    /**
     * @return the packingDate
     */
    public Date getPackingDate() {
        return packingDate;
    }

    /**
     * @param packingDate the packingDate to set
     */
    public void setPackingDate(Date packingDate) {
        this.packingDate = packingDate;
    }

    /**
     * @return the isCloudPacking
     */
    public Integer getIsCloudPacking() {
        return isCloudPacking;
    }

    /**
     * @param isCloudPacking the isCloudPacking to set
     */
    public void setIsCloudPacking(Integer isCloudPacking) {
        this.isCloudPacking = isCloudPacking;
    }

    /**
     * @return the bankList
     */
    public List<Integer> getBankList() {
        return bankList;
    }

    /**
     * @param bankList the bankList to set
     */
    public void setBankList(List<Integer> bankList) {
        this.bankList = bankList;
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
     * @return the salesList
     */
    public List<Integer> getSalesList() {
        return salesList;
    }

    /**
     * @param salesList the salesList to set
     */
    public void setSalesList(List<Integer> salesList) {
        this.salesList = salesList;
    }

    /**
     * @return the dateFrom
     */
    public Date getDateFrom() {
        return dateFrom;
    }

    /**
     * @param dateFrom the dateFrom to set
     */
    public void setDateFrom(Date dateFrom) {
        this.dateFrom = dateFrom;
    }

    /**
     * @return the dateTo
     */
    public Date getDateTo() {
        return dateTo;
    }

    /**
     * @param dateTo the dateTo to set
     */
    public void setDateTo(Date dateTo) {
        this.dateTo = dateTo;
    }

    /**
     * @return the deliveryBy
     */
    public Integer getDeliveryBy() {
        return deliveryBy;
    }

    /**
     * @param deliveryBy the deliveryBy to set
     */
    public void setDeliveryBy(Integer deliveryBy) {
        this.deliveryBy = deliveryBy;
    }
}
