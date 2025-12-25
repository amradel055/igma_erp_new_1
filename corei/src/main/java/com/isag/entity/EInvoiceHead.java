/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "e_invoice_head")
public class EInvoiceHead extends BaseEntity {

    @JoinColumn(name = "issuer_id", referencedColumnName = "id")
    @ManyToOne
    private EInvoiceIssuer issuerId;

    @JoinColumn(name = "receiver_id", referencedColumnName = "id")
    @ManyToOne
    private InvOrganizationSite receiverId;

    @Column(name = "document_type")
    private String documentType;

    @Column(name = "document_type_version")
    private String documentTypeVersion;

    @Column(name = "date_time_issued")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateTimeIssued;

    @Column(name = "tax_payer_activity_code")
    private String taxPayerActivityCode;

    @Column(name = "internal_id")
    private String internalId;

    @Column(name = "purchase_order_reference")
    private String purchaseOrderReference;

    @Column(name = "purchase_order_description")
    private String purchaseOrderDescription;

    @Column(name = "sales_order_description")
    private String salesOrderDescription;

    @Column(name = "proforma_invoice_number")
    private String proforma_invoice_number;

    @Column(name = "payment_bank_name")
    private String paymentBankName;

    @Column(name = "payment_bank_address")
    private String paymentBankAddress;

    @Column(name = "payment_bank_account_no")
    private String paymentBankAccountNo;

    @Column(name = "payment_bank_account_ban")
    private String paymentBankAccountBan;

    @Column(name = "payment_swift_code")
    private String paymentSwiftCode;

    @Column(name = "payment_terms")
    private String paymentTerms;

    @Column(name = "delivery_approach")
    private String deliveryApproach;

    @Column(name = "delivery_packaging")
    private String deliveryPackaging;

    @Column(name = "delivery_date_validity")
    private String deliveryDateValidity;

    @Column(name = "delivery_export_port")
    private String deliveryExportPort;

    @Column(name = "delivery_country_of_origin")
    private String deliveryCountryOfOrigin;

    @Column(name = "delivery_gross_weight")
    private String deliveryGrossWeight;

    @Column(name = "delivery_net_weight")
    private String deliveryNetWeight;

    @Column(name = "delivery_terms")
    private String deliveryTerms;

    @Column(name = "total_sales_amount")
    private BigDecimal totalSalesAmount;

    @Column(name = "total_discount_amount")
    private BigDecimal totalDiscountAmount;

    @Column(name = "net_amount")
    private BigDecimal netAmount;

    @Column(name = "extra_discount_amount")
    private BigDecimal extraDiscountAmount;

    @Column(name = "total_items_discount_amount")
    private BigDecimal totalItemsDiscountAmount;

    @Column(name = "total_amount")
    private BigDecimal totalAmount;

    @Column(name = "signature_type")
    private String signatureType;

    @Column(name = "signature_value")
    private String signatureValue;

    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof EInvoiceHead)) {
            return false;
        }
        EInvoiceHead other = (EInvoiceHead) object;
        return !((this.getId() == null && other.getId() != null) || (this.getId() != null && !this.id.equals(other.id)));
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 71 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public String toString() {
        return "com.entity.GeneralJornal[ id=" + getId() + " ]";
    }

    /**
     * @return the branchId
     */
    public Branch getBranchId() {
        return branchId;
    }

    /**
     * @param branchId the branchId to set
     */
    public void setBranchId(Branch branchId) {
        this.branchId = branchId;
    }

    /**
     * @return the issuerId
     */
    public EInvoiceIssuer getIssuerId() {
        return issuerId;
    }

    /**
     * @param issuerId the issuerId to set
     */
    public void setIssuerId(EInvoiceIssuer issuerId) {
        this.issuerId = issuerId;
    }

    /**
     * @return the receiverId
     */
    public InvOrganizationSite getReceiverId() {
        return receiverId;
    }

    /**
     * @param receiverId the receiverId to set
     */
    public void setReceiverId(InvOrganizationSite receiverId) {
        this.receiverId = receiverId;
    }

    /**
     * @return the documentType
     */
    public String getDocumentType() {
        return documentType;
    }

    /**
     * @param documentType the documentType to set
     */
    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    /**
     * @return the documentTypeVersion
     */
    public String getDocumentTypeVersion() {
        return documentTypeVersion;
    }

    /**
     * @param documentTypeVersion the documentTypeVersion to set
     */
    public void setDocumentTypeVersion(String documentTypeVersion) {
        this.documentTypeVersion = documentTypeVersion;
    }

    /**
     * @return the dateTimeIssued
     */
    public Date getDateTimeIssued() {
        return dateTimeIssued;
    }

    /**
     * @param dateTimeIssued the dateTimeIssued to set
     */
    public void setDateTimeIssued(Date dateTimeIssued) {
        this.dateTimeIssued = dateTimeIssued;
    }

    /**
     * @return the taxPayerActivityCode
     */
    public String getTaxPayerActivityCode() {
        return taxPayerActivityCode;
    }

    /**
     * @param taxPayerActivityCode the taxPayerActivityCode to set
     */
    public void setTaxPayerActivityCode(String taxPayerActivityCode) {
        this.taxPayerActivityCode = taxPayerActivityCode;
    }

    /**
     * @return the internalId
     */
    public String getInternalId() {
        return internalId;
    }

    /**
     * @param internalId the internalId to set
     */
    public void setInternalId(String internalId) {
        this.internalId = internalId;
    }

    /**
     * @return the purchaseOrderReference
     */
    public String getPurchaseOrderReference() {
        return purchaseOrderReference;
    }

    /**
     * @param purchaseOrderReference the purchaseOrderReference to set
     */
    public void setPurchaseOrderReference(String purchaseOrderReference) {
        this.purchaseOrderReference = purchaseOrderReference;
    }

    /**
     * @return the purchaseOrderDescription
     */
    public String getPurchaseOrderDescription() {
        return purchaseOrderDescription;
    }

    /**
     * @param purchaseOrderDescription the purchaseOrderDescription to set
     */
    public void setPurchaseOrderDescription(String purchaseOrderDescription) {
        this.purchaseOrderDescription = purchaseOrderDescription;
    }

    /**
     * @return the salesOrderDescription
     */
    public String getSalesOrderDescription() {
        return salesOrderDescription;
    }

    /**
     * @param salesOrderDescription the salesOrderDescription to set
     */
    public void setSalesOrderDescription(String salesOrderDescription) {
        this.salesOrderDescription = salesOrderDescription;
    }

    /**
     * @return the proforma_invoice_number
     */
    public String getProforma_invoice_number() {
        return proforma_invoice_number;
    }

    /**
     * @param proforma_invoice_number the proforma_invoice_number to set
     */
    public void setProforma_invoice_number(String proforma_invoice_number) {
        this.proforma_invoice_number = proforma_invoice_number;
    }

    /**
     * @return the paymentBankName
     */
    public String getPaymentBankName() {
        return paymentBankName;
    }

    /**
     * @param paymentBankName the paymentBankName to set
     */
    public void setPaymentBankName(String paymentBankName) {
        this.paymentBankName = paymentBankName;
    }

    /**
     * @return the paymentBankAddress
     */
    public String getPaymentBankAddress() {
        return paymentBankAddress;
    }

    /**
     * @param paymentBankAddress the paymentBankAddress to set
     */
    public void setPaymentBankAddress(String paymentBankAddress) {
        this.paymentBankAddress = paymentBankAddress;
    }

    /**
     * @return the paymentBankAccountNo
     */
    public String getPaymentBankAccountNo() {
        return paymentBankAccountNo;
    }

    /**
     * @param paymentBankAccountNo the paymentBankAccountNo to set
     */
    public void setPaymentBankAccountNo(String paymentBankAccountNo) {
        this.paymentBankAccountNo = paymentBankAccountNo;
    }

    /**
     * @return the paymentBankAccountBan
     */
    public String getPaymentBankAccountBan() {
        return paymentBankAccountBan;
    }

    /**
     * @param paymentBankAccountBan the paymentBankAccountBan to set
     */
    public void setPaymentBankAccountBan(String paymentBankAccountBan) {
        this.paymentBankAccountBan = paymentBankAccountBan;
    }

    /**
     * @return the paymentSwiftCode
     */
    public String getPaymentSwiftCode() {
        return paymentSwiftCode;
    }

    /**
     * @param paymentSwiftCode the paymentSwiftCode to set
     */
    public void setPaymentSwiftCode(String paymentSwiftCode) {
        this.paymentSwiftCode = paymentSwiftCode;
    }

    /**
     * @return the paymentTerms
     */
    public String getPaymentTerms() {
        return paymentTerms;
    }

    /**
     * @param paymentTerms the paymentTerms to set
     */
    public void setPaymentTerms(String paymentTerms) {
        this.paymentTerms = paymentTerms;
    }

    /**
     * @return the deliveryApproach
     */
    public String getDeliveryApproach() {
        return deliveryApproach;
    }

    /**
     * @param deliveryApproach the deliveryApproach to set
     */
    public void setDeliveryApproach(String deliveryApproach) {
        this.deliveryApproach = deliveryApproach;
    }

    /**
     * @return the deliveryPackaging
     */
    public String getDeliveryPackaging() {
        return deliveryPackaging;
    }

    /**
     * @param deliveryPackaging the deliveryPackaging to set
     */
    public void setDeliveryPackaging(String deliveryPackaging) {
        this.deliveryPackaging = deliveryPackaging;
    }

    /**
     * @return the deliveryDateValidity
     */
    public String getDeliveryDateValidity() {
        return deliveryDateValidity;
    }

    /**
     * @param deliveryDateValidity the deliveryDateValidity to set
     */
    public void setDeliveryDateValidity(String deliveryDateValidity) {
        this.deliveryDateValidity = deliveryDateValidity;
    }

    /**
     * @return the deliveryExportPort
     */
    public String getDeliveryExportPort() {
        return deliveryExportPort;
    }

    /**
     * @param deliveryExportPort the deliveryExportPort to set
     */
    public void setDeliveryExportPort(String deliveryExportPort) {
        this.deliveryExportPort = deliveryExportPort;
    }

    /**
     * @return the deliveryCountryOfOrigin
     */
    public String getDeliveryCountryOfOrigin() {
        return deliveryCountryOfOrigin;
    }

    /**
     * @param deliveryCountryOfOrigin the deliveryCountryOfOrigin to set
     */
    public void setDeliveryCountryOfOrigin(String deliveryCountryOfOrigin) {
        this.deliveryCountryOfOrigin = deliveryCountryOfOrigin;
    }

    /**
     * @return the deliveryGrossWeight
     */
    public String getDeliveryGrossWeight() {
        return deliveryGrossWeight;
    }

    /**
     * @param deliveryGrossWeight the deliveryGrossWeight to set
     */
    public void setDeliveryGrossWeight(String deliveryGrossWeight) {
        this.deliveryGrossWeight = deliveryGrossWeight;
    }

    /**
     * @return the deliveryNetWeight
     */
    public String getDeliveryNetWeight() {
        return deliveryNetWeight;
    }

    /**
     * @param deliveryNetWeight the deliveryNetWeight to set
     */
    public void setDeliveryNetWeight(String deliveryNetWeight) {
        this.deliveryNetWeight = deliveryNetWeight;
    }

    /**
     * @return the deliveryTerms
     */
    public String getDeliveryTerms() {
        return deliveryTerms;
    }

    /**
     * @param deliveryTerms the deliveryTerms to set
     */
    public void setDeliveryTerms(String deliveryTerms) {
        this.deliveryTerms = deliveryTerms;
    }

    /**
     * @return the totalSalesAmount
     */
    public BigDecimal getTotalSalesAmount() {
        return totalSalesAmount;
    }

    /**
     * @param totalSalesAmount the totalSalesAmount to set
     */
    public void setTotalSalesAmount(BigDecimal totalSalesAmount) {
        this.totalSalesAmount = totalSalesAmount;
    }

    /**
     * @return the totalDiscountAmount
     */
    public BigDecimal getTotalDiscountAmount() {
        return totalDiscountAmount;
    }

    /**
     * @param totalDiscountAmount the totalDiscountAmount to set
     */
    public void setTotalDiscountAmount(BigDecimal totalDiscountAmount) {
        this.totalDiscountAmount = totalDiscountAmount;
    }

    /**
     * @return the netAmount
     */
    public BigDecimal getNetAmount() {
        return netAmount;
    }

    /**
     * @param netAmount the netAmount to set
     */
    public void setNetAmount(BigDecimal netAmount) {
        this.netAmount = netAmount;
    }

    /**
     * @return the extraDiscountAmount
     */
    public BigDecimal getExtraDiscountAmount() {
        return extraDiscountAmount;
    }

    /**
     * @param extraDiscountAmount the extraDiscountAmount to set
     */
    public void setExtraDiscountAmount(BigDecimal extraDiscountAmount) {
        this.extraDiscountAmount = extraDiscountAmount;
    }

    /**
     * @return the totalItemsDiscountAmount
     */
    public BigDecimal getTotalItemsDiscountAmount() {
        return totalItemsDiscountAmount;
    }

    /**
     * @param totalItemsDiscountAmount the totalItemsDiscountAmount to set
     */
    public void setTotalItemsDiscountAmount(BigDecimal totalItemsDiscountAmount) {
        this.totalItemsDiscountAmount = totalItemsDiscountAmount;
    }

    /**
     * @return the totalAmount
     */
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    /**
     * @param totalAmount the totalAmount to set
     */
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    /**
     * @return the signatureType
     */
    public String getSignatureType() {
        return signatureType;
    }

    /**
     * @param signatureType the signatureType to set
     */
    public void setSignatureType(String signatureType) {
        this.signatureType = signatureType;
    }

    /**
     * @return the signatureValue
     */
    public String getSignatureValue() {
        return signatureValue;
    }

    /**
     * @param signatureValue the signatureValue to set
     */
    public void setSignatureValue(String signatureValue) {
        this.signatureValue = signatureValue;
    }

   
}
