/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.api.dto.BackingAPiDTO;
import com.isag.api.dto.DistributionApiData;
import com.isag.api.dto.DistributionApiSearch;
import com.isag.api.dto.RestUpdateDateDTO;
import com.igma.reports.searchBean.SubAccountSummarySearchBean;
import com.isag.bussinessservice.global.InvPurchaseReturnSave;
import com.isag.core.UserDataDTO;
import com.isag.define.ScreenNameClassEnum;
import com.isag.dto.InvInvoiceDTO;
import com.isag.dto.ResponseApi;
import com.isag.dto.Sales;
import com.isag.entity.InvPurchaseInvoice;
import com.isag.entity.InvPurchaseInvoiceDetail;
import com.isag.entity.InventorySetup;
import com.isag.entity.IsagUser;
import com.isag.views.SupplierAccountViewBean;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;

/**
 *
 * @author WIN7
 */
@Remote
public interface InvPurchaseInvoiceService_1 {

    public InvPurchaseReturnSave addInvPurchaseInvoice(InvPurchaseInvoice invPurchaseInvoice,
            List<InvPurchaseInvoiceDetail> invPurchaseInvoiceDetailList,
            List<InvPurchaseInvoiceDetail> invPurchaseInvoiceDetailListDeleted,
            List<Integer> updatedPurchaseOrAddingOrderList, Integer purchaseOrAddingOrder, StringBuilder headIdList, Integer isPurchaseOrSales);

    public void addInvPurchaseInvoiceTest(InvPurchaseInvoice invPurchaseInvoice);

    public void deleteInvPurchaseInvoice(InvPurchaseInvoice invPurchaseInvoice, Integer isPurchaseOrSales);

    public List<InvPurchaseInvoice> getALLInvPurchaseInvoiceByCompanyId(Integer companyId);

    public List<InvPurchaseInvoice> getALLInvPurchaseInvoiceByBranchId(Integer branchId);

    public List<InvPurchaseInvoice> getALLInvPurchaseInvoicePostFlagedByBranchId(Integer branchId, Boolean type);

    public List<InvPurchaseInvoice> getALLSalesInvoiceByBranchId(Integer branchId);

    public List<InvPurchaseInvoice> getALLSalesInvoiceByBranchIdWithStatus(Integer branchId);

    public List<InvPurchaseInvoice> getALLSalesInvoiceByBranchIdWithStatusPer(Integer branchId);

    public InvInvoiceDTO getInvPurchaseInvoiceDTOBySupplierInvoiceNumber(InvInvoiceDTO invInvoiceDTO, Integer branchId);

    public List<InvPurchaseInvoice> getALLInvPurchaseInvoicePostFlagedByBranchIdPer(Integer branchId, Boolean type);

    public InvInvoiceDTO findInvPurchaseInvoiceById(InvInvoiceDTO invPurchaseInvoiceDto, IsagUser isagUser);

    public InvInvoiceDTO findInvPurchaseInvoiceByTableId(InvInvoiceDTO invPurchaseInvoiceDto, Integer branchId);

    public InvInvoiceDTO findInvPurchaseInvoiceBySerial(InvInvoiceDTO invInvoiceDTO, Integer branchId);

    public InvPurchaseInvoice updateInvPurchaseInvoice(InvPurchaseInvoice invPurchaseInvoice);

    public String updateFinalQuantityAndStatusDetailAndSaveDetail(List<InvPurchaseInvoiceDetail> invPurchaseInvoiceDetailsUpdatedList, Integer isPurchaseOrSales, InvPurchaseInvoice invPurchaseInvoice);

    public Integer getMaxSerialForInvoiceDetail(InvPurchaseInvoice invPurchaseInvoiceId);

    public Integer getMaxSerialTaxForInvoice(Integer branchId, Integer inventoryId, Integer type, Boolean taxFalgFinal);

    public void findmofakroun();

    public void reCalcCostAvarage(Integer branchId);

    public BigDecimal findQuantityItemByDate(InvPurchaseInvoice invPurchaseInvoice, InvPurchaseInvoiceDetail invPurchaseInvoiceDetail);

    public void saveDetail(InvPurchaseInvoiceDetail invPurchaseInvoiceDetail, InvPurchaseInvoice invPurchaseInvoice,
            Integer isPurchaseOrSales, BigDecimal quantityItemsStoreByDate, InventorySetup invSetup);

//    public BigDecimal findCostAvarageForItemByDate(Integer inventoryId, Integer branchId, Integer itemId, Date date);
    public InvInvoiceDTO updateRate(InvInvoiceDTO invPurchaseInvoiceDTO);

    public String validateloginDistributedScreens(UserDataDTO userDataDTO, ScreenNameClassEnum screenNameClassEnum);

    public InvInvoiceDTO putCurrency(InvInvoiceDTO invPurchaseInvoiceDTO);

    public InvInvoiceDTO save(InvInvoiceDTO invPurchaseInvoiceDTO, IsagUser isagUser, Boolean isRecipe);

    public InvInvoiceDTO convertInvPurchaseInvoiceToPurchaseInvoice(InvInvoiceDTO invPurchaseInvoiceDTO, Integer type);

    public Long getTotalRegistors(Integer type, Integer inventoryId, Integer branchId, Map<String, Object> filters);

    public List<InvInvoiceDTO> getALLInvPurchaseInvoiceDTOByTypeAndBranchId(Integer type, Integer inventoryId, int first, int pageSize, String sortField, Boolean asc, Integer branchId, Map<String, Object> filters);

    public void deleteInvPurchaseInvoiceDTO(InvInvoiceDTO invPurchaseInvoice, Integer isPurchaseOrSales);

    public void deleteInvPurchaseInvoiceDTO(Integer invoiceId);

    public InvInvoiceDTO returnInvInvoiceSummarySumation(InvPurchaseInvoice entity, BigDecimal sumDetailNet);

    public BigDecimal netPay(SubAccountSummarySearchBean cashAccountSettlementSearchBean, Integer bankId);

    public BigDecimal returnInvInvoiceSummarySummationDuration(Integer BranchId, Integer type, Date dateFrom, Date dateTo);

    public void updatelookAndIsDone(SupplierAccountViewBean supplierAccountViewBean);

    public void updatelookAndIsDone(List<SupplierAccountViewBean> supplierAccountViewBeanList);

    public DistributionApiData distributionApiData(DistributionApiSearch distributionApiSearch);

    public Integer findInvPurchaseInvoiceBySerialNew(Integer serial, Integer branchId, Integer type);

    public void updateDetailInvoiceValues(Integer invPurchaseInvoiceId);

    public ResponseApi SaveApi(Sales sales);

    public List<Sales> getALLInvPurchaseInvoiceDTOBYCustomerForWebSite(Integer type, Integer branchId);

    public List<Sales> getALLResdItemBYMobilAndTypeForCustomer(Integer type, String mobile);

    public List<Sales> getLocalSavedSalesByBranch(Integer branchId);

    public List<Integer> saveLocalList(List<Sales> salesList);

    public Boolean updateLocalList(List<Integer> salesList);

    public List<Sales> getALLSalesWheredeliveryId(Integer branchId);

    public List<Sales> getDistrributedSalesWheredeliveryIdNotNull(Integer branchId);

    public Sales deliveryGoSalesById(Integer id, Integer deliveryId);

    public Sales customerGoSalesById(Integer id, Integer deliveryId);

    public Sales goDistribution(Integer id);

    public Sales deliveryFinishSalesById(Integer id);

    public List<Sales> getALLSalesByFinishDate(Integer branchId);

    public List<Sales> getALLSalesByCustomerId(Integer customerId);

    public Sales getSalesById(Integer id);

    public List<Sales> getALLSalesForDeliveryafterFinish(Integer branchId, Integer deliveryId);

    public List<Sales> getALLSalesForDeliveryBeforFinish(Integer branchId, Integer deliveryId);

    public Integer getALLOrders(Integer branchId);

    public Integer getALLOrdersUnderPrepare(Integer branchId);

    public Integer getOrdersDelivered(Integer branchId);

    public Integer getALLOrdersInDelivery(Integer branchId);

    public Integer getALLLateOrders(Integer branchId);

    public List<Sales> getMostBuyingClients(Integer branchId);

    public ResponseApi SaveApiCustomer(Sales sales);

    public List<Sales> getUnfinishedBranchOrderList(Integer branchId);

    public Sales updateFinishedInvoice(Integer invoiceId);

    public List<InvInvoiceDTO> FindCustomerInvoices(Integer customerId, Integer type);

    public Sales closeOrder(Integer id);

    public Sales getOrderForTable(Integer branchId, Integer tableNumber);

    public List<RestUpdateDateDTO> getALLResSalesDetailIsPackingButNotCload(Integer branchId);

    public String updatePackingCload(List<RestUpdateDateDTO> list);

    public String updatePackingLocal(List<RestUpdateDateDTO> listId);

    public List<RestUpdateDateDTO> getALLResSalesDetailIsDeliveryButNotCload(Integer branchId);

    public String updateDeliveryCload(List<RestUpdateDateDTO> list);

    public String updateDeliveryLocal(List<RestUpdateDateDTO> listId);

    public List<RestUpdateDateDTO> getALLResSalesDetailIsDeliveryENDButNotCload(Integer branchId);

    public String updateDeliveryENDCload(List<RestUpdateDateDTO> list);

    public String updateDeliveryENDLocal(List<RestUpdateDateDTO> listId);

    public List<Sales> openSalesDaily(List<Integer> bankIdList);

    public List<BackingAPiDTO> getAllBackingOrders(Integer branchId);

    public List<Sales> getALLSalesWheredeliveryIdNew(Integer branchId);

    public void deliveryGoSalesByIdNew(Integer id, Integer deliveryId);

    public List<Sales> openDeliveryOrder(Integer deliveryId);

    public void saveDeliveryEnd(Integer id);

    public List<Sales> getALLSalesForDeliveryId(Integer branchId, Integer deliveryId);

    public void updateDeliveryOrder(Integer id, Integer deliveryId);

    public List<Sales> getALLLateOrdersDelivery(Integer branchId);

    public List<Sales> getALLLateOrdersPacking(Integer branchId);

    public Sales updateDeliveryEnd(Integer id);

    public List<Sales> getALLDeliveryNotEnd(Integer branchId, Integer deliveryId);

    public List<Sales> getALLDeliveryEnd(Integer branchId, Integer deliveryId, Date dateFrom, Date dateTo);

    public List<Sales> getALLSalesByFinishDateList(Integer branchId);
    
    public void updatePackingOrder(Integer id, Integer packingId)  ;

    public InvInvoiceDTO findBySerialAndInventory(String serialNumber, Integer inventoryId);

}
