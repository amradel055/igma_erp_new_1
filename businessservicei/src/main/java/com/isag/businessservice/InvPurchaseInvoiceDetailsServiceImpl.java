/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.api.dto.GeneralDataMobileAPI;
import com.isag.api.dto.RestUpdateDateDTO;
import com.isag.bussinessservice.global.GlobalInventoryService;
import com.isag.core.GenericDAO;
import com.isag.core.storedProcedureParameter;
import com.isag.define.ScreenNameClassEnum;
import com.isag.dto.InvInvoiceDTO;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvItemDTO;
import com.isag.dto.SalesDetail;
import com.isag.dto.VariationDTO;
import com.isag.entity.GlYear;
import com.isag.entity.InvInventory;
import com.isag.entity.InvItem;
import com.isag.entity.InvPurchaseInvoice;
import com.isag.entity.InvPurchaseInvoiceDetail;
import com.isag.entity.InvPurchaseRecipeDetail;
import com.isag.entity.InvTransferDetail;
import com.isag.entity.InventorySetup;
import com.isag.entity.IsagUser;
import com.isag.entity.ItemSummition;
import com.isag.entity.Recipe;
import com.isag.entity.Symbol;
import com.isag.entity.VariationProduct;
import com.isag.views.ItemsBarcodesDetailsView;
import com.isag.procedure.TempInvPurchaseInvoiceNotLoadedYet;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

/**
 *
 * @author WIN7
 */
@Stateless
public class InvPurchaseInvoiceDetailsServiceImpl implements InvPurchaseInvoiceDetailsService {
    
    @EJB
    private GenericDAO dao;
    @EJB
    private GlobalInventoryService globalInventoryService;
    @EJB
    private InventorySetupService inventorySetupService;
    @EJB
    InvPurchaseInvoiceService invPurchaseInvoiceService;
    @EJB
    ItemsBarcodesDetailsViewService itemsBarcodesDetailsViewService;
    @EJB
    InvGlobalService invGlobalService;
    @EJB
    private InvItemService invItemService;
    @EJB
    private QuantityItemsStoreByDateService quantityItemsStoreByDateService;
    @EJB
    GenericService genericService;
    @EJB
    AddtionsService addtionsService;
    @EJB
    VariationProductService variationProductService;
    @EJB
    InvPurchaseInvoiceDetailsService invPurchaseInvoiceDetailsService;
    @EJB
    RecipeService recipeService;
    
    @Override
    public List<InvPurchaseInvoiceDetail> getAllInvPurchaseInvoiceDetailByBranchId(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<InvPurchaseInvoiceDetail> detailses = dao.findListByQuery("SELECT e FROM InvPurchaseInvoiceDetail e WHERE e.branchId.id = :branchId", params);
        return detailses;
    }
    
    @Override
    public void reCalcCostAvarage(Integer branchId) {
        invItemService.getInvItemListByBranchId(branchId);
        InventorySetup invSetup = inventorySetupService.getInventoryByBranchId(branchId);
        List<InvPurchaseInvoiceDetail> invPurchaseInvoiceDetailList = getAllInvPurchaseInvoiceDetailByBranchId(branchId);
        for (InvPurchaseInvoiceDetail detail : invPurchaseInvoiceDetailList) {
            BigDecimal quantityItemsStoreByDate = invPurchaseInvoiceService.findQuantityItemByDateWithOutInventory(detail.getInvPurchaseInvoiceId(), invSetup.getSellBuy(), detail);
            invPurchaseInvoiceService.saveDetail(detail, detail.getInvPurchaseInvoiceId(), detail.getInvPurchaseInvoiceId().getType(), quantityItemsStoreByDate, invSetup);
            System.out.println("item_id -> " + detail.getItemId().getId() + " ; Item_Name -> " + detail.getItemId().getName() + " ; Qty -> " + quantityItemsStoreByDate + "");
        }
    }
    
    @Override
    public List<InvPurchaseInvoiceDetail> getAllInvPurchaseInvoiceDetailByBranchIdByDate(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<InvPurchaseInvoiceDetail> detailses = dao.findListByQuery("SELECT e FROM InvPurchaseInvoiceDetail e WHERE e.branchId.id = :branchId order e.invPurchaseInvoiceId.date ", params);
        return detailses;
    }
    
    @Override
    public void addInvPurchaseInvoiceDetails(InvPurchaseInvoiceDetail invPurchaseInvoiceDetail) {
        dao.saveEntity(invPurchaseInvoiceDetail);
    }
    
    @Override
    public void deleteInvPurchaseInvoiceDetails(InvPurchaseInvoiceDetail invPurchaseInvoiceDetail) {
        dao.deleteEntity(invPurchaseInvoiceDetail);
    }
    
    @Override
    public InvPurchaseInvoiceDetail updateInvPurchaseInvoiceDetails(InvPurchaseInvoiceDetail invPurchaseInvoiceDetail) {
        return dao.updateEntity(invPurchaseInvoiceDetail);
    }
    
    @Override
    public List<InvPurchaseInvoiceDetail> getAllInvPurchaseInvoiceDetailsByInvPurchaseInvoiceId(Integer invPurchaseInvoiceId) {
        Map<String, Object> params = new HashMap<>();
        params.put("invPurchaseInvoiceId", invPurchaseInvoiceId);
        List<InvPurchaseInvoiceDetail> details = dao.findListByQuery("SELECT e FROM InvPurchaseInvoiceDetail e WHERE e.invPurchaseInvoiceId.id = :invPurchaseInvoiceId", params);
        return details;
    }
    
    @Override
    public List<InvPurchaseInvoiceDetail> getAllInvPurchaseInvoiceDetailsByInvPurchaseInvoiceIdWithStatus(Integer invPurchaseInvoiceId) {
        Map<String, Object> params = new HashMap<>();
        params.put("invPurchaseInvoiceId", invPurchaseInvoiceId);
        List<InvPurchaseInvoiceDetail> details = dao.findListByQuery("SELECT e FROM InvPurchaseInvoiceDetail e WHERE e.invPurchaseInvoiceId.id = :invPurchaseInvoiceId AND (e.status != 2 OR e.status is null)", params);
        return details;
    }
    
    @Override
    public InvPurchaseInvoiceDetail findInvPurchaseInvoiceDetailsById(Integer invPurchaseInvoiceDetailsId) {
        return dao.findEntityById(InvPurchaseInvoiceDetail.class, invPurchaseInvoiceDetailsId);
    }
    
    @Override
    public BigDecimal getLastCostItem(Integer itemId, GlYear glYear, Integer branchId) {
        List<BigDecimal> purchaseInvoiceDetails = new ArrayList<>();
        Map<String, Object> params = new HashMap();
        params.put("itemId", itemId);
        params.put("branchId", branchId);
        params.put("dateFrom", glYear.getDateFrom());
        params.put("dateTo", glYear.getDateTo());
        purchaseInvoiceDetails = dao.findListByQuery("SELECT d.price FROM InvPurchaseOrder ipo Left join InvPurchaseOrderDetail d  WHERE ipo.branchId.id = :branchId AND d.itemId.id = :itemId AND ipo.date >= :dateFrom AND ipo.date <= :dateTo order by ipo.date desc", params);
        if (purchaseInvoiceDetails != null && !purchaseInvoiceDetails.isEmpty()) {
            return purchaseInvoiceDetails.get(0);
        }
        
        return BigDecimal.ZERO;
    }
    
    @Override
    public void updateCostAvarage(Integer branchId) {
        List<InvPurchaseInvoiceDetail> purchaseInvoiceDetails = new ArrayList<>();
        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        params.put("type", true);
        
        purchaseInvoiceDetails = dao.findListByQuery("SELECT ipid FROM InvPurchaseInvoiceDetail ipid Left join InvPurchaseInvoice ipi  WHERE ipi.branchId.id = :branchId AND ipi.id = ipid.invPurchaseInvoiceId.id AND ipi.type = :type", params);
        
        for (InvPurchaseInvoiceDetail detail : purchaseInvoiceDetails) {
            if (detail.getItemId() != null) {
                List<BigDecimal> costAvarage = dao.executeNativeQuery("select avarage_cost from update_cost_avarage  where item_id = " + detail.getItemId().getId());
                if (costAvarage != null && !costAvarage.isEmpty()) {
                    detail.setCostAvarage(costAvarage.get(0));
                    dao.updateEntity(detail);
                }
                
            }
        }
        
    }
    
    private void invPurchaseInvoiceNotLoadedYetProcedure(Integer inv_purchase_order_id1, Integer type1) {
        List<storedProcedureParameter> procedureParameter = new ArrayList<>();
        procedureParameter.add(new storedProcedureParameter("inv_purchase_invoice_id1", Integer.class, 'i'));
        procedureParameter.add(new storedProcedureParameter("type1", Integer.class, 'i'));
        Map<String, Object> params2 = new HashMap<>();
        params2.put("inv_purchase_invoice_id1", inv_purchase_order_id1);
        params2.put("type1", type1);
        dao.StoredProcedure("inv_purchase_invoice_not_loaded_yet_procedure", procedureParameter, params2);
    }
    
    @Override
    public List<InvDetailDTO> getAllInvPurchaseInvoiceDetailsByInvPurchaseInvoiceIdDTO(InvInvoiceDTO dto) {
        List<InvDetailDTO> invDetailDTOList = null;
        if (dto.getNeedLoadedSerial() != null && dto.getNeedLoadedSerial() != 0) {
            if (ScreenNameClassEnum.INVRETURNPURCHASEFORM.equals(dto.getScreenName())) {
                invPurchaseInvoiceNotLoadedYetProcedure(dto.getId(), 2);
            } else if (ScreenNameClassEnum.INVRETURNSALESFORM.equals(dto.getScreenName())
                    || ScreenNameClassEnum.INVPERMISSIONORDERFORM.equals(dto.getScreenName())) {
                invPurchaseInvoiceNotLoadedYetProcedure(dto.getId(), 3);
            }
            
            List<TempInvPurchaseInvoiceNotLoadedYet> list = dao.findListByQuery("SELECT t FROM TempInvPurchaseInvoiceNotLoadedYet t");
            invDetailDTOList = returnListDTO(list, dto);
        } else {
            invDetailDTOList = getAllInvPurchaseInvoiceDetailList(dto);
        }
        
        return invDetailDTOList;
    }
    
    @Override
    public List<InvDetailDTO> getAllInvPurchaseInvoiceDetailList(InvInvoiceDTO dto) {
        List<InvPurchaseInvoiceDetail> details;
        List<InvDetailDTO> invDetailDTOList;
        Map<String, Object> params = new HashMap<>();
        params.put("invPurchaseInvoiceId", dto.getId());
        details = dao.findListByQuery("SELECT e FROM InvPurchaseInvoiceDetail e WHERE e.invPurchaseInvoiceId.id = :invPurchaseInvoiceId", params);
        invDetailDTOList = returnListDTO(details, dto);
        return invDetailDTOList;
    }
    
    private <T> List<InvDetailDTO> returnListDTO(List<T> list, InvInvoiceDTO invInvoiceDTO) {
        List<InvDetailDTO> dTOList = new ArrayList<>();
//        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = itemsBarcodesDetailsViewService.findItemsBarcodesDetailsViewBranchId(dto.getBranchId());
        Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap = new HashMap<>();
//        for (ItemsBarcodesDetailsView itemsBarcodesDetailsView : itemsBarcodesDetailsViewList) {
//            itemsBarcodeMap.put(itemsBarcodesDetailsView.getBarcode(), itemsBarcodesDetailsView);
//        }
        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = findItemBarcodeDetails(list, invInvoiceDTO.getBranchId());
        
        for (ItemsBarcodesDetailsView itemsBarcodesDetailsView : itemsBarcodesDetailsViewList) {
            itemsBarcodeMap.put(itemsBarcodesDetailsView.getBarcode(), itemsBarcodesDetailsView);
        }
        for (T entity : list) {
            dTOList.add(mapTODTO(entity, itemsBarcodeMap, invInvoiceDTO));
        }
        return dTOList;
    }
    
    @Override
    public <T> List<ItemsBarcodesDetailsView> findItemBarcodeDetails(List<T> list, Integer branchId) {
        List<String> barcodeList = new ArrayList<>();
        for (T Entity : list) {
            if (Entity.getClass().equals(InvPurchaseInvoiceDetail.class)) {
                InvPurchaseInvoiceDetail entity = (InvPurchaseInvoiceDetail) Entity;
                barcodeList.add(entity.getItemBarcode());
            } else if (Entity.getClass().equals(InvTransferDetail.class)) {
                InvTransferDetail entity = (InvTransferDetail) Entity;
                barcodeList.add(entity.getItemBarcode());
            } else if (Entity.getClass().equals(TempInvPurchaseInvoiceNotLoadedYet.class)) {
                TempInvPurchaseInvoiceNotLoadedYet entity = (TempInvPurchaseInvoiceNotLoadedYet) Entity;
                barcodeList.add(entity.getItemBarcode());
            } else if (Entity.getClass().equals(Recipe.class)) {
                Recipe entity = (Recipe) Entity;
                barcodeList.add(entity.getItemCode());
            } else if (Entity.getClass().equals(ItemSummition.class)) {
                ItemSummition entity = (ItemSummition) Entity;
                barcodeList.add(entity.getItemCode());
            }
        }
        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = itemsBarcodesDetailsViewService.findItemsBarcodesDetailsViewBranchIdByBarcode(branchId, barcodeList);
        return itemsBarcodesDetailsViewList;
    }
    
    private <T> InvDetailDTO mapTODTO(T Entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap, InvInvoiceDTO invPurchaseInvoiceDTO) {
        InvDetailDTO dTO = initMapToDTO(Entity, itemsBarcodeMap, invPurchaseInvoiceDTO);
        return dTO;
    }
    
    private <T> InvDetailDTO initMapToDTO(T Entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap, InvInvoiceDTO invInvoiceDTO) {
        
        InvDetailDTO dTO = new InvDetailDTO();
        if (Entity.getClass().equals(InvPurchaseInvoiceDetail.class)) {
            InvPurchaseInvoiceDetail entity = (InvPurchaseInvoiceDetail) Entity;
            dTO = invGlobalService.fillItemDetail(dTO, itemsBarcodeMap,
                    entity.getId(), entity.getSerial(), (entity.getBranchId() != null ? entity.getBranchId().getId() : null), entity.getCost(),
                    entity.getDiscount(), entity.getQuantity(), entity.getDiscountType(), (entity.getInvPurchaseInvoiceId() != null ? entity.getInvPurchaseInvoiceId().getId() : null),
                    entity.getExtraCost(), entity.getNet(), entity.getId(), entity.getCreationDate(), entity.getCreatedBy().getId(),
                    entity.getItemBarcode(), entity.getScrewing(), entity.getItemId().getId(), entity.getWeight(),
                    entity.getUnitId().getId(), entity.getUnitId().getSerial(), entity.getUnitId().getName(),
                    entity.getItemId().getIsInventoryItem(), BigDecimal.ZERO, BigDecimal.ZERO, entity.getAdd1(),
                    entity.getAdd2(), entity.getAdd3(), entity.getDisc1(), entity.getDisc2(), entity.getDisc3(), entity.getTotalBeforefracture(), entity.getFractureNumber(), entity.getValuefracture(), entity.getCartonsNumber(), entity.getCartonsCapacity(), entity.getAddTotal(), entity.getDiscountValue(), entity.getCostAvarage());
            dTO = invGlobalService.calculateDetailTotalsRow(dTO, invInvoiceDTO, true);
            dTO.setRealQuantity(dTO.getQuantity().multiply(dTO.getScrewing()));
            dTO.setItemId(invItemService.mapToDTO(entity.getItemId()));
            dTO.setPrintKitchen(Boolean.FALSE);
        } else if (Entity.getClass().equals(TempInvPurchaseInvoiceNotLoadedYet.class)) {
            TempInvPurchaseInvoiceNotLoadedYet entity = (TempInvPurchaseInvoiceNotLoadedYet) Entity;
            
            dTO = invGlobalService.fillItemDetail(dTO, itemsBarcodeMap,
                    null, entity.getSerial(), null, entity.getCost(),
                    entity.getDiscount(), entity.getQuantity(), entity.getDiscountType(), null,
                    entity.getExtraCost(), entity.getNet(), entity.getItemId(), null, null,
                    entity.getItemBarcode(), entity.getScrewing(), entity.getItemId(), entity.getWeight(),
                    entity.getUnitId(), entity.getUnitSerial(), entity.getUnitName(), entity.getIsInventoryItem(), BigDecimal.ZERO, BigDecimal.ZERO,
                    BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
            
            dTO = invGlobalService.calculateDetailTotalsRow(dTO, invInvoiceDTO, true);
            dTO.setRealQuantity(dTO.getQuantity().multiply(dTO.getScrewing()));
        }
        return dTO;
    }
    
    private InvPurchaseInvoiceDetail mapToEntity(InvDetailDTO dTO, Integer invPurchaseInvoiceId, IsagUser isagUser) {
        InvPurchaseInvoiceDetail entity = new InvPurchaseInvoiceDetail();
        
        entity.setSerial(dTO.getSerial());
        entity.setCost(dTO.getCost().setScale(3, BigDecimal.ROUND_UP));
        entity.setCostAvarage(dTO.getCostAvarage());
        entity.setDiscount(dTO.getDiscount());
        entity.setDiscountType(dTO.getDiscountType());
        entity.setDiscountValue(dTO.getValueRowDiscount());
        entity.setExtraCost(dTO.getExtraCost());
        entity.setFinalQuantity(dTO.getFinalQuantity());
        entity.setItemBarcode(dTO.getItemBarcode());
        entity.setNet(dTO.getNet());
        entity.setQuantity(dTO.getQuantity());
        entity.setScrewing(dTO.getScrewing());
        entity.setStatus(dTO.getStatus());
        entity.setTaxValue(dTO.getTaxValue());
        entity.setTransferFrom(dTO.getTransferFrom());
        entity.setWeight(dTO.getWeight());
        entity.setDisc1(dTO.getDisc1());
        entity.setDisc2(dTO.getDisc2());
        entity.setDisc3(dTO.getDisc3());
        entity.setAdd1(dTO.getAdd1());
        entity.setAdd2(dTO.getAdd2());
        entity.setAdd3(dTO.getAdd3());
        entity.setFractureNumber(dTO.getFractureNumber());
        entity.setValuefracture(dTO.getValuefracture());
        entity.setTotalBeforefracture(dTO.getTotalBeforefracture());
        entity.setCartonsCapacity(dTO.getCartonsCapacity());
        entity.setCartonsNumber(dTO.getCartonsNumber());
        entity.setAddTotal(dTO.getAddTotal());
        
        if (invPurchaseInvoiceId != null) {
            InvPurchaseInvoice invPurchaseInvoice = new InvPurchaseInvoice();
            invPurchaseInvoice.setId(invPurchaseInvoiceId);
            entity.setInvPurchaseInvoiceId(invPurchaseInvoice);
        }

//        if (dTO.getItemId() != null && dTO.getItemId().getId() != null) {
//            InvItem item = new InvItem();
//            item.setId(dTO.getItemId().getId());
//            entity.setItemId(item);
//        }
        if (dTO.getItemsBarcodesDetail() == null && dTO.getItemsBarcodesDetailTrans() != null) {
            dTO.setItemsBarcodesDetail(dTO.getItemsBarcodesDetailTrans());
        }
        
        if (dTO.getItemsBarcodesDetail() != null) {
            InvItem invItem = new InvItem();
            invItem.setId(dTO.getItemsBarcodesDetail().getItemId());
            entity.setItemId(invItem);
            entity.setItemBarcode(dTO.getItemsBarcodesDetail().getBarcode());
            
            Symbol symbol = new Symbol();
            symbol.setId(dTO.getItemsBarcodesDetail().getUnitId());
            entity.setUnitId(symbol);
            
        }
        
        if (dTO.getId() == null) {
            if (entity.getSerial() == null) {
                Map<String, Object> params = new HashMap<>();
                params.put("invPurchaseInvoiceId", invPurchaseInvoiceId);
                Integer max = genericService.getMaxGenericSerialForDetail(InvPurchaseInvoiceDetail.class, "invPurchaseInvoiceId", invPurchaseInvoiceId);
                entity.setSerial(max);
            }
            entity.setCreatedBy(isagUser);
            entity.setCreationDate(new Date());
        } else {
            IsagUser user = new IsagUser();
            user.setId(dTO.getCreatedBy());
            entity.setCreatedBy(user);
            entity.setCreationDate(dTO.getCreatedDate());
            entity.setId(dTO.getId());
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser);
        }
        
        entity.setCompanyId(isagUser.getCompanyId());
        entity.setBranchId(isagUser.getBranchId());
        entity.setOfferId(dTO.getOfferId());
        if (dTO.getResItemVariation() != null) {
            entity.setResItemVariationId(dTO.getResItemVariation());
        }
        entity.setFinishDate(dTO.getFinishDate());
        return entity;
    }
    
    @Override
    public void deleteInvPurchaseInvoiceDetailListDTO(List<InvDetailDTO> invPurchaseInvoiceDetailList) {
        if (invPurchaseInvoiceDetailList != null && !invPurchaseInvoiceDetailList.isEmpty()) {
            for (InvDetailDTO detailDTO : invPurchaseInvoiceDetailList) {
                if (detailDTO.getId() != null) {
                    removeRecipe(detailDTO.getId());
                    
                    InvPurchaseInvoiceDetail invPurchaseInvoiceDetail = new InvPurchaseInvoiceDetail();
                    invPurchaseInvoiceDetail.setId(detailDTO.getId());
                    dao.deleteEntity(invPurchaseInvoiceDetail);
                }
            }
        }
        
    }
    
    private void removeRecipe(Integer detailId) {
        List<InvPurchaseRecipeDetail> details;
        Map<String, Object> params = new HashMap<>();
        params.put("detailId", detailId);
        details = dao.findListByQuery("SELECT e FROM InvPurchaseRecipeDetail e WHERE e.invPurchaseInvoiceDetailId = :detailId", params);
        if (details != null && !details.isEmpty()) {
            dao.executeUpdateQuery("update InvPurchaseRecipeDetail set invPurchaseInvoiceDetailRecipeId = null e WHERE e.id > 0 AND e.invPurchaseInvoiceDetailId = " + detailId);
            dao.executeDeleteQuery("delete from InvPurchaseRecipeDetail e WHERE e.id > 0 AND e.invPurchaseInvoiceDetailId = " + detailId);
        }
    }
    
    @Override
    public String addInvPurchaseInvoiceDetailsDTO(List<InvDetailDTO> invPurchaseInvoiceDetailList, InvInvoiceDTO invInvoiceDTO, IsagUser isagUser, Boolean isRecipe) {
        String error = null;
        if (invPurchaseInvoiceDetailList != null && !invPurchaseInvoiceDetailList.isEmpty()) {
            error = invGlobalService.validateSave(invPurchaseInvoiceDetailList, invInvoiceDTO.getInvInventoryId().getId(), invInvoiceDTO.getScreenName(),
                    invInvoiceDTO.getInventorySetupDTO().getNegativeSell(), (invInvoiceDTO.getLoadedSerial() != null),
                    invInvoiceDTO.getInventorySetupDTO().getSellBuy(), invInvoiceDTO.getSupplierInvoiceNumber());
            if (error != null && !error.isEmpty()) {
                return error;
            }
            InvPurchaseInvoiceDetail detail;
            for (InvDetailDTO detailDTO : invPurchaseInvoiceDetailList) {
                
                detail = mapToEntity(detailDTO, invInvoiceDTO.getId(), isagUser);
                if (ScreenNameClassEnum.INVPURCHASEINVOICEFORM.equals(invInvoiceDTO.getScreenName())) {
                    if (!invInvoiceDTO.getInventorySetupDTO().getNegativeSell()) {
//                        BigDecimal quantityItemsStoreByDate = findQuantityItemByDate(invInvoiceDTO, detailDTO);
                        BigDecimal quantityItemsStoreByDate = quantityItemsStoreByDateService.getQuantatyItemByinventory(null,
                                detailDTO.getItemsBarcodesDetail().getItemId().toString(), invInvoiceDTO.getInventorySetupDTO().getSellBuy(), invInvoiceDTO.getDate());
                        detail.setCostAvarage(updateCostAvarage(detailDTO, quantityItemsStoreByDate));
                    }
                } else if (ScreenNameClassEnum.INVSALESINVOICEFORM.equals(invInvoiceDTO.getScreenName())) {
                    detail.setCostAvarage(globalInventoryService.findCostAvarageForItemByDate(null, invInvoiceDTO.getBranchId(), detail.getItemId().getId(), invInvoiceDTO.getDate()));
                }
                if (detail.getId() != null) {
                    removeRecipe(detail.getId());
                }
                detail = dao.updateEntity(detail);
                if (isRecipe) {
                    saveRecipe(detail.getItemId().getId(), detail.getId(), null, detail.getQuantity(), detail.getInvPurchaseInvoiceId().getBranchId().getId(), isagUser);
                }
            }
        }
        
        return error;
    }
    
    @Override
    public BigDecimal updateCostAvarage(InvDetailDTO invDetailDTO, BigDecimal quantityItemsStoreByDate) {
        InvItem invItem = invItemService.findInvItem(invDetailDTO.getItemsBarcodesDetail().getItemId());
        BigDecimal costAvarageDetail = invDetailDTO.getNet().divide(((invDetailDTO.getScrewing() == null ? BigDecimal.ONE : invDetailDTO.getScrewing()).multiply(invDetailDTO.getQuantity())), 2, RoundingMode.HALF_UP).setScale(3, BigDecimal.ROUND_UP);
        if (invItem.getCostAverage() == null) {
            invItem.setCostAverage(costAvarageDetail);
        } else {
            BigDecimal allQuantity = (invDetailDTO.getScrewing() == null ? BigDecimal.ONE : invDetailDTO.getScrewing()).multiply(invDetailDTO.getQuantity());
            BigDecimal oldValue = invItem.getCostAverage().multiply(quantityItemsStoreByDate);
            BigDecimal newValue = costAvarageDetail.multiply(allQuantity);
            BigDecimal allAmount = quantityItemsStoreByDate.add(allQuantity);
            if (allAmount.compareTo(BigDecimal.ZERO) != 0) {
                BigDecimal costAvarage = (oldValue.add(newValue)).divide(allAmount, 2, RoundingMode.HALF_UP);
                invItem.setCostAverage(costAvarage);
            }
        }
        invItemService.updateInvItem(invItem);
        return invItem.getCostAverage();
    }
    
    private BigDecimal findQuantityItemByDate(InvInvoiceDTO invPurchaseInvoiceDTO, InvDetailDTO invDetailDTO) {
        BigDecimal quantityItemsStoreByDate;
        quantityItemsStoreByDate = quantityItemsStoreByDateService.getQuantatyItemByinventory(invPurchaseInvoiceDTO.getInvInventoryId().getId(),
                invDetailDTO.getItemsBarcodesDetail().getItemId().toString(), invPurchaseInvoiceDTO.getInventorySetupDTO().getSellBuy(), invPurchaseInvoiceDTO.getDate());
        return quantityItemsStoreByDate;
    }
    
    @Override
    public BigDecimal FindTotalvalueByDate(List<InvInventory> inventoryIdList, Integer branchId, Integer type) {
        
        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        params.put("type", type);
        String inv = updateinventoryIdList(inventoryIdList);
        String dateFrom = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(new Date());
        String dateTo = new SimpleDateFormat("yyyy-MM-dd 23:59:59").format(new Date());
        StringBuilder query = new StringBuilder();
        query.append("SELECT SUM(ipid.netAfterDiscountHead) FROM InvPurchaseInvoiceDetail ipid WHERE ipid.invPurchaseInvoiceId.branchId.id = :branchId AND ipid.invPurchaseInvoiceId.type = :type AND ipid.invPurchaseInvoiceId.invInventoryId.id in (").append(inv).append(") AND ipid.invPurchaseInvoiceId.date >= '").append(dateFrom).append("' AND ipid.invPurchaseInvoiceId.date <= '").append(dateTo).append("'");
        List<BigDecimal> list = dao.findListByQuery(query.toString(), params);
        return list == null ? BigDecimal.ZERO : list.get(0);
    }
    
    @Override
    public BigDecimal FindTotalvalueByMonth(List<InvInventory> inventoryIdList, Integer branchId, Integer type) {
        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        params.put("type", type);
        String inv = updateinventoryIdList(inventoryIdList);
        String dateFrom = new SimpleDateFormat("yyyy-MM-01 00:00:00").format(new Date());
        String dateTo = new SimpleDateFormat("yyyy-MM-dd 23:59:59").format(new Date());
        StringBuilder query = new StringBuilder();
        query.append("SELECT SUM(ipid.netAfterDiscountHead) FROM InvPurchaseInvoiceDetail ipid WHERE ipid.invPurchaseInvoiceId.branchId.id = :branchId AND ipid.invPurchaseInvoiceId.type = :type AND ipid.invPurchaseInvoiceId.invInventoryId.id in (").append(inv).append(") AND ipid.invPurchaseInvoiceId.date >= '").append(dateFrom).append("' AND ipid.invPurchaseInvoiceId.date <= '").append(dateTo).append("'");
        List<BigDecimal> list = dao.findListByQuery(query.toString(), params);
        return list == null ? BigDecimal.ZERO : list.get(0);
    }
    
    @Override
    public Integer FindInvoiceNumberByDate(List<InvInventory> inventoryIdList, Integer branchId, Integer type) {
        
        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        params.put("type", type);
        String inv = updateinventoryIdList(inventoryIdList);
        String dateFrom = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(new Date());
        String dateTo = new SimpleDateFormat("yyyy-MM-dd 23:59:59").format(new Date());
        StringBuilder query = new StringBuilder();
        query.append("SELECT COUNT(ipid.serial) FROM InvPurchaseInvoiceDetail ipid WHERE ipid.invPurchaseInvoiceId.branchId.id = :branchId AND ipid.invPurchaseInvoiceId.type = :type AND ipid.invPurchaseInvoiceId.invInventoryId.id in (").append(inv).append(") AND ipid.invPurchaseInvoiceId.date >= '").append(dateFrom).append("' AND ipid.invPurchaseInvoiceId.date <= '").append(dateTo).append("'");
        List<Long> list = dao.findListByQuery(query.toString(), params);
        return list == null ? 0 : list.get(0).intValue();
    }
    
    @Override
    public Integer FindInvoiceNumberByMonth(List<InvInventory> inventoryIdList, Integer branchId, Integer type) {
        
        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        params.put("type", type);
        String inv = updateinventoryIdList(inventoryIdList);
        String dateFrom = new SimpleDateFormat("yyyy-MM-01 00:00:00").format(new Date());
        String dateTo = new SimpleDateFormat("yyyy-MM-dd 23:59:59").format(new Date());
        StringBuilder query = new StringBuilder();
        query.append("SELECT COUNT(ipid.serial) FROM InvPurchaseInvoiceDetail ipid WHERE ipid.invPurchaseInvoiceId.branchId.id = :branchId AND ipid.invPurchaseInvoiceId.type = :type AND ipid.invPurchaseInvoiceId.invInventoryId.id in (").append(inv).append(") AND ipid.invPurchaseInvoiceId.date >= '").append(dateFrom).append("' AND ipid.invPurchaseInvoiceId.date <= '").append(dateTo).append("'");
        List<Long> list = dao.findListByQuery(query.toString(), params);
        return list == null ? 0 : list.get(0).intValue();
        
    }
    
    public String updateinventoryIdList(List<InvInventory> inventoryIdList) {
        StringBuilder stringBuilder = null;
        for (InvInventory inventory : inventoryIdList) {
            if (stringBuilder == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(inventory.getId());
            } else {
                stringBuilder.append(",").append(inventory.getId());
                
            }
            return stringBuilder.toString();
        }
        return stringBuilder.toString();
        
    }
    
    @Override
    public BigDecimal findLastCost(Integer itemId) {
        
        List<BigDecimal> lastCost = dao.executeNativeQuery("select cost from isag.inv_purchase_invoice_detail ipid left join inv_purchase_invoice ipi \n"
                + "on ipi.id = ipid.inv_purchase_invoice_id where  ipi.type = 0 and  ipid.item_id =" + itemId + " order by ipid.id desc limit 1");
        if (lastCost != null && !lastCost.isEmpty()) {
            return lastCost.get(0);
        } else {
            return BigDecimal.ZERO;
        }
    }
    
    @Override
    public List<SalesDetail> getallResSalesDetailsBySalesId(Integer salesId) {
        Map<String, Object> params = new HashMap<>();
        params.put("salesId", salesId);
        List<InvPurchaseInvoiceDetail> ResSalesDetails = dao.findListByQuery("SELECT s FROM InvPurchaseInvoiceDetail s WHERE s.invPurchaseInvoiceId.id =:salesId ", params);
        return returnListDTOABI(ResSalesDetails);
    }
    
    private List<SalesDetail> returnListDTOABI(List<InvPurchaseInvoiceDetail> list) {
        List<SalesDetail> dTOList = new ArrayList<>();
        for (InvPurchaseInvoiceDetail entity : list) {
            dTOList.add(mapToDTOAPI(entity));
        }
        return dTOList;
    }
    
    public SalesDetail mapToDTOAPI(InvPurchaseInvoiceDetail entity) {
        SalesDetail dTO = new SalesDetail();
        dTO.setIndex(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setId(entity.getId());
        dTO.setItemId(entity.getItemId() != null ? entity.getItemId().getId() : null);
        dTO.setResItemVariation(entity.getResItemVariationId() != null ? entity.getResItemVariationId().getId() : null);
        dTO.setQuantity(entity.getQuantity());
        dTO.setPrice(entity.getCost());
        dTO.setNet(entity.getNet());
        dTO.setImage(entity.getItemId() != null ? entity.getItemId().getImage() : null);
        if (entity.getResItemVariationId() == null) {
            dTO.setName(entity.getItemId() != null ? entity.getItemId().getName() : null);
        } else {
            VariationDTO variationDTO = variationProductService.mapTODTO(entity.getResItemVariationId());
            dTO.setName(entity.getItemId() != null ? entity.getItemId().getName().concat("-").concat(variationDTO.getVariationDetailsName()) : null);
        }
        dTO.setRemark(entity.getRemark());
        dTO.setSalesCode(entity.getInvPurchaseInvoiceId() != null ? entity.getInvPurchaseInvoiceId().toString() : null);
        dTO.setAdditionsList(addtionsService.getallAddtionsBYitemIdDTO(entity.getId()));
        dTO.setTime(entity.getItemId() != null ? entity.getItemId().getTime() : null);
        dTO.setHeadPackupId(entity.getHeadPackupId());
        dTO.setIsCloadFinish(entity.getIsCloadFinish());
        
        return dTO;
    }
    
    private List<InvPurchaseInvoiceDetail> returnList(List<SalesDetail> list, IsagUser isagUser) {
        List<InvPurchaseInvoiceDetail> entity = new ArrayList<>();
        for (SalesDetail salesDto : list) {
            entity.add(mapToDTOAPIDetail(salesDto, isagUser));
        }
        return entity;
    }
    
    public InvPurchaseInvoiceDetail mapToDTOAPIDetail(SalesDetail dTO, IsagUser isagUser) {
        InvPurchaseInvoiceDetail entity = new InvPurchaseInvoiceDetail();
        entity.setId(dTO.getId());
        InvItem resItem = new InvItem();
        resItem.setId(dTO.getItemId());
        entity.setItemId(resItem);
        entity.setCost(dTO.getPrice());
        entity.setNet(dTO.getNet());
        entity.setQuantity(dTO.getQuantity());
        entity.setRemark(dTO.getRemark());
        if (dTO.getId() != null) {
            InvPurchaseInvoice resSales = new InvPurchaseInvoice();
            resSales.setId(dTO.getId());
            entity.setInvPurchaseInvoiceId(resSales);
        }
        
        if (dTO.getResItemVariation() != null) {
            VariationProduct variationProduct = new VariationProduct();
            variationProduct.setId(dTO.getResItemVariation());
            entity.setResItemVariationId(variationProduct);
        }
        entity.setOfferId(dTO.getResOfferId());
        if (isagUser == null) {
            entity.setCreationDate(new Date());
        } else {
            if (dTO.getId() == null) {
                entity.setCreatedBy(isagUser);
                entity.setCreationDate(new Date());
                
            } else {
                IsagUser isagUser1 = new IsagUser();
                isagUser1.setId(dTO.getCreatedBy());
                entity.setCreatedBy(isagUser1);
                entity.setCreationDate(dTO.getCreatedDate());
                entity.setId(dTO.getId());
                entity.setModificationDate(new Date());
                entity.setModifiedBy(isagUser1);
            }
            entity.setHeadPackupId(dTO.getHeadPackupId());
            entity.setIsCloadFinish(dTO.getIsCloadFinish());
            
            entity.setCompanyId(isagUser.getCompanyId());
            
        }
        return entity;
    }
    
    @Override
    public List<InvDetailDTO> returnEntityListApi(List<SalesDetail> list, IsagUser isagUser) {
        List<InvDetailDTO> entity = new ArrayList<>();
        for (SalesDetail salesDto : list) {
            entity.add(mapFromSalesDetailsToInvDetaisDTOAPI(salesDto, isagUser));
        }
        return entity;
    }
    
    public InvDetailDTO mapFromSalesDetailsToInvDetaisDTOAPI(SalesDetail dTO, IsagUser isagUser) {
        InvDetailDTO entity = new InvDetailDTO();
        entity.setId(dTO.getId());
        InvItemDTO resItem = new InvItemDTO();
        resItem.setId(dTO.getItemId());
        entity.setItemId(resItem);
        entity.setCost(dTO.getPrice());
        entity.setNet(dTO.getNet());
        entity.setQuantity(dTO.getQuantity());
        entity.setRemark(dTO.getRemark());
        entity.setInvInvoiceId(dTO.getResSalesId());
        
        if (dTO.getResItemVariation() != null) {
            VariationProduct variationProduct = new VariationProduct();
            variationProduct.setId(dTO.getResItemVariation());
            entity.setResItemVariation(variationProduct);
        }
        
        entity.setOfferId(dTO.getResOfferId());
        
        if (isagUser == null) {
            entity.setCreatedDate(new Date());
        } else {
            if (dTO.getId() == null) {
                entity.setCreatedBy(isagUser.getId());
                entity.setCreatedDate(new Date());
                
            } else {
                IsagUser isagUser1 = new IsagUser();
                isagUser1.setId(dTO.getCreatedBy());
                entity.setCreatedBy(isagUser1.getId());
                entity.setCreatedDate(dTO.getCreatedDate());
                entity.setId(dTO.getId());
                
            }
            entity.setCompanyId(isagUser.getCompanyId() != null ? isagUser.getCompanyId().getId() : null);
            
        }
        
        InvItem item = invItemService.findInvItem(dTO.getItemId());
        entity.setBarCode(item.getCode());
        entity.setCostAvarage(item.getCostAverage());
        entity.setInventoryId(dTO.getInventoryId());
        ItemsBarcodesDetailsView barcodesDetailsView = new ItemsBarcodesDetailsView();
        barcodesDetailsView.setBarcode(item.getCode());
        barcodesDetailsView.setCostAverage(item.getCostAverage());
        barcodesDetailsView.setItemId(item.getId());
        barcodesDetailsView.setUnitId(item.getUnitId() != null ? item.getUnitId().getId() : null);
        entity.setItemsBarcodesDetail(barcodesDetailsView);
        return entity;
    }
    
    @Override
    public List<InvPurchaseInvoiceDetail> reutrnInvPurchaseInvoiceDetail(List<SalesDetail> salesDetail, IsagUser isagUser) {
        
        List<InvPurchaseInvoiceDetail> invPurchaseInvoiceDetail = new ArrayList<>();
        invPurchaseInvoiceDetail = returnList(salesDetail, isagUser);
        return invPurchaseInvoiceDetail;
        
    }
    
    @Override
    public SalesDetail updateDetail(Integer id) {
        InvPurchaseInvoiceDetail resSalesDetails = dao.findEntityById(InvPurchaseInvoiceDetail.class, id);
        resSalesDetails.setFinishDate(new Date());
        resSalesDetails = dao.updateEntity(resSalesDetails);
        return mapToDTOAPI(resSalesDetails);
    }
    
    @Override
    public InvPurchaseInvoiceDetail getAllInvPurchaseInvoiceDetailsByInvPurchaseId(Integer invPurchaseInvoiceId) {
        Map<String, Object> params = new HashMap<>();
        params.put("invPurchaseInvoiceId", invPurchaseInvoiceId);
        InvPurchaseInvoiceDetail details = dao.findEntityByQuery("SELECT e FROM InvPurchaseInvoiceDetail e WHERE e.invPurchaseInvoiceId.id = :invPurchaseInvoiceId ", params);
        return details;
    }
    
    public Map<Integer, InvItemDTO> calcCostResipy(Integer itemId, Integer invPurchaseDetailId, Integer invPurchaseInvoiceRecepe, BigDecimal quantity, Integer branchId, IsagUser isagUser) {
        Map<Integer, InvItemDTO> mainItemCostMap = new HashMap<>();
        InvItemDTO invItem = new InvItemDTO();
        invItem.setId(itemId);
        invItem.setCostAverage(BigDecimal.ZERO);
        invItem.setQuantity(quantity);
        mainItemCostMap.put(itemId, invItem);
        List<Recipe> List = recipeService.returnInvDetailById(itemId);
        mainItemCostMap = recursionRecepyForCost(mainItemCostMap, invItem, List, quantity, branchId, isagUser);
        return mainItemCostMap;
    }
    
    public Map<Integer, InvItemDTO> recursionRecepyForCost(Map<Integer, InvItemDTO> mainItemCostMap, InvItemDTO invItem, List<Recipe> List, BigDecimal quantity, Integer branchId, IsagUser isagUser) {
        if (List != null && !List.isEmpty()) {
            for (Recipe recipe : List) {
                InvItemDTO invItemNew = new InvItemDTO();
                invItemNew.setId(recipe.getItemId().getId());
                invItemNew.setItemParent(invItem);
                invItemNew.setQuantity(recipe.getQuantity().multiply(recipe.getScrewing()).multiply(quantity));
                List<Recipe> ListNew = recipeService.returnInvDetailById(recipe.getItemId().getId());
                if (ListNew != null && !ListNew.isEmpty()) {
                    invItemNew.setCostAverage(BigDecimal.ZERO);
                    mainItemCostMap.put(recipe.getItemId().getId(), invItemNew);
                    recursionRecepyForCost(mainItemCostMap, invItemNew, ListNew, invItemNew.getQuantity(), branchId, isagUser);
                } else {
                    BigDecimal costAvarage = globalInventoryService.findCostAvarageForItemByDate(null, branchId, recipe.getItemId().getId(), new Date());
                    invItemNew.setCostAverage(costAvarage.multiply(invItemNew.getQuantity()));
                    mainItemCostMap.put(invItemNew.getId(), invItemNew);
                    putParentCost(mainItemCostMap, invItemNew, invItemNew.getCostAverage());
                }
            }
        } else {
            BigDecimal costAvarage = globalInventoryService.findCostAvarageForItemByDate(null, branchId, invItem.getId(), new Date());
            invItem.setCostAverage(costAvarage.multiply(quantity));
            invItem.setQuantity(quantity);
            mainItemCostMap.put(invItem.getId(), invItem);
            putParentCost(mainItemCostMap, invItem, costAvarage);
        }
        return mainItemCostMap;
    }
    
    public Map<Integer, InvItemDTO> putParentCost(Map<Integer, InvItemDTO> mainItemCostMap, InvItemDTO invItem, BigDecimal costAverage) {
        if (invItem.getItemParent() != null) {
            InvItemDTO item = mainItemCostMap.get(invItem.getItemParent().getId());
            item.setCostAverage(item.getCostAverage().add(costAverage));
            mainItemCostMap.put(invItem.getItemParent().getId(), item);
            putParentCost(mainItemCostMap, invItem.getItemParent(), costAverage);
        }
        return mainItemCostMap;
    }
    
    public void saveRecipe(Integer itemId, Integer invPurchaseDetailId, Integer invPurchaseInvoiceRecepe, BigDecimal quantity, Integer branchId, IsagUser isagUser) {
        Map<Integer, InvItemDTO> costMap = calcCostResipy(itemId, invPurchaseDetailId, invPurchaseInvoiceRecepe, quantity, branchId, isagUser);
        List<Recipe> List = recipeService.returnInvDetailById(itemId);
        recursionRecepy(costMap, List, invPurchaseInvoiceRecepe, invPurchaseDetailId, quantity, branchId, isagUser);
    }
    
    public void recursionRecepy(Map<Integer, InvItemDTO> costMap, List<Recipe> List, Integer invPurchaseInvoiceRecepe, Integer invPurchaseDetailId, BigDecimal quantity, Integer branchId, IsagUser isagUser) {
        if (List != null && !List.isEmpty()) {
            InvPurchaseRecipeDetail invPurchaseRecipeDetail = null;
            for (Recipe recipe : List) {
                invPurchaseRecipeDetail = new InvPurchaseRecipeDetail();
                invPurchaseRecipeDetail.setInvPurchaseInvoiceDetailRecipeId(invPurchaseInvoiceRecepe);
                invPurchaseRecipeDetail.setInvPurchaseInvoiceDetailId(invPurchaseDetailId);
                invPurchaseRecipeDetail.setItemId(recipe.getItemId().getId());
                invPurchaseRecipeDetail.setItemCode(recipe.getItemId().getCode());
                invPurchaseRecipeDetail.setSymbolId(recipe.getItemId().getUnitId().getId());
                invPurchaseRecipeDetail.setQuantity(recipe.getQuantity().multiply(quantity));
                invPurchaseRecipeDetail.setScrewing(recipe.getScrewing());
                invPurchaseRecipeDetail.setCostAvarage(costMap.get(recipe.getItemId().getId()).getCostAverage());
                invPurchaseRecipeDetail.setCost(quantity.multiply(invPurchaseRecipeDetail.getCostAvarage()));
//                invPurchaseRecipeDetail.setCost(globalInventoryService.findCostAvarageForItemByDate(null, branchId, recipe.getItemId().getId(), new Date()));
                invPurchaseRecipeDetail.setBranchId(isagUser.getBranchId().getId());
                invPurchaseRecipeDetail.setCompanyId(isagUser.getCompanyId().getId());
                invPurchaseRecipeDetail.setCreatedBy(isagUser.getCreatedBy().getId());
                invPurchaseRecipeDetail.setCreationDate(isagUser.getCreationDate());
                invPurchaseRecipeDetail = dao.updateEntity(invPurchaseRecipeDetail);
                List<Recipe> ListNew = recipeService.returnInvDetailById(recipe.getItemId().getId());
                if (ListNew != null && !ListNew.isEmpty()) {
                    recursionRecepy(costMap, ListNew, invPurchaseRecipeDetail.getId(), invPurchaseRecipeDetail.getInvPurchaseInvoiceDetailId(), invPurchaseRecipeDetail.getQuantity(), branchId, isagUser);
                }
            }
        }
    }
    
    @Override
    public List<GeneralDataMobileAPI> FindInvPurcaseInvoiceBynet(Integer branchId, Date dateFrom, Date dateTo, Integer type) {
        List<GeneralDataMobileAPI> invDetailDTOList = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("select sum(ifnull(ipid.net_after_discount_head,0)) ,  sum((ipid.cost_avarage * ipid.quantity)) from inv_purchase_invoice_detail ipid \n"
                + "left join  inv_purchase_invoice ipi on ipi.id = ipid.inv_purchase_invoice_id \n"
                + "where ipi.branch_id =" + branchId);
        if (dateFrom != null) {
            String dateFrom1 = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(dateFrom);
            sql.append(" and ipi.date >= '").append(dateFrom1).append("' ");
        }
        if (dateTo != null) {
            String dateTo1 = new SimpleDateFormat("yyyy-MM-dd  23:59:59").format(dateTo);
            sql.append(" and ipi.date <= '").append(dateTo1).append("'");
        }
        if (type != null) {
            sql.append(" and ipi.type = " + type);
        }
        List<Object[]> res = dao.executeNativeQuery(sql.toString());
        Iterator it = res.iterator();
        while (it.hasNext()) {
            Object[] line = (Object[]) it.next();
            GeneralDataMobileAPI invDetailDTO = new GeneralDataMobileAPI();
            invDetailDTO.setCost((BigDecimal) line[0]);
            invDetailDTO.setCostAverage((BigDecimal) line[1]);
            invDetailDTOList.add(invDetailDTO);
        }
        
        return invDetailDTOList;
    }
    
    @Override
    public List<GeneralDataMobileAPI> FindInvPurcaseInvoiceDetailListByGroupInventory(Integer branchId, Date dateFrom, Date dateTo, Integer type) {
        List<GeneralDataMobileAPI> invDetailDTOList = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("select sum(ifnull(ipid.net_after_discount_head,0))  , ii.name , sum( (ipid.cost_avarage * ipid.quantity))   from inv_purchase_invoice_detail ipid \n"
                + "left join  inv_purchase_invoice ipi on ipi.id = ipid.inv_purchase_invoice_id\n"
                + "left join inv_inventory ii on ii.id = ipi.inv_inventory_id\n"
                + "where ipi.branch_id = " + branchId);
        if (dateFrom != null) {
            String dateFrom1 = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(dateFrom);
            sql.append(" and ipi.date >= '").append(dateFrom1).append("' ");
        }
        if (dateTo != null) {
            String dateTo1 = new SimpleDateFormat("yyyy-MM-dd  23:59:59").format(dateTo);
            sql.append(" and ipi.date <= '").append(dateTo1).append("'");
        }
        if (type != null) {
            sql.append(" and ipi.type = " + type);
        }
        sql.append(" group by ipi.inv_inventory_id");
        
        List<Object[]> res = dao.executeNativeQuery(sql.toString());
        Iterator it = res.iterator();
        while (it.hasNext()) {
            Object[] line = (Object[]) it.next();
            GeneralDataMobileAPI invDetailDTO = new GeneralDataMobileAPI();
            invDetailDTO.setCost((BigDecimal) line[0]);
            invDetailDTO.setName((String) line[1]);
            invDetailDTO.setCostAverage((BigDecimal) line[2]);
            invDetailDTOList.add(invDetailDTO);
        }
        return invDetailDTOList;
    }
    
    @Override
    public List<GeneralDataMobileAPI> FindInvPurcaseInvoiceByCostAndDate(Integer branchId, Date dateFrom, Date dateTo, Integer type) {
        List<GeneralDataMobileAPI> invDetailDTOList = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("select sum(ifnull(ipid.net_after_discount_head,0)) , ipi.date , ios.name , ipi.id , ipi.serial ,  sum((ipid.cost_avarage * ipid.quantity))  from inv_purchase_invoice_detail ipid \n"
                + "left join  inv_purchase_invoice ipi on ipi.id = ipid.inv_purchase_invoice_id\n"
                + "left join inv_organization_site ios on ios.id = ipi.organization_site_id\n"
                + "where ipi.branch_id = " + branchId);
        if (dateFrom != null) {
            String dateFrom1 = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(dateFrom);
            sql.append(" and ipi.date >= '").append(dateFrom1).append("' ");
        }
        if (dateTo != null) {
            String dateTo1 = new SimpleDateFormat("yyyy-MM-dd  23:59:59").format(dateTo);
            sql.append(" and ipi.date <= '").append(dateTo1).append("'");
        }
        if (type != null) {
            sql.append(" and ipi.type = " + type);
        }
        
        sql.append(" group by ipi.id");
        
        List<Object[]> res = dao.executeNativeQuery(sql.toString());
        Iterator it = res.iterator();
        while (it.hasNext()) {
            Object[] line = (Object[]) it.next();
            GeneralDataMobileAPI invDetailDTO = new GeneralDataMobileAPI();
            invDetailDTO.setCost((BigDecimal) line[0]);
            invDetailDTO.setDate((Date) line[1]);
            invDetailDTO.setName((String) line[2]);
            invDetailDTO.setId((Integer) line[3]);
            invDetailDTO.setSerial((Integer) line[4]);
            invDetailDTO.setCostAverage((BigDecimal) line[5]);
            invDetailDTOList.add(invDetailDTO);
        }
        return invDetailDTOList;
    }
    
    @Override
    public List<GeneralDataMobileAPI> FindInvPurcaseInvoiceByCustomerId(Integer customerId, Date dateFrom, Date dateTo, Integer type) {
        List<GeneralDataMobileAPI> invDetailDTOList = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("select sum(ifnull(ipid.net_after_discount_head,0)) , ipi.date , ipi.serial , ipi.id from inv_purchase_invoice_detail ipid \n"
                + "left join  inv_purchase_invoice ipi on ipi.id = ipid.inv_purchase_invoice_id\n"
                + "left join inv_organization_site ios on ios.id = ipi.organization_site_id\n"
                + "where ipi.organization_site_id = " + customerId);
        if (dateFrom != null) {
            String dateFrom1 = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(dateFrom);
            sql.append(" and ipi.date >= '").append(dateFrom1).append("' ");
        }
        if (dateTo != null) {
            String dateTo1 = new SimpleDateFormat("yyyy-MM-dd  23:59:59").format(dateTo);
            sql.append(" and ipi.date <= '").append(dateTo1).append("'");
        }
        if (type != null) {
            sql.append(" and ipi.type = " + type);
        }
        
        List<Object[]> res = dao.executeNativeQuery(sql.toString());
        Iterator it = res.iterator();
        while (it.hasNext()) {
            Object[] line = (Object[]) it.next();
            GeneralDataMobileAPI invDetailDTO = new GeneralDataMobileAPI();
            invDetailDTO.setCost((BigDecimal) line[0]);
            invDetailDTO.setDate((Date) line[1]);
            invDetailDTO.setSerial((Integer) line[2]);
            invDetailDTO.setId((Integer) line[3]);
            invDetailDTOList.add(invDetailDTO);
        }
        return invDetailDTOList;
    }
    
    @Override
    public List<InvDetailDTO> getInvdetailList(Integer id) {
        List<InvDetailDTO> list = new ArrayList<>();
        Map<String, Object> params = new HashMap<>();
        params.put("invoiceId", id);
        List<InvPurchaseInvoiceDetail> invPurchaseInvoiceDetails = dao.findListByQuery("select e from InvPurchaseInvoiceDetail e where e.invPurchaseInvoiceId.id = :invoiceId ", params);
        for (InvPurchaseInvoiceDetail detail : invPurchaseInvoiceDetails) {
            InvDetailDTO dTO = new InvDetailDTO();
            dTO.setItemName(detail.getItemId().getName());
            dTO.setNet(detail.getNet());
            dTO.setQuantity(detail.getQuantity());
            dTO.setUnitName(dTO.getUnitId() != null ? dTO.getUnitId().getName() : null);
            dTO.setCostAvarage(detail.getCostAvarage());
            dTO.setTotalCostAvarage(detail.getCostAvarage() != null ? detail.getCostAvarage().multiply(detail.getQuantity()) : null);
            list.add(dTO);
        }
        return (!list.isEmpty()) ? list : null;
    }
    
    @Override
    public List<RestUpdateDateDTO> getALLResSalesDetailIsFinishButNotCload(Integer branchId) {
        List<RestUpdateDateDTO> saleses = new ArrayList<>();
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        
        if (branchId != null) {
            List<Object[]> list = dao.findListByQuery("SELECT s.id , s.headPackupId , s.finishDate FROM ResSalesDetails s WHERE  s.branchId.id =:branchId AND s.isCloadFinish is null OR s.isCloadFinish = 0 ", params);
            for (Object[] object : list) {
                RestUpdateDateDTO updateDateDTO = new RestUpdateDateDTO();
                updateDateDTO.setId((Integer) object[0]);
                updateDateDTO.setHeadPackupId((Integer) object[1]);
                updateDateDTO.setFinishDate((Date) object[2]);
                saleses.add(updateDateDTO);
            }
        }
        return saleses;
    }
    
    @Override
    public String updateFinishCload(List<RestUpdateDateDTO> list) {
        for (RestUpdateDateDTO restUpdateDateDTO : list) {
            InvPurchaseInvoiceDetail invPurchaseInvoiceDetail = dao.findEntityById(InvPurchaseInvoiceDetail.class, restUpdateDateDTO.getHeadPackupId());
            invPurchaseInvoiceDetail.setFinishDate(restUpdateDateDTO.getFinishDate());
            invPurchaseInvoiceDetail.setIsCloadFinish(1);
            dao.updateEntity(invPurchaseInvoiceDetail);
        }
        return "success";
    }
    
    @Override
    public String UpdateFinishLocal(List<RestUpdateDateDTO> listId) {
        for (RestUpdateDateDTO dto : listId) {
            InvPurchaseInvoiceDetail sales = dao.findEntityById(InvPurchaseInvoiceDetail.class, dto.getHeadPackupId());
            sales.setIsCloadFinish(1);
            dao.updateEntity(sales);
        }
        return "success";
    }
    
    @Override
    public InvDetailDTO lastItemPriceForCustomer(Integer customerId, Integer itemId) {
        if (customerId != null && itemId != null) {
            Map<String, Object> params = new HashMap<>();
            params.put("customerId", customerId);
            params.put("itemId", itemId);
            List<InvPurchaseInvoiceDetail> saleses = dao.findListByQuery("SELECT i FROM InvPurchaseInvoiceDetail i WHERE  i.invPurchaseInvoiceId.type = 1 and i.invPurchaseInvoiceId.organizationSiteId.id =:customerId AND i.itemId.id =:itemId  ", params);
            if (saleses != null && !saleses.isEmpty()) {
                InvPurchaseInvoiceDetail detail = saleses.get(saleses.size() - 1);
                return mapToDTOForOldValue(detail);
            }
            return null;
        }
        return null;
    }
    
    private InvDetailDTO mapToDTOForOldValue(InvPurchaseInvoiceDetail entity) {
        InvDetailDTO dto = new InvDetailDTO();
        
        dto.setCost(entity.getCost());
        
        dto.setDisc1(entity.getDisc1());
        dto.setDisc2(entity.getDisc2());
        dto.setDisc3(entity.getDisc3());
        
        dto.setDiscount(entity.getDiscount());
        dto.setDiscountType(entity.getDiscountType());
        
        dto.setCostAvarage(entity.getCostAvarage());
        
        dto.setLastCost(entity.getItemId().getLastCost());
        
        return dto;
    }
    
}
