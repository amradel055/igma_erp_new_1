/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author amr
 */
@Entity
@Table(name = "inv_purchase_invoice")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "InvPurchaseInvoice.findAll", query = "SELECT i FROM InvPurchaseInvoice i"),
    @NamedQuery(name = "InvPurchaseInvoice.findById", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.id = :id"),
    @NamedQuery(name = "InvPurchaseInvoice.findByDate", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.date = :date"),
    @NamedQuery(name = "InvPurchaseInvoice.findByRate", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.rate = :rate"),
    @NamedQuery(name = "InvPurchaseInvoice.findByPaymentType", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.paymentType = :paymentType"),
    @NamedQuery(name = "InvPurchaseInvoice.findByAmountInvSupplier", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.amountInvSupplier = :amountInvSupplier"),
    @NamedQuery(name = "InvPurchaseInvoice.findByDueDate", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.dueDate = :dueDate"),
    @NamedQuery(name = "InvPurchaseInvoice.findBySupplierInvoiceNumber", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.supplierInvoiceNumber = :supplierInvoiceNumber"),
    @NamedQuery(name = "InvPurchaseInvoice.findByDiscount", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.discount = :discount"),
    @NamedQuery(name = "InvPurchaseInvoice.findByDiscountType", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.discountType = :discountType"),
    @NamedQuery(name = "InvPurchaseInvoice.findByPostFlag", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.postFlag = :postFlag"),
    @NamedQuery(name = "InvPurchaseInvoice.findByCreationDate", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.creationDate = :creationDate"),
    @NamedQuery(name = "InvPurchaseInvoice.findByModificationDate", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.modificationDate = :modificationDate"),
    @NamedQuery(name = "InvPurchaseInvoice.findByType", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.type = :type"),
    @NamedQuery(name = "InvPurchaseInvoice.findByRemarks", query = "SELECT i FROM InvPurchaseInvoice i WHERE i.remarks = :remarks"),})
public class InvPurchaseInvoice extends BaseEntity {

    /**
     * @return the paymentType
     */
    public Integer getPaymentType() {
        return paymentType;
    }

    /**
     * @param paymentType the paymentType to set
     */
    public void setPaymentType(Integer paymentType) {
        this.paymentType = paymentType;
    }

    @Basic(optional = false)
    @NotNull
    @Column(name = "date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date date;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "rate")
    private BigDecimal rate;
    @Basic(optional = false)
    @NotNull
    @Column(name = "payment_type")
    private Integer paymentType;
    @Column(name = "status")
    private Integer status;
    @Column(name = "actual_weight")
    private BigDecimal actualWeight;
    @Column(name = "price_kilo")
    private BigDecimal priceKilo;
    @Column(name = "total_actual_weight")
    private BigDecimal totalActualWeight;
    @Column(name = "amount_inv_supplier")
    private BigDecimal amountInvSupplier;
    @Column(name = "due_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dueDate;
    @Size(max = 45)
    @Column(name = "supplier_invoice_number")
    private String supplierInvoiceNumber;
    @Column(name = "discount")
    private BigDecimal discount;
    @Column(name = "discount_type")
    private Integer discountType;
    @Basic(optional = false)
    @NotNull
    @Column(name = "post_flag")
    private Integer postFlag;
    @Column(name = "tax_flag")
    private Boolean taxflag;
    @Column(name = "tax_disc_flag")
    private Boolean taxdiscflag;
    @Column(name = "tax_disc_value")
    private BigDecimal taxdiscvalue;
    @Column(name = "tax_flag_final")
    private Boolean taxFlagFinal;
    @Column(name = "type")
    private Integer type;
    @Size(max = 450)
    @Column(name = "remarks")
    private String remarks;
    @Column(name = "extra_cost")
    private BigDecimal extraCost;
    @Column(name = "pay_cash")
    private BigDecimal payCash;
    @Column(name = "pay_net")
    private BigDecimal payNet;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "invPurchaseInvoiceId")
    private Collection<InvPurchaseInvoiceDetail> invPurchaseInvoiceDetailCollection;
    @OneToMany(mappedBy = "purchaseInvoiceId")
    private Collection<InvReturnPurchase> invReturnPurchaseCollection;
    @OneToMany(mappedBy = "invoiceId")
    private Collection<GlBankTransaction> glBankTransactionCollection;
    @JoinColumn(name = "admin_unit_id", referencedColumnName = "id")
    @ManyToOne
    private GlAdminUnit adminUnitId;
    @JoinColumn(name = "account_id", referencedColumnName = "id")
    @ManyToOne
    private GlAccount accountId;
    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;
    @JoinColumn(name = "cost_center_id", referencedColumnName = "id")
    @ManyToOne
    private CostCenter costCenterId;
    @JoinColumn(name = "currency_id", referencedColumnName = "id")
    @ManyToOne
    private Currency currencyId;
    @JoinColumn(name = "inv_delegator_id", referencedColumnName = "id")
    @ManyToOne
    private InventoryDelegator invDelegatorId;
    @JoinColumn(name = "inv_inventory_id", referencedColumnName = "id")
    @ManyToOne
    private InvInventory invInventoryId;
    @JoinColumn(name = "organization_site_id", referencedColumnName = "id")
    @ManyToOne
    private InvOrganizationSite organizationSiteId;
    @JoinColumn(name = "gl_bank_id", referencedColumnName = "id")
    @ManyToOne
    private GlBank glBankId;
    @JoinColumn(name = "document_type_id", referencedColumnName = "id")
    @ManyToOne
    private Symbol documentTypeId;
    @JoinColumn(name = "general_journal_id", referencedColumnName = "id")
    @ManyToOne
    private GeneralJournal generalJournalId;
    @Column(name = "supplier_invoice_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date supplierInvoiceDate;

    @Column(name = "serial")
    private Integer serial;

    @Column(name = "serial_tax")
    private Integer serialTax;

    @JoinColumn(name = "inv_purchase_order_id", referencedColumnName = "id")
    @ManyToOne
    private InvPurchaseOrder invPurchaseOrderId;
    @JoinColumn(name = "inv_adding_order_id", referencedColumnName = "id")
    @ManyToOne
    private InvAddingorder invAddingOrderId;
    @JoinColumn(name = "parent", referencedColumnName = "id")
    @ManyToOne
    private InvPurchaseInvoice parent;
    @JoinColumn(name = "inv_qotation_id", referencedColumnName = "id")
    @ManyToOne
    private InvQotation invQotationId;
    @Column(name = "type_rest")
    private Integer typeRest;
    @Column(name = "table_number")
    private Integer tableNumber;
    @Column(name = "close_table")
    private Integer closeTable;
    @Column(name = "revision")
    private Integer revision;
    @Column(name = "type_activity")
    private Integer typeActivity;
    @Column(name = "look")
    private Integer look;
    @Column(name = "is_done")
    private Integer isDone;
    @Column(name = "total_nolon")
    private BigDecimal totalNolon;

    @Column(name = "delivery_place")
    private Integer deliveryPlace;
    @Column(name = "delivery_inf_id")
    private Integer deliveryInfId;
    @Column(name = "head_packup_id")
    private Integer headPackupId;
    @Column(name = "is_cloud")
    private Integer isCloud;
    @Column(name = "type_save")
    private Integer typeSave;

    @Column(name = "offer_id")
    private Integer offerId;
    @Column(name = "tax")
    private BigDecimal tax;

    @Column(name = "move_customer_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date moveCustomerDate;

    @Column(name = "finish_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date finishDate;

    @Column(name = "move_delivery_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date moveDeliveryDate;

    @Column(name = "is_open")
    private Integer isOpen;

    @Column(name = "packing_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date packingDate;

    @Column(name = "packing_by")
    private Integer packingBy;

    @Column(name = "delivery_by")
    private Integer deliveryBy;

    @Column(name = "is_cloud_packing")
    private Integer isCloudPacking;

    @Column(name = "delivery_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date deliveryDate;

    @Column(name = "is_cloud_delivery_end")
    private Integer isCloudDeliveryEnd;
    
    @Column(name = "is_cloud_delivery")
    private Integer isCloudDelivery;

    @Column(name = "delivery_end")
    @Temporal(TemporalType.TIMESTAMP)
    private Date deliveryEnd;

    @Transient
    private Integer transactionId;

    public InvPurchaseInvoice() {
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public BigDecimal getRate() {
        if (rate == null) {
            rate = BigDecimal.ONE;
        }
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public BigDecimal getAmountInvSupplier() {
        return amountInvSupplier;
    }

    public void setAmountInvSupplier(BigDecimal amountInvSupplier) {
        this.amountInvSupplier = amountInvSupplier;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public String getSupplierInvoiceNumber() {
        return supplierInvoiceNumber;
    }

    public void setSupplierInvoiceNumber(String supplierInvoiceNumber) {
        this.supplierInvoiceNumber = supplierInvoiceNumber;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public Integer getDiscountType() {
        return discountType;
    }

    public void setDiscountType(Integer discountType) {
        this.discountType = discountType;
    }

    public Integer getPostFlag() {
        return postFlag;
    }

    public void setPostFlag(Integer postFlag) {
        this.postFlag = postFlag;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    @XmlTransient
    public Collection<InvPurchaseInvoiceDetail> getInvPurchaseInvoiceDetailCollection() {
        return invPurchaseInvoiceDetailCollection;
    }

    public void setInvPurchaseInvoiceDetailCollection(Collection<InvPurchaseInvoiceDetail> invPurchaseInvoiceDetailCollection) {
        this.invPurchaseInvoiceDetailCollection = invPurchaseInvoiceDetailCollection;
    }

    @XmlTransient
    public Collection<InvReturnPurchase> getInvReturnPurchaseCollection() {
        return invReturnPurchaseCollection;
    }

    public void setInvReturnPurchaseCollection(Collection<InvReturnPurchase> invReturnPurchaseCollection) {
        this.invReturnPurchaseCollection = invReturnPurchaseCollection;
    }

    @XmlTransient
    public Collection<GlBankTransaction> getGlBankTransactionCollection() {
        return glBankTransactionCollection;
    }

    public void setGlBankTransactionCollection(Collection<GlBankTransaction> glBankTransactionCollection) {
        this.glBankTransactionCollection = glBankTransactionCollection;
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

    public Currency getCurrencyId() {
        return currencyId;
    }

    public void setCurrencyId(Currency currencyId) {
        this.currencyId = currencyId;
    }

    public InventoryDelegator getInvDelegatorId() {
        return invDelegatorId;
    }

    public void setInvDelegatorId(InventoryDelegator invDelegatorId) {
        this.invDelegatorId = invDelegatorId;
    }

    public InvInventory getInvInventoryId() {
        return invInventoryId;
    }

    public void setInvInventoryId(InvInventory invInventoryId) {
        this.invInventoryId = invInventoryId;
    }

    public InvOrganizationSite getOrganizationSiteId() {
        return organizationSiteId;
    }

    public void setOrganizationSiteId(InvOrganizationSite organizationSiteId) {
        this.organizationSiteId = organizationSiteId;
    }

    public GlBank getGlBankId() {
        return glBankId;
    }

    public void setGlBankId(GlBank glBankId) {
        this.glBankId = glBankId;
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
        if (!(object instanceof InvPurchaseInvoice)) {
            return false;
        }
        InvPurchaseInvoice other = (InvPurchaseInvoice) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {

        return serial != null ? serial.toString() : "";
    }

    /**
     * @return the extraCost
     */
    public BigDecimal getExtraCost() {
        return extraCost;
    }

    /**
     * @param extraCost the extraCost to set
     */
    public void setExtraCost(BigDecimal extraCost) {
        this.extraCost = extraCost;
    }

    public Symbol getDocumentTypeId() {
        return documentTypeId;
    }

    public void setDocumentTypeId(Symbol documentTypeId) {
        this.documentTypeId = documentTypeId;
    }

    public Integer getSerial() {
        return serial;
    }

    public void setSerial(Integer serial) {
        this.serial = serial;
    }

    public Boolean getTaxflag() {
        return taxflag;
    }

    public void setTaxflag(Boolean taxflag) {
        this.taxflag = taxflag;
    }

    public Date getSupplierInvoiceDate() {
        return supplierInvoiceDate;
    }

    public void setSupplierInvoiceDate(Date supplierInvoiceDate) {
        this.supplierInvoiceDate = supplierInvoiceDate;
    }

    /**
     * @return the serialTax
     */
    public Integer getSerialTax() {
        return serialTax;
    }

    /**
     * @param serialTax the serialTax to set
     */
    public void setSerialTax(Integer serialTax) {
        this.serialTax = serialTax;
    }

    /**
     * @return the taxFlagFinal
     */
    public Boolean getTaxFlagFinal() {
        return taxFlagFinal;
    }

    /**
     * @param taxFlagFinal the taxFlagFinal to set
     */
    public void setTaxFlagFinal(Boolean taxFlagFinal) {
        this.taxFlagFinal = taxFlagFinal;
    }

    /**
     * @return the status
     */
    public Integer getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(Integer status) {
        this.status = status;
    }

    /**
     * @return the actualWeight
     */
    public BigDecimal getActualWeight() {
        return actualWeight;
    }

    /**
     * @param actualWeight the actualWeight to set
     */
    public void setActualWeight(BigDecimal actualWeight) {
        this.actualWeight = actualWeight;
    }

    /**
     * @return the priceKilo
     */
    public BigDecimal getPriceKilo() {
        return priceKilo;
    }

    /**
     * @param priceKilo the priceKilo to set
     */
    public void setPriceKilo(BigDecimal priceKilo) {
        this.priceKilo = priceKilo;
    }

    /**
     * @return the totalActualWeight
     */
    public BigDecimal getTotalActualWeight() {
        return totalActualWeight;
    }

    /**
     * @param totalActualWeight the totalActualWeight to set
     */
    public void setTotalActualWeight(BigDecimal totalActualWeight) {
        this.totalActualWeight = totalActualWeight;
    }

    /**
     * @return the generalJournalId
     */
    public GeneralJournal getGeneralJournalId() {
        return generalJournalId;
    }

    /**
     * @param generalJournalId the generalJournalId to set
     */
    public void setGeneralJournalId(GeneralJournal generalJournalId) {
        this.generalJournalId = generalJournalId;
    }

    /**
     * @return the taxdiscflag
     */
    public Boolean getTaxdiscflag() {
        return taxdiscflag;
    }

    /**
     * @param taxdiscflag the taxdiscflag to set
     */
    public void setTaxdiscflag(Boolean taxdiscflag) {
        this.taxdiscflag = taxdiscflag;
    }

    /**
     * @return the taxdiscvalue
     */
    public BigDecimal getTaxdiscvalue() {
        return taxdiscvalue;
    }

    /**
     * @param taxdiscvalue the taxdiscvalue to set
     */
    public void setTaxdiscvalue(BigDecimal taxdiscvalue) {
        this.taxdiscvalue = taxdiscvalue;
    }

    /**
     * @return the invPurchaseOrderId
     */
    public InvPurchaseOrder getInvPurchaseOrderId() {
        return invPurchaseOrderId;
    }

    /**
     * @param invPurchaseOrderId the invPurchaseOrderId to set
     */
    public void setInvPurchaseOrderId(InvPurchaseOrder invPurchaseOrderId) {
        this.invPurchaseOrderId = invPurchaseOrderId;
    }

    /**
     * @return the invAddingOrderId
     */
    public InvAddingorder getInvAddingOrderId() {
        return invAddingOrderId;
    }

    /**
     * @param invAddingOrderId the invAddingOrderId to set
     */
    public void setInvAddingOrderId(InvAddingorder invAddingOrderId) {
        this.invAddingOrderId = invAddingOrderId;
    }

    /**
     * @return the parent
     */
    public InvPurchaseInvoice getParent() {
        return parent;
    }

    /**
     * @param parent the parent to set
     */
    public void setParent(InvPurchaseInvoice parent) {
        this.parent = parent;
    }

    /**
     * @return the invQotationId
     */
    public InvQotation getInvQotationId() {
        return invQotationId;
    }

    /**
     * @param invQotationId the invQotationId to set
     */
    public void setInvQotationId(InvQotation invQotationId) {
        this.invQotationId = invQotationId;
    }

    /**
     * @return the payCash
     */
    public BigDecimal getPayCash() {
        if (payCash == null) {
            payCash = BigDecimal.ZERO;
        }
        return payCash;
    }

    /**
     * @param payCash the payCash to set
     */
    public void setPayCash(BigDecimal payCash) {
        this.payCash = payCash;
    }

    /**
     * @return the payNet
     */
    public BigDecimal getPayNet() {
        if (payNet == null) {
            payNet = BigDecimal.ZERO;
        }
        return payNet;
    }

    /**
     * @param payNet the payNet to set
     */
    public void setPayNet(BigDecimal payNet) {
        this.payNet = payNet;
    }

    /**
     * @return the typeRest
     */
    public Integer getTypeRest() {
        return typeRest;
    }

    /**
     * @param typeRest the typeRest to set
     */
    public void setTypeRest(Integer typeRest) {
        this.typeRest = typeRest;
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
     * @return the closeTable
     */
    public Integer getCloseTable() {
        return closeTable;
    }

    /**
     * @param closeTable the closeTable to set
     */
    public void setCloseTable(Integer closeTable) {
        this.closeTable = closeTable;
    }

    /**
     * @return the revision
     */
    public Integer getRevision() {
        return revision;
    }

    /**
     * @param revision the revision to set
     */
    public void setRevision(Integer revision) {
        this.revision = revision;
    }

    /**
     * @return the typeActivity
     */
    public Integer getTypeActivity() {
        return typeActivity;
    }

    /**
     * @param typeActivity the typeActivity to set
     */
    public void setTypeActivity(Integer typeActivity) {
        this.typeActivity = typeActivity;
    }

    /**
     * @return the look
     */
    public Integer getLook() {
        return look;
    }

    /**
     * @param look the look to set
     */
    public void setLook(Integer look) {
        this.look = look;
    }

    /**
     * @return the isDone
     */
    public Integer getIsDone() {
        return isDone;
    }

    /**
     * @param isDone the isDone to set
     */
    public void setIsDone(Integer isDone) {
        this.isDone = isDone;
    }

    /**
     * @return the totalNolon
     */
    public BigDecimal getTotalNolon() {
        return totalNolon;
    }

    /**
     * @param totalNolon the totalNolon to set
     */
    public void setTotalNolon(BigDecimal totalNolon) {
        this.totalNolon = totalNolon;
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
     * @return the headPackupId
     */
    public Integer getHeadPackupId() {
        return headPackupId;
    }

    /**
     * @param headPackupId the headPackupId to set
     */
    public void setHeadPackupId(Integer headPackupId) {
        this.headPackupId = headPackupId;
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
     * @return the moveCustomerDate
     */
    public Date getMoveCustomerDate() {
        return moveCustomerDate;
    }

    /**
     * @param moveCustomerDate the moveCustomerDate to set
     */
    public void setMoveCustomerDate(Date moveCustomerDate) {
        this.moveCustomerDate = moveCustomerDate;
    }

    /**
     * @return the finishDate
     */
    public Date getFinishDate() {
        return finishDate;
    }

    /**
     * @param finishDate the finishDate to set
     */
    public void setFinishDate(Date finishDate) {
        this.finishDate = finishDate;
    }

    /**
     * @return the moveDeliveryDate
     */
    public Date getMoveDeliveryDate() {
        return moveDeliveryDate;
    }

    /**
     * @param moveDeliveryDate the moveDeliveryDate to set
     */
    public void setMoveDeliveryDate(Date moveDeliveryDate) {
        this.moveDeliveryDate = moveDeliveryDate;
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

    /**
     * @return the deliveryDate
     */
    public Date getDeliveryDate() {
        return deliveryDate;
    }

    /**
     * @param deliveryDate the deliveryDate to set
     */
    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    /**
     * @return the isCloudDeliveryEnd
     */
    public Integer getIsCloudDeliveryEnd() {
        return isCloudDeliveryEnd;
    }

    /**
     * @param isCloudDeliveryEnd the isCloudDeliveryEnd to set
     */
    public void setIsCloudDeliveryEnd(Integer isCloudDeliveryEnd) {
        this.isCloudDeliveryEnd = isCloudDeliveryEnd;
    }

    /**
     * @return the deliveryEnd
     */
    public Date getDeliveryEnd() {
        return deliveryEnd;
    }

    /**
     * @param deliveryEnd the deliveryEnd to set
     */
    public void setDeliveryEnd(Date deliveryEnd) {
        this.deliveryEnd = deliveryEnd;
    }

    /**
     * @return the transactionId
     */
    public Integer getTransactionId() {
        return transactionId;
    }

    /**
     * @param transactionId the transactionId to set
     */
    public void setTransactionId(Integer transactionId) {
        this.transactionId = transactionId;
    }

    /**
     * @return the isCloudDelivery
     */
    public Integer getIsCloudDelivery() {
        return isCloudDelivery;
    }

    /**
     * @param isCloudDelivery the isCloudDelivery to set
     */
    public void setIsCloudDelivery(Integer isCloudDelivery) {
        this.isCloudDelivery = isCloudDelivery;
    }

}
