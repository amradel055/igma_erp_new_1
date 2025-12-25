package com.isag.businessservice;

import com.isag.bussinessservice.global.Utility;
import com.isag.core.GenericDAO;
import com.isag.define.ScreenNameClassEnum;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvInvoiceDTO;
import com.isag.dto.InvItemDTO;
import com.isag.dto.SymbolDTO;
import com.isag.entity.InvBarcode;
import com.isag.entity.InvItem;
import com.isag.entity.InvStripDetail;
import com.isag.entity.InvUpdate;
import com.isag.entity.InvUpdateDetail;
import com.isag.entity.IsagUser;
import com.isag.entity.Symbol;
import com.isag.views.ItemsBarcodesDetailsView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author khaled
 */
@Stateless
public class InvUpdateDetailServiceImp implements InvUpdateDetailService {

    @EJB
    private GenericDAO dao;
    @EJB
    ItemsBarcodesDetailsViewService itemsBarcodesDetailsViewService;
    @EJB
    InvGlobalService invGlobalService;
    @EJB
    GenericService genericService;
    @EJB
    InvPurchaseInvoiceDetailsService invPurchaseInvoiceDetailsService;
    @EJB
    InvItemService invItemService;
    @EJB
    private QuantityItemsStoreByDateService quantityItemsStoreAddExitService;

    @Override
    public void addInvUpdateDetails(InvUpdateDetail details) {
        dao.saveEntity(details);
    }

    @Override
    public void deleteInvUpdateDetails(InvUpdateDetail details) {
        dao.deleteEntity(details);
    }

    @Override
    public InvUpdateDetail updateInvUpdateDetails(InvUpdateDetail details) {
        return dao.updateEntity(details);
    }

    @Override
    public List<InvUpdateDetail> getAllInvUpdateDetails() {
        return dao.findAll(InvUpdateDetail.class);
    }

    @Override
    public List<InvUpdateDetail> getAllInvUpdateDetails(Integer id) {
        Map<String, Object> params = new HashMap();
        params.put("invUpdate", id);
        return dao.findListByQuery("SELECT d FROM InvUpdateDetail d WHERE d.invUpdateId.id =:invUpdate", params);
    }

    @Override
    public List<InvDetailDTO> getAllInvTransferDetailsByInvPurchaseInvoiceIdDTO(InvInvoiceDTO invInvoiceDTO, Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("invUpdate", invInvoiceDTO.getId());
        List<InvUpdateDetail> details = dao.findListByQuery("SELECT e FROM InvUpdateDetail e WHERE e.invUpdateId.id = :invUpdate", params);
        return returnListDTO(details, branchId, invInvoiceDTO);
    }

    private List<InvDetailDTO> returnListDTO(List<InvUpdateDetail> list, Integer branchId, InvInvoiceDTO invInvoiceDTO) {
        List<InvDetailDTO> dTOList = new ArrayList<>();
//        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = itemsBarcodesDetailsViewService.findItemsBarcodesDetailsViewBranchIdAll(branchId);
//        Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap = new HashMap<>();
        Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap = new HashMap<>();
//        for (ItemsBarcodesDetailsView itemsBarcodesDetailsView : itemsBarcodesDetailsViewList) {
//            itemsBarcodeMap.put(itemsBarcodesDetailsView.getBarcode(), itemsBarcodesDetailsView);
//        }
        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = invPurchaseInvoiceDetailsService.findItemBarcodeDetails(list, invInvoiceDTO.getBranchId());

        for (ItemsBarcodesDetailsView itemsBarcodesDetailsView : itemsBarcodesDetailsViewList) {
            itemsBarcodeMap.put(itemsBarcodesDetailsView.getBarcode(), itemsBarcodesDetailsView);
        }
        for (InvUpdateDetail entity : list) {
            dTOList.add(mapTODTO(entity, itemsBarcodeMap, invInvoiceDTO));
        }
        return dTOList;
    }

    private InvDetailDTO mapTODTO(InvUpdateDetail entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap, InvInvoiceDTO invPurchaseInvoiceDTO) {
        InvDetailDTO dTO = initMapToDTO(entity, itemsBarcodeMap, invPurchaseInvoiceDTO);
        return dTO;
    }

    private InvDetailDTO initMapToDTO(InvUpdateDetail entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap, InvInvoiceDTO invInvoiceDTO) {

        InvDetailDTO dTO = new InvDetailDTO();
        dTO = invGlobalService.fillItemDetail(dTO, itemsBarcodeMap,
                entity.getId(), entity.getSerial(), null, BigDecimal.ZERO,
                BigDecimal.ZERO, entity.getOldAmount(), 0, (entity.getInvUpdateId() != null ? entity.getInvUpdateId().getId() : null),
                BigDecimal.ZERO, BigDecimal.ZERO, entity.getId(), entity.getCreationDate(), entity.getCreatedBy().getId(),
                entity.getItemBarcode(), BigDecimal.ZERO, entity.getInvItemId().getId(), BigDecimal.ZERO,
                null, null, null, entity.getInvItemId().getIsInventoryItem(), entity.getNewAmount(), entity.getOldAmount(),
                BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
                entity.getCartonNumber(), entity.getCartonsCapacity(), BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
        dTO = invGlobalService.calculateDetailTotalsRow(dTO, invInvoiceDTO, true);
        dTO.setRealQuantity(dTO.getQuantity().multiply(dTO.getScrewing()));
        return dTO;
    }

    @Override
    public void deleteInvUpdateDetailListDTO(List<InvDetailDTO> invDetailDTOList) {
        if (invDetailDTOList != null && !invDetailDTOList.isEmpty()) {
            for (InvDetailDTO detailDTO : invDetailDTOList) {
                if (detailDTO.getId() != null) {
                    InvUpdateDetail detail = new InvUpdateDetail();
                    detail.setId(detailDTO.getId());
                    dao.deleteEntity(detail);
                }
            }
        }

    }

    @Override
    public String addInvUpdateDetailsDTO(List<InvDetailDTO> invPurchaseInvoiceDetailList, InvInvoiceDTO invInvoiceDTO, ScreenNameClassEnum screenNameClassEnum, IsagUser isagUser) {
        String error = null;
        if (invPurchaseInvoiceDetailList != null && !invPurchaseInvoiceDetailList.isEmpty()) {
            error = invGlobalService.validateSave(invPurchaseInvoiceDetailList, invInvoiceDTO.getInvInventoryId().getId(), screenNameClassEnum,
                    invInvoiceDTO.getInventorySetupDTO().getNegativeSell(), (invInvoiceDTO.getLoadedSerial() != null),
                    invInvoiceDTO.getInventorySetupDTO().getSellBuy(), invInvoiceDTO.getSupplierInvoiceNumber());
            if (error != null && !error.isEmpty()) {
                return error;
            }
            InvUpdateDetail detail;
            for (InvDetailDTO detailDTO : invPurchaseInvoiceDetailList) {

                detail = mapToEntity(detailDTO, invInvoiceDTO.getId(), isagUser);
                dao.updateEntity(detail);
            }
        }

        return error;
    }

    @Override
    public String addInvUpdateDetailsDTOZero(Integer invUpdateId, Integer inventoryId, Boolean sellBuy, IsagUser isagUser) {
        String error = null;
        List<InvItem> itemList = invItemService.getInvItemByBranchId(isagUser.getBranchId().getId());
        for (InvItem item : itemList) {
            System.err.println(item.getId());
            InvUpdateDetail entity = new InvUpdateDetail();
            entity.setNewAmount(BigDecimal.ZERO);
            entity.setItemBarcode(item.getCode());
            entity.setOldAmount(new BigDecimal((quantityItemsStoreAddExitService.getQuantatyItemByinventory(inventoryId, item.getId().toString(), sellBuy, null)).setScale(3, BigDecimal.ROUND_UP).stripTrailingZeros().toPlainString()));
            entity.setDifference(entity.getNewAmount().subtract(entity.getOldAmount()));

            entity.setCartonNumber(BigDecimal.ZERO);
            entity.setCartonsCapacity(item.getCartonsCapacity());

            InvUpdate invUpdate = new InvUpdate();
            invUpdate.setId(invUpdateId);
            entity.setInvUpdateId(invUpdate);

            entity.setInvItemId(item);

            entity.setUnitId(item.getUnitId());

            if (entity.getSerial() == null) {
                Map<String, Object> params = new HashMap<>();
                params.put("invUpdateId", invUpdateId);
                Integer max = genericService.getMaxGenericSerialForDetail(InvUpdateDetail.class, "invUpdateId", invUpdateId);
                entity.setSerial(max);
            }
            entity.setCreatedBy(isagUser);
            entity.setCreationDate(new Date());

            entity.setCompanyId(isagUser.getCompanyId());
            dao.updateEntity(entity);
        }

        return error;
    }

    private InvUpdateDetail mapToEntity(InvDetailDTO dTO, Integer invUpdateId, IsagUser isagUser) {
        InvUpdateDetail entity = new InvUpdateDetail();

        entity.setSerial(dTO.getSerial());
        entity.setNewAmount(dTO.getActualQuantity());
        entity.setItemBarcode(dTO.getItemBarcode());
        entity.setOldAmount(dTO.getAvailableQuantityRow());
        entity.setDifference(dTO.getActualQuantity().subtract(dTO.getAvailableQuantityRow()));

        entity.setCartonNumber(dTO.getCartonsNumber());
        entity.setCartonsCapacity(dTO.getCartonsCapacity());

        InvUpdate invUpdate = new InvUpdate();
        invUpdate.setId(invUpdateId);
        entity.setInvUpdateId(invUpdate);

        if (dTO.getItemsBarcodesDetail() != null || dTO.getItemsBarcodesDetailTrans() != null) {
            InvItem invItem = new InvItem();
            invItem.setId(dTO.getItemsBarcodesDetail() != null ? dTO.getItemsBarcodesDetail().getItemId() : dTO.getItemsBarcodesDetailTrans().getItemId());
            entity.setInvItemId(invItem);
            entity.setItemBarcode(dTO.getItemsBarcodesDetail() != null ? dTO.getItemsBarcodesDetail().getBarcode() : dTO.getItemsBarcodesDetailTrans().getBarcode());
        }

        if (dTO.getUnitId() != null) {
            Symbol unitDTO = new Symbol();
            unitDTO.setId(dTO.getUnitId().getId());
            entity.setUnitId(unitDTO);
        }

        if (dTO.getId() == null) {
            if (entity.getSerial() == null) {
                Map<String, Object> params = new HashMap<>();
                params.put("invUpdateId", invUpdateId);
                Integer max = genericService.getMaxGenericSerialForDetail(InvUpdateDetail.class, "invUpdateId", invUpdateId);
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
        return entity;
    }

    @Override
    public List<InvDetailDTO> getAllInvDetailDTOByInvUpdateDetails(Integer id) {
        Map<String, Object> params = new HashMap();
        params.put("invUpdate", id);
        List<InvUpdateDetail> list = dao.findListByQuery("SELECT d FROM InvUpdateDetail d WHERE d.invUpdateId.id =:invUpdate", params);
        return returnListDTOInvUpdateDetail(list, list.get(0).getInvUpdateId().getBranchId().getId(), list.get(0).getInvUpdateId().getInventoryId().getId());
    }

    private List<InvDetailDTO> returnListDTOInvUpdateDetail(List<InvUpdateDetail> list, Integer branchId, Integer inventoryId) {
        List<InvDetailDTO> dTOList = new ArrayList<>();
        Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap = new HashMap<>();
        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = findItemBarcodeDetails(list, branchId);

        for (ItemsBarcodesDetailsView itemsBarcodesDetailsView : itemsBarcodesDetailsViewList) {
            itemsBarcodeMap.put(itemsBarcodesDetailsView.getBarcode(), itemsBarcodesDetailsView);
        }
        for (InvUpdateDetail entity : list) {
            dTOList.add(mapTODTO(entity, itemsBarcodeMap, inventoryId));
        }
        return dTOList;
    }

    public List<ItemsBarcodesDetailsView> findItemBarcodeDetails(List<InvUpdateDetail> list, Integer branchId) {
        List<String> barcodeList = new ArrayList<>();
        for (InvUpdateDetail entity : list) {
            barcodeList.add(entity.getItemBarcode());
        }
        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = findItemsBarcodesDetailsViewBranchIdByBarcode(branchId, barcodeList);
        return itemsBarcodesDetailsViewList;
    }

    private InvDetailDTO mapTODTO(InvUpdateDetail entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap, Integer inventoryId) {
        InvDetailDTO dTO = initMapToDTO(entity, itemsBarcodeMap, inventoryId);
        return dTO;
    }

    private InvDetailDTO initMapToDTO(InvUpdateDetail entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap, Integer inventoryId) {

        InvDetailDTO dto = new InvDetailDTO();

        dto.setId(entity.getId());
        dto.setSerial(entity.getSerial());

        ItemsBarcodesDetailsView barcodesDetailsView = itemsBarcodeMap.get(entity.getItemBarcode());
        dto.setItemsBarcodesDetail(barcodesDetailsView);
        dto.setItemsBarcodesDetailTrans(dto.getItemsBarcodesDetail());
        dto.setItemName(entity.getInvItemId().getName());
        dto.setItemCode(entity.getInvItemId().getCode());
        dto.setSupplierName(entity.getInvItemId().getSiteId() != null ? entity.getInvItemId().getSiteId().getName() : "");

        if (entity.getUnitId() != null) {
            SymbolDTO unitDTO = new SymbolDTO();
            unitDTO.setId(entity.getUnitId().getId());
            unitDTO.setName(entity.getUnitId().getName());
            unitDTO.setSerial(entity.getUnitId().getSerial());
            dto.setUnitName(entity.getUnitId().getName());
            dto.setUnitId(unitDTO);
        }

        dto.setIndex(entity.getId());
        dto.setCreatedDate(dto.getCreatedDate());
        dto.setCreatedBy(entity.getCreatedBy().getId());

        dto.setOldQuantity(entity.getOldAmount());
        dto.setOldQuantityBak(entity.getOldAmount());
        dto.setActualQuantity(entity.getNewAmount());
        dto.setDifferanceQuantity(entity.getDifference());
        dto.setCostAvarage(new BigDecimal(entity.getCostAvarage().setScale(3, RoundingMode.HALF_UP).stripTrailingZeros().toEngineeringString()));
        dto.setTotalQuantityCost(new BigDecimal((entity.getCostAvarage().multiply(entity.getNewAmount())).setScale(3, RoundingMode.HALF_UP).stripTrailingZeros().toEngineeringString()));

        if (entity.getInvItemId() != null) {
            InvItemDTO invItemDTO = new InvItemDTO();
            invItemDTO.setId(entity.getInvItemId().getId());
            invItemDTO.setName(entity.getInvItemId().getName());
            invItemDTO.setCode(entity.getInvItemId().getCode());
            dto.setItemId(invItemDTO);

        }

        dto.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dto.setCreatedDate(entity.getCreationDate());

        dto.setCompanyId(entity.getCompanyId() != null ? entity.getCompanyId().getId() : null);

        return dto;
    }

    public List<ItemsBarcodesDetailsView> findItemsBarcodesDetailsViewBranchIdByBarcode(Integer branchId, List<String> barcodeList) {

        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<ItemsBarcodesDetailsView> list = new ArrayList<>();
        StringBuilder query1 = new StringBuilder();
        StringBuilder query2 = new StringBuilder();
        query1.append(" select i from InvItem i where i.branchId.id = :branchId  ");
        query2.append(" select i from InvBarcode i where i.branchId.id = :branchId  ");
        if (barcodeList != null && !barcodeList.isEmpty()) {
            params.put("barcode", barcodeList);
            query1.append(" AND i.code in   :barcode ");
            query2.append(" AND i.code in   :barcode ");
        }
        List<InvItem> queryList = dao.findListByQuery(query1.toString(), params);
        List<InvBarcode> queryList2 = dao.findListByQuery(query2.toString(), params);

        for (InvItem invItem : queryList) {
            ItemsBarcodesDetailsView itemsBarcodesDetailsView = new ItemsBarcodesDetailsView();
            itemsBarcodesDetailsView.setBarcode(invItem.getCode());
            itemsBarcodesDetailsView.setItemId(invItem.getId());
            itemsBarcodesDetailsView.setCostAverage(invItem.getCostAverage());
            itemsBarcodesDetailsView.setName(invItem.getName());
            itemsBarcodesDetailsView.setNameEn(invItem.getNameen());
            itemsBarcodesDetailsView.setSellPrice(invItem.getSellPrice());
            itemsBarcodesDetailsView.setUnitId(invItem.getUnitId() == null ? null : invItem.getUnitId().getId());
            itemsBarcodesDetailsView.setWeight(invItem.getWeight());
            itemsBarcodesDetailsView.setHeight(invItem.getHeight());
            itemsBarcodesDetailsView.setAddon1(invItem.getAddon1() == null ? null : invItem.getAddon1().getName());
            itemsBarcodesDetailsView.setAddon2(invItem.getAddon2() == null ? null : invItem.getAddon2().getName());
            itemsBarcodesDetailsView.setPaintColor(invItem.getPaintColor() == null ? null : invItem.getPaintColor().getId());
            itemsBarcodesDetailsView.setUnitName(invItem.getUnitId().getName());
            itemsBarcodesDetailsView.setPaintColorName(invItem.getPaintColor() == null ? null : invItem.getPaintColor().getName());
            itemsBarcodesDetailsView.setScrewing(BigDecimal.ONE);
            itemsBarcodesDetailsView.setIsInventoryItem(invItem.getIsInventoryItem());
            list.add(itemsBarcodesDetailsView);
        }

        for (InvBarcode invBarcode : queryList2) {
            ItemsBarcodesDetailsView itemsBarcodesDetailsView = new ItemsBarcodesDetailsView();
            itemsBarcodesDetailsView.setBarcode(invBarcode.getCode());
            itemsBarcodesDetailsView.setItemId(invBarcode.getItemId().getId());
            itemsBarcodesDetailsView.setCostAverage(invBarcode.getItemId().getCostAverage());
            itemsBarcodesDetailsView.setName(invBarcode.getItemId().getName());
            itemsBarcodesDetailsView.setNameEn(invBarcode.getItemId().getNameen());
            itemsBarcodesDetailsView.setSellPrice(invBarcode.getPrice1());
            itemsBarcodesDetailsView.setUnitId(invBarcode.getUnitId() == null ? null : invBarcode.getUnitId().getId());
            itemsBarcodesDetailsView.setWeight(invBarcode.getWeight());
            itemsBarcodesDetailsView.setHeight(invBarcode.getHeight());
            itemsBarcodesDetailsView.setAddon1(invBarcode.getItemId().getAddon1() == null ? null : invBarcode.getItemId().getAddon1().getName());
            itemsBarcodesDetailsView.setAddon2(invBarcode.getItemId().getAddon2() == null ? null : invBarcode.getItemId().getAddon2().getName());
            itemsBarcodesDetailsView.setPaintColor(invBarcode.getPaintColor() == null ? null : invBarcode.getPaintColor().getId());
            itemsBarcodesDetailsView.setUnitName(invBarcode.getUnitId() == null ? null : invBarcode.getUnitId().getName());
            itemsBarcodesDetailsView.setPaintColorName(invBarcode.getPaintColor() == null ? null : invBarcode.getPaintColor().getName());
            itemsBarcodesDetailsView.setScrewing(invBarcode.getScrewing());
            itemsBarcodesDetailsView.setIsInventoryItem(invBarcode.getItemId() == null ? 1 : invBarcode.getItemId().getIsInventoryItem());
            list.add(itemsBarcodesDetailsView);
        }
        return list;
    }

    @Override
    public InvDetailDTO addInvUpdateDetailsDTONew(InvDetailDTO detailDTO, Integer invUpdateId, IsagUser isagUser) {
        StringBuilder error = null;
        if (detailDTO != null) {
            error = invGlobalService.validateSelectItem(detailDTO, error);

            if (error != null && !error.toString().isEmpty()) {
                detailDTO.setMsg(error.toString());
                return detailDTO;
            }
            InvUpdateDetail detail;

            detail = mapToEntity(detailDTO, invUpdateId, isagUser);
            detail = dao.updateEntity(detail);
            detailDTO.setId(detail.getId());
            detailDTO.setSerial(detail.getSerial());
        }

        return detailDTO;
    }

    @Override
    public List<InvDetailDTO> getAllInvUpdatesDetailFromInvTransferDetail(String invStripSerial, Integer branchId, Integer inventoryId, Date date, Boolean findAll, Boolean sellBuy) {
        List<InvDetailDTO> invdetailListAfterSummition = new ArrayList<>();
        StringBuilder itemIdString = new StringBuilder();
        StringBuilder itemIdS = new StringBuilder();
        itemIdString.append(0);
        itemIdS.append(0);
        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        params.put("inventoryId", inventoryId);
        StringBuilder query = new StringBuilder();
        query.append("SELECT d FROM InvStripDetail d WHERE d.invStripId.branchId.id = :branchId AND d.invStripId.inventoryId.id = :inventoryId AND d.invStripId.serial in ( ").append(invStripSerial).append(")");
        List<InvStripDetail> stripDetailList = dao.findListByQuery(query.toString(), params);
        List<InvDetailDTO> invdetailListBeforeSummition = returnListDTO(stripDetailList, branchId, inventoryId);

        Map<Integer, InvDetailDTO> map = new HashMap<>();
        for (InvDetailDTO detailDTO : invdetailListBeforeSummition) {
            if (map.containsKey(detailDTO.getItemId().getId())) {
                InvDetailDTO detail = map.get(detailDTO.getItemId().getId());
                detailDTO.setActualQuantity((detail.getActualQuantity().add(detailDTO.getActualQuantity())).stripTrailingZeros());
                map.put(detailDTO.getItemId().getId(), detailDTO);
            } else {
                map.put(detailDTO.getItemId().getId(), detailDTO);
                itemIdS.append(",").append(detailDTO.getItemId().getId());
            }
        }
        List<InvDetailDTO> result = new ArrayList(map.values());
        Map<Integer, BigDecimal> itemMap = quantityItemsStoreAddExitService.getAllQuantatyItemByinventory(inventoryId, itemIdS.toString(), false, date);
        for (InvDetailDTO dTO : result) {
            dTO.setAvailableQuantityRow(itemMap.get(dTO.getItemId().getId()));
            dTO.setOldQuantity(dTO.getAvailableQuantityRow().stripTrailingZeros());
            dTO.setOldQuantityBak(dTO.getAvailableQuantityRow().stripTrailingZeros());
            dTO.setCostAvarage(dTO.getItemId().getCostAverage().stripTrailingZeros());
            dTO.setTotalQuantityCost(dTO.getCostAvarage().multiply(dTO.getActualQuantity()).stripTrailingZeros());
            dTO.setId(null);
            dTO.setSerial(null);
            itemIdString.append(",").append(dTO.getItemId().getId());
            invdetailListAfterSummition.add(dTO);
        }

        if (findAll) {
            List<InvItem> itemList = dao.findListByQuery("SELECT d FROM InvItem d WHERE d.id not in ( " + itemIdString + " ) ");
            if (itemList != null && !itemList.isEmpty()) {
                StringBuilder itemIdList = new StringBuilder();
                itemIdList.append(0);
                for (InvItem item : itemList) {
                    itemIdList.append(",").append(item.getId());
                }
                addRemainItems(inventoryId, itemIdList, invdetailListBeforeSummition, invdetailListAfterSummition, sellBuy, date,branchId);
            }
        }

        return invdetailListAfterSummition;
    }
    
    public void addRemainItems(Integer inventoryId, StringBuilder itemIdString, List<InvDetailDTO> invdetailListBeforeSummition, List<InvDetailDTO> invdetailListAfterSummition, Boolean sellBuy, Date date,Integer branchId) {
        StringBuilder builder = new StringBuilder();
        builder.append("select  IDV.cost_average , IDV.item_id ,IDV.code  ,IDV.itemName,IDV.supplierName \n"
                + "from ( ");
        builder.append(quantityItemsStoreAddExitService.createSql(sellBuy, null, itemIdString.toString(), Utility.formateDateTo(date), inventoryId));
        builder.append("     ) IDV     ");
        builder.append("        group by IDV.item_id");
        List<InvDetailDTO> result2 = new ArrayList<>();
        List<Object[]> res2 = dao.executeNativeQuery(builder.toString());
        List<String> barcodeList = new ArrayList<>();
        StringBuilder invItemId = null;
        Map<Integer, InvDetailDTO> map2 = new HashMap<>();
        for (Object[] object : res2) {
            InvDetailDTO dto = new InvDetailDTO();
            barcodeList.add((String) object[2]);
            dto.setItemCode((String) object[2]);
            if(dto.getItemCode().equals("1169")){
                System.err.println("----");
            }
            dto.setItemName((String) object[3]);
            dto.setSupplierName((String) object[4]);
            dto.setActualQuantity(BigDecimal.ZERO);
            InvItemDTO invItemDTO = new InvItemDTO();
            invItemDTO.setId((Integer) object[1]);
            invItemDTO.setCode((String) object[2]);
            invItemDTO.setName((String) object[3]);
            invItemDTO.setCostAverage((BigDecimal) object[0]);
            dto.setItemId(invItemDTO);
            ItemsBarcodesDetailsView itemsBarcodesDetailsView = new ItemsBarcodesDetailsView();
            itemsBarcodesDetailsView.setItemId((Integer) object[1]);
            itemsBarcodesDetailsView.setBarcode((String) object[2]);
            itemsBarcodesDetailsView.setName((String) object[3]);
            dto.setItemsBarcodesDetail(itemsBarcodesDetailsView);
            dto.setIndex((Integer) object[1] + 10000000);
            if (map2.containsKey(dto.getItemId().getId())) {
                InvDetailDTO detail = map2.get(dto.getItemId().getId());
                dto.setActualQuantity(detail.getActualQuantity().add(dto.getActualQuantity()));
                map2.put(dto.getItemId().getId(), dto);
            } else {
                map2.put(dto.getItemId().getId(), dto);
            }
            if (invItemId == null) {
                invItemId = new StringBuilder();
                invItemId.append((Integer) object[1]);
            } else {
                invItemId.append(",").append((Integer) object[1]);
            }
            result2.add(dto);
        }

        List<InvDetailDTO> result22 = new ArrayList(map2.values());
         Map<Integer, BigDecimal> map = new HashMap<>();
        if(invItemId != null){
         map = quantityItemsStoreAddExitService.getAllQuantatyItemByinventory(inventoryId, invItemId.toString(), sellBuy, date);
        }
        Map<String, ItemsBarcodesDetailsView> barcodesDetailsViewMap = itemsBarcodesDetailsViewService.findItemsBarcodesDetailsViewBranchIdByBarcodeMap(branchId, barcodeList);

        for (InvDetailDTO dTO : result22) {
            if(dTO.getItemCode().equals("1003")){
                System.err.println("----");
            }
            dTO.setItemsBarcodesDetail(barcodesDetailsViewMap.get(dTO.getItemCode()));
            dTO.setItemsBarcodesDetailTrans(dTO.getItemsBarcodesDetail());
            dTO.setAvailableQuantityRow(map.get(dTO.getItemId().getId()));
            dTO.setOldQuantity(dTO.getAvailableQuantityRow());
            dTO.setOldQuantityBak(dTO.getAvailableQuantityRow());
            dTO.setCostAvarage(dTO.getItemId().getCostAverage());
            dTO.setTotalQuantityCost(dTO.getCostAvarage().multiply(dTO.getActualQuantity()).stripTrailingZeros());
            dTO.setId(null);
            invdetailListAfterSummition.add(dTO);
        }
    }

    private List<InvDetailDTO> returnListDTO(List<InvStripDetail> list, Integer branchId, Integer inventoryId) {
        List<InvDetailDTO> dTOList = new ArrayList<>();
        Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap = new HashMap<>();
        List<String> barcodeList = new ArrayList<>();
        for (InvDetailDTO entity : dTOList) {
            barcodeList.add(entity.getItemBarcode());
        }

        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = findItemsBarcodesDetailsViewBranchIdByBarcode(branchId, barcodeList);

        for (ItemsBarcodesDetailsView itemsBarcodesDetailsView : itemsBarcodesDetailsViewList) {
            itemsBarcodeMap.put(itemsBarcodesDetailsView.getBarcode(), itemsBarcodesDetailsView);
        }
        for (InvStripDetail entity : list) {
            dTOList.add(mapTODTO(entity, itemsBarcodeMap, inventoryId));
        }
        return dTOList;
    }

    private InvDetailDTO mapTODTO(InvStripDetail entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap, Integer inventoryId) {
        InvDetailDTO dTO = initMapToDTO(entity, itemsBarcodeMap, inventoryId);
        return dTO;
    }

    private InvDetailDTO initMapToDTO(InvStripDetail entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap, Integer inventoryId) {

        InvDetailDTO dto = new InvDetailDTO();

        dto.setId(entity.getId());
        dto.setSerial(entity.getSerial());

        ItemsBarcodesDetailsView barcodesDetailsView = itemsBarcodeMap.get(entity.getItemBarcode());
        dto.setItemsBarcodesDetail(barcodesDetailsView);
        dto.setItemsBarcodesDetailTrans(dto.getItemsBarcodesDetail());
        dto.setItemName(entity.getInvItemId().getName());
        dto.setItemCode(entity.getInvItemId().getCode());
        dto.setSupplierName(entity.getInvItemId().getSiteId() != null ? entity.getInvItemId().getSiteId().getName() : "");

        if (entity.getUnitId() != null) {
            SymbolDTO unitDTO = new SymbolDTO();
            unitDTO.setId(entity.getUnitId().getId());
            unitDTO.setName(entity.getUnitId().getName());
            unitDTO.setSerial(entity.getUnitId().getSerial());
            dto.setUnitName(entity.getUnitId().getName());
            dto.setUnitId(unitDTO);
        }

        dto.setIndex(entity.getId());
        dto.setCreatedDate(dto.getCreatedDate());
        dto.setCreatedBy(entity.getCreatedBy().getId());

        dto.setActualQuantity(entity.getActualAmount());

        if (entity.getInvItemId() != null) {
            InvItemDTO invItemDTO = new InvItemDTO();
            invItemDTO.setId(entity.getInvItemId().getId());
            invItemDTO.setName(entity.getInvItemId().getName());
            invItemDTO.setCode(entity.getInvItemId().getCode());
            invItemDTO.setLastCost(entity.getInvItemId().getCostAverage());
            dto.setItemId(invItemDTO);

        }

        dto.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dto.setCreatedDate(entity.getCreationDate());

        dto.setCompanyId(entity.getCompanyId() != null ? entity.getCompanyId().getId() : null);

        return dto;
    }

    @Override
    public List<InvDetailDTO> addInvUpdateDetailsDTONewList(List<InvDetailDTO> detailDTOList, Integer invUpdateId, IsagUser isagUser) {
        StringBuilder error = null;
        List<InvDetailDTO> list = new ArrayList<>();
        for (InvDetailDTO detailDTO : detailDTOList) {
            error = invGlobalService.validateSelectItem(detailDTO, error);

            if (error != null && !error.toString().isEmpty()) {
                detailDTO.setMsg(error.toString());
                return null;
            }
            InvUpdateDetail detail;

            detail = mapToEntity(detailDTO, invUpdateId, isagUser);
            detail = dao.updateEntity(detail);
            detailDTO.setId(detail.getId());
            detailDTO.setSerial(detail.getSerial());
            list.add(detailDTO);
        }

        return list;
    }

}
