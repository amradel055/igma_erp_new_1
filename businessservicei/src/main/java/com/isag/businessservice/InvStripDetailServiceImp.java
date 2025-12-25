package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.define.ScreenNameClassEnum;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvInvoiceDTO;
import com.isag.dto.InvItemDTO;
import com.isag.dto.InvStripDTO;
import com.isag.dto.InvStripDetailDTO;
import com.isag.dto.QuantityItemsStoreDTO;
import com.isag.dto.SymbolDTO;
import com.isag.entity.InvItem;
import com.isag.entity.InvStrip;
import com.isag.entity.InvStripDetail;
import com.isag.entity.IsagCompany;
import com.isag.entity.IsagUser;
import com.isag.views.ItemsBarcodesDetailsView;
import java.math.BigDecimal;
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
public class InvStripDetailServiceImp implements InvStripDetailService{
    @EJB
    private GenericDAO dao;
    @EJB
    ItemsBarcodesDetailsViewService itemsBarcodesDetailsViewService;
    @EJB
    InvGlobalService invGlobalService;
    @EJB
    GenericService genericService;


    @Override
    public void addInvStripDetails(InvStripDetail details) {
        dao.saveEntity(details);
    }

    @Override
    public void deleteInvStripDetails(InvStripDetail details) {
        dao.deleteEntity(details);
    }

    @Override
    public InvStripDetail updateInvStripDetails(InvStripDetail details) {
        return dao.updateEntity(details);
    }

    @Override
    public List<InvStripDetail> getAllInvStripDetails() {
        return dao.findAll(InvStripDetail.class);
    }

    @Override
    public List<InvStripDetail> getAllInvStripDetails(Integer id) {
        Map<String, Object> params = new HashMap();
        params.put("invStrip", id);
        return dao.findListByQuery("SELECT d FROM InvStripDetail d WHERE d.invStripId.id =:invStrip", params);
    }
    
    @Override
    public List<InvDetailDTO> getAllInvTransferDetailsByInvPurchaseInvoiceIdDTO(InvInvoiceDTO invInvoiceDTO, Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("invStrip", invInvoiceDTO.getId());
        List<InvStripDetail> details = dao.findListByQuery("SELECT e FROM InvStripDetail e WHERE e.invStripId.id = :invStrip", params);
        return returnListDTO(details, branchId, invInvoiceDTO);
    }
    
    private List<InvDetailDTO> returnListDTO(List<InvStripDetail> list, Integer branchId, InvInvoiceDTO invPurchaseInvoiceDTO) {
        List<InvDetailDTO> dTOList = new ArrayList<>();
        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = itemsBarcodesDetailsViewService.findItemsBarcodesDetailsViewBranchId(branchId);
        Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap = new HashMap<>();
        for (ItemsBarcodesDetailsView itemsBarcodesDetailsView : itemsBarcodesDetailsViewList) {
            itemsBarcodeMap.put(itemsBarcodesDetailsView.getBarcode(), itemsBarcodesDetailsView);
        }
        for (InvStripDetail entity : list) {
            dTOList.add(mapTODTO(entity, itemsBarcodeMap, invPurchaseInvoiceDTO));
        }
        return dTOList;
    }

    private InvDetailDTO mapTODTO(InvStripDetail entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap, InvInvoiceDTO invPurchaseInvoiceDTO) {
        InvDetailDTO dTO = initMapToDTO(entity, itemsBarcodeMap, invPurchaseInvoiceDTO);
        return dTO;
    }

    private InvDetailDTO initMapToDTO(InvStripDetail entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap, InvInvoiceDTO invInvoiceDTO) {

        InvDetailDTO dTO = new InvDetailDTO();
        dTO = invGlobalService.fillItemDetail(dTO, itemsBarcodeMap,
                    entity.getId(), entity.getSerial(), null, BigDecimal.ZERO,
                    BigDecimal.ZERO, entity.getBookBalance(), 0, (entity.getInvStripId() != null ? entity.getInvStripId().getId() : null),
                    BigDecimal.ZERO, BigDecimal.ZERO, entity.getId(), entity.getCreationDate(), entity.getCreatedBy().getId(),
                    entity.getItemBarcode(), BigDecimal.ZERO, entity.getInvItemId().getId(), BigDecimal.ZERO, 
                    null, null, null,entity.getInvItemId().getIsInventoryItem(),entity.getActualAmount(),BigDecimal.ZERO
                    ,BigDecimal.ZERO,BigDecimal.ZERO,BigDecimal.ZERO,BigDecimal.ZERO,BigDecimal.ZERO,BigDecimal.ZERO,BigDecimal.ZERO,BigDecimal.ZERO,BigDecimal.ZERO,BigDecimal.ZERO,BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO);
        dTO = invGlobalService.calculateDetailTotalsRow(dTO, invInvoiceDTO,true);        
        dTO.setRealQuantity(dTO.getQuantity().multiply(dTO.getScrewing()));
        dTO.setCostAvarage(entity.getInvItemId().getCostAverage());
        return dTO;
    }
    
    @Override
    public void deleteInvTransferDetailListDTO(List<InvDetailDTO> invDetailDTOList) {
        if (invDetailDTOList != null && !invDetailDTOList.isEmpty()) {
            for (InvDetailDTO detailDTO : invDetailDTOList) {
                if (detailDTO.getId() != null) {
                    InvStripDetail detail = new InvStripDetail();
                    detail.setId(detailDTO.getId());
                    dao.deleteEntity(detail);
                }
            }
        }

    }
    
     @Override
    public String addInvStripDetailsDTO(List<InvDetailDTO> invPurchaseInvoiceDetailList, InvInvoiceDTO invInvoiceDTO,ScreenNameClassEnum screenNameClassEnum,  IsagUser isagUser) {
        String error = null;
        if (invPurchaseInvoiceDetailList != null && !invPurchaseInvoiceDetailList.isEmpty()) {
            error = invGlobalService.validateSave(invPurchaseInvoiceDetailList, invInvoiceDTO.getInvInventoryId().getId(), screenNameClassEnum, 
                    invInvoiceDTO.getInventorySetupDTO().getNegativeSell(),(invInvoiceDTO.getLoadedSerial() != null),
                    invInvoiceDTO.getInventorySetupDTO().getSellBuy(),invInvoiceDTO.getSupplierInvoiceNumber());
            if (error != null && !error.isEmpty()) {
                return error;
            }
            InvStripDetail detail;
            for (InvDetailDTO detailDTO : invPurchaseInvoiceDetailList) {

                detail = mapToEntity(detailDTO, invInvoiceDTO.getId(), isagUser);
                dao.updateEntity(detail);
            }
        }

        return error;
    }
    
    private InvStripDetail mapToEntity(InvDetailDTO dTO, Integer invStripId, IsagUser isagUser) {
        InvStripDetail entity = new InvStripDetail();

        entity.setSerial(dTO.getSerial());
        entity.setActualAmount(dTO.getActualQuantity());
        entity.setItemBarcode(dTO.getItemBarcode());
        entity.setBookBalance(dTO.getAvailableQuantityRow());
        
        InvStrip invStrip = new InvStrip();
        invStrip.setId(invStripId);
        entity.setInvStripId(invStrip);


        if (dTO.getItemsBarcodesDetail() != null || dTO.getItemsBarcodesDetailTrans() != null) {
            InvItem invItem = new InvItem();
            invItem.setId(dTO.getItemsBarcodesDetail() != null ? dTO.getItemsBarcodesDetail().getItemId() : dTO.getItemsBarcodesDetailTrans().getItemId());
            entity.setInvItemId(invItem);
            entity.setItemBarcode(dTO.getItemsBarcodesDetail() != null ? dTO.getItemsBarcodesDetail().getBarcode() : dTO.getItemsBarcodesDetailTrans().getBarcode());
        }

        
        if (entity.getUnitId() != null) {
            SymbolDTO unitDTO = new SymbolDTO();
            unitDTO.setId(entity.getUnitId().getId());
            unitDTO.setName(entity.getUnitId().getName());
            unitDTO.setSerial(entity.getUnitId().getSerial());
            dTO.setUnitId(unitDTO);
        }
        
        
        
        
        if (dTO.getId() == null) {
            if (entity.getSerial() == null) {
                Map<String, Object> params = new HashMap<>();
                params.put("invStripId", invStripId);
                Integer max = genericService.getMaxGenericSerialForDetail(InvStripDetail.class, "invStripId", invStripId);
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
    public List<InvStripDetailDTO> getAllInvStripDetailsDTO(Integer id, IsagUser isagUser) {
        Map<String, Object> params = new HashMap();
        params.put("invStrip", id);
        List<InvStripDetail> details = dao.findListByQuery("SELECT d FROM InvStripDetail d WHERE d.invStripId.id =:invStrip", params);
        return mapToDTOList(details, isagUser);

    }

    @Override
    public List<InvDetailDTO> getAllInvStripDetailsDTOASINVDEtail(Integer id, IsagUser isagUser) {
        Map<String, Object> params = new HashMap();
        params.put("invStrip", id);
        List<InvStripDetail> details = dao.findListByQuery("SELECT d FROM InvStripDetail d WHERE d.invStripId.id =:invStrip", params);
        return mapToDTOListInvDetail(details, isagUser);

    }

    
    public List<InvStripDetailDTO> mapToDTOList(List<InvStripDetail> invStripDetailList, IsagUser isagUser) {
        List<InvStripDetailDTO> invStripDetailDTOList = new ArrayList<>();
        for (InvStripDetail invStripDetail : invStripDetailList) {
            invStripDetailDTOList.add(mapToDTO(invStripDetail));
        }
        return invStripDetailDTOList;
    }

    public List<ItemsBarcodesDetailsView> findItemBarcodeDetails(List<InvStripDetail> list, Integer branchId) {
        List<String> barcodeList = new ArrayList<>();
        for (InvStripDetail entity : list) {
            barcodeList.add(entity.getItemBarcode());
        }
        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = findItemsBarcodesDetailsViewBranchIdByBarcode(branchId, barcodeList);
        return itemsBarcodesDetailsViewList;
    }
    
    public List<ItemsBarcodesDetailsView> findItemsBarcodesDetailsViewBranchIdByBarcode(Integer branchId, List<String> barcodeList) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<ItemsBarcodesDetailsView> list = new ArrayList<>();
        StringBuilder query1 = new StringBuilder();
        query1.append(" select i from InvItem i where i.branchId.id = :branchId  ");
        if (barcodeList != null && !barcodeList.isEmpty()) {
            params.put("barcode", barcodeList);
            query1.append(" AND i.code in   :barcode ");
        }
        List<InvItem> queryList = dao.findListByQuery(query1.toString(), params);

        for (InvItem invItem : queryList) {
            ItemsBarcodesDetailsView itemsBarcodesDetailsView = new ItemsBarcodesDetailsView();
            itemsBarcodesDetailsView.setBarcode(invItem.getCode());
            itemsBarcodesDetailsView.setItemId(invItem.getId());
            itemsBarcodesDetailsView.setCostAverage(invItem.getCostAverage());
            itemsBarcodesDetailsView.setName(invItem.getName());
            itemsBarcodesDetailsView.setNameEn(invItem.getNameen());
            itemsBarcodesDetailsView.setSellPrice(invItem.getSellPrice());
            itemsBarcodesDetailsView.setUnitId(invItem.getUnitId() == null ? null : invItem.getUnitId().getId());
            itemsBarcodesDetailsView.setUnitName(invItem.getUnitId().getName());
            list.add(itemsBarcodesDetailsView);
        }

        return list;
    }
    
    public List<InvDetailDTO> mapToDTOListInvDetail(List<InvStripDetail> invStripDetailList, IsagUser isagUser) {
        List<InvDetailDTO> invStripDetailDTOList = new ArrayList<>();
        Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap = new HashMap<>();//        }
        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = findItemBarcodeDetails(invStripDetailList, isagUser.getBranchId().getId());

        for (ItemsBarcodesDetailsView itemsBarcodesDetailsView : itemsBarcodesDetailsViewList) {
            itemsBarcodeMap.put(itemsBarcodesDetailsView.getBarcode(), itemsBarcodesDetailsView);
        }

        for (InvStripDetail invStripDetail : invStripDetailList) {
            invStripDetailDTOList.add(mapToDTOInvDetail(invStripDetail, itemsBarcodeMap));
        }
        return invStripDetailDTOList;
    }
    
    
    
    public InvDetailDTO mapToDTOInvDetail(InvStripDetail entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap) {

        InvDetailDTO dto = new InvDetailDTO();

        dto.setId(entity.getId());
        dto.setSerial(entity.getSerial());

        ItemsBarcodesDetailsView barcodesDetailsView = itemsBarcodeMap.get(entity.getItemBarcode());
        dto.setItemsBarcodesDetail(barcodesDetailsView);
        dto.setItemsBarcodesDetailTrans(dto.getItemsBarcodesDetail());
        dto.setItemName(entity.getInvItemId().getName());
        dto.setItemCode(entity.getInvItemId().getCode());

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
//        dto.setWasalate(entity.getWasalate());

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

    public InvStripDetailDTO mapToDTO(InvStripDetail invStripDetail) {

        InvStripDetailDTO invStripDetailDTO = new InvStripDetailDTO();

        invStripDetailDTO.setId(invStripDetail.getId());
        invStripDetailDTO.setActualAmount(invStripDetail.getActualAmount());
        invStripDetailDTO.setBookBalance(invStripDetail.getBookBalance());
        invStripDetailDTO.setDifference(invStripDetail.getDifference());
        invStripDetailDTO.setIndex(invStripDetail.getId());
        invStripDetailDTO.setSerial(invStripDetail.getSerial());
        if (invStripDetail.getInvStripId() != null) {
            InvStripDTO invStripDTO = new InvStripDTO();
            invStripDTO.setId(invStripDetail.getInvStripId().getId());
            invStripDetailDTO.setInvStripId(invStripDTO);
        }

        if (invStripDetail.getInvItemId() != null) {
            InvItemDTO invItemDTO = new InvItemDTO();
            invItemDTO.setId(invStripDetail.getInvItemId().getId());
            invItemDTO.setName(invStripDetail.getInvItemId().getName());
            invItemDTO.setCode(invStripDetail.getInvItemId().getCode());
            invStripDetailDTO.setInvItemId(invItemDTO);

        }

        invStripDetailDTO.setCreatedBy(invStripDetail.getCreatedBy() != null ? invStripDetail.getCreatedBy().getId() : null);
        invStripDetailDTO.setCreatedDate(invStripDetail.getCreationDate());

        invStripDetailDTO.setCompanyId(invStripDetail.getCompanyId() != null ? invStripDetail.getCompanyId().getId() : null);

        return invStripDetailDTO;
    }

    public InvStripDetail mapToEntity(InvStripDetailDTO invStripDetailDTO, IsagUser isagUser) {

        InvStripDetail invStripDetail = new InvStripDetail();

        invStripDetail.setId(invStripDetailDTO.getId());
        invStripDetail.setActualAmount(invStripDetailDTO.getActualAmount());
        invStripDetail.setBookBalance(invStripDetailDTO.getBookBalance());
        invStripDetail.setDifference(invStripDetailDTO.getDifference());
        invStripDetail.setSerial(invStripDetailDTO.getSerial());
        if (invStripDetailDTO.getInvStripId() != null) {
            InvStrip invStrip = new InvStrip();
            invStrip.setId(invStripDetailDTO.getInvStripId().getId());
            invStripDetail.setInvStripId(invStrip);
        }

        if (invStripDetailDTO.getInvItemId() != null) {
            InvItem invItem = new InvItem();
            invItem.setId(invStripDetailDTO.getInvItemId().getId());
            invItem.setName(invStripDetailDTO.getInvItemId().getName());
            invItem.setCode(invStripDetailDTO.getInvItemId().getCode());
            invStripDetail.setInvItemId(invItem);
        }

        if (invStripDetailDTO.getCreatedBy() != null) {
            IsagUser user = new IsagUser();
            user.setId(invStripDetailDTO.getCreatedBy());
            invStripDetail.setCreatedBy(user);
            invStripDetail.setCreationDate(invStripDetailDTO.getCreatedDate());
            invStripDetail.setModifiedBy(isagUser);
            invStripDetail.setModificationDate(new Date());
            if (invStripDetailDTO.getCompanyId() != null) {
                IsagCompany company = new IsagCompany();
                company.setId(invStripDetailDTO.getCompanyId());
                invStripDetail.setCompanyId(company);
            }

        } else {
            invStripDetail.setCreatedBy(isagUser);
            invStripDetail.setCreationDate(new Date());
            invStripDetail.setCompanyId(isagUser.getCompanyId());

        }
        return invStripDetail;
    }
    
    @Override
    public List<InvStripDetailDTO> mapToDTOList1(List<QuantityItemsStoreDTO> quantityItemsStoreList, InvStripDTO invStrip, IsagUser isagUser) {
        List<InvStripDetailDTO> invStripDetailDTOList = new ArrayList<>();
        for (QuantityItemsStoreDTO quantityItemsStoreDTO : quantityItemsStoreList) {

            InvStripDetailDTO detailDTO = mapToDTO1(quantityItemsStoreDTO, invStrip);
            invStripDetailDTOList.add(detailDTO);
        }
        return invStripDetailDTOList;
    }
    
    public InvStripDetailDTO mapToDTO1(QuantityItemsStoreDTO quantityItemsStoreDTO, InvStripDTO invStrip) {
        InvStripDetailDTO invStripDetailDTO = new InvStripDetailDTO();
        invStripDetailDTO.setActualAmount(BigDecimal.ZERO);
        invStripDetailDTO.setBookBalance(quantityItemsStoreDTO.getQty());
        invStripDetailDTO.setDifference(invStripDetailDTO.getActualAmount().subtract(invStripDetailDTO.getBookBalance()));

        InvItemDTO invItemDTO = new InvItemDTO();
        invItemDTO.setCode(quantityItemsStoreDTO.getItemCode());
        invItemDTO.setName(quantityItemsStoreDTO.getItemName());
        invItemDTO.setId(quantityItemsStoreDTO.getId());
        invStripDetailDTO.setInvItemId(invItemDTO);
        updateSummition(invStripDetailDTO, invStrip);
        return invStripDetailDTO;
    }
    
     @Override
    public InvStripDTO updateSummition(InvStripDetailDTO detailEntity, InvStripDTO invStrip) {
        invStrip.getTotalActualQuantity().add(detailEntity.getActualAmount() != null ? detailEntity.getActualAmount() : BigDecimal.ZERO);
        invStrip.getTotalBookBalance().add(detailEntity.getBookBalance() != null ? detailEntity.getBookBalance() : BigDecimal.ZERO);
        return invStrip;
    }
    
    @Override
    public InvDetailDTO addInvStripDetailsDTONew(InvDetailDTO invDetailDTO, Integer InvStripDetailId, IsagUser isagUser) {
        StringBuilder error = null;
        if (invDetailDTO != null && InvStripDetailId != null) {
            if (invDetailDTO.getItemsBarcodesDetail() == null && invDetailDTO.getItemsBarcodesDetailTrans() != null) {
                invDetailDTO.setItemsBarcodesDetail(invDetailDTO.getItemsBarcodesDetailTrans());
            } else if (invDetailDTO.getItemsBarcodesDetail() != null && invDetailDTO.getItemsBarcodesDetailTrans() == null) {
                invDetailDTO.setItemsBarcodesDetailTrans(invDetailDTO.getItemsBarcodesDetail());
            } else if (invDetailDTO.getItemsBarcodesDetail() == null && invDetailDTO.getItemsBarcodesDetailTrans() == null) {
                if (error == null) {
                    error = new StringBuilder();
                }
                error.append("\n يجب ادخال الصنف");
            }

            if (error != null && !error.toString().isEmpty()) {
                invDetailDTO.setMsg(error.toString());
                return invDetailDTO;
            }
            InvStripDetail detail;

            detail = mapToEntity(invDetailDTO, InvStripDetailId, isagUser);
            detail = dao.updateEntity(detail);
            invDetailDTO.setId(detail.getId());
            invDetailDTO.setSerial(detail.getSerial());
        }

        return invDetailDTO;
    }
    
    @Override
    public void deleteInvStripDetailDTO(InvDetailDTO invDetailDTO) {
        if (invDetailDTO != null && invDetailDTO.getId() != null) {
            InvStripDetail detail = new InvStripDetail();
            detail.setId(invDetailDTO.getId());
            dao.deleteEntity(detail);
        }

    }
}
