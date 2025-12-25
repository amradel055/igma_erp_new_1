/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.api.dto.ProWorkOrderDetailRecipeAPI;
import com.isag.bussinessservice.global.GlobalInventoryService;
import com.isag.core.GenericDAO;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvItemDTO;
import com.isag.dto.SymbolDTO;
import com.isag.entity.InvItem;
import com.isag.entity.IsagUser;
import com.isag.entity.ProWorkOrderDetail1;
import com.isag.entity.ProWorkOrderDetailRecipe;
import com.isag.entity.ProWorkOrderHead;
import com.isag.entity.Symbol;
import com.isag.views.ItemsBarcodesDetailsView;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;

import javax.ejb.Stateless;

/**
 *
 * @author WIN7
 */
@Stateless
public class ProWorkOrderDetailRecipeImplService implements ProWorkOrderDetaailRecipeService {

    @EJB
    private GenericDAO dao;
    @EJB
    GenericService genericService;
    @EJB
    GlobalInventoryService globalInventoryService;
    @EJB
    InvPurchaseInvoiceDetailsService invPurchaseInvoiceDetailsService;
    @EJB
    InvPurchaseInvoiceService_1 invPurchaseInvoiceService_1;
    @EJB
    QuantityItemsStoreByDateService quantityItemsStoreAddExitService;

    private ProWorkOrderDetailRecipe mapToEntity(InvDetailDTO dTO, IsagUser isagUser) {
        ProWorkOrderDetailRecipe entity = new ProWorkOrderDetailRecipe();
        entity.setId(dTO.getId());
        entity.setQuantity(dTO.getQuantity());
        InvItem invItem = new InvItem();
        invItem.setId(dTO.getItemsBarcodesDetail().getItemId());
        entity.setItemId(invItem);
        entity.setItemCode(dTO.getItemsBarcodesDetail().getBarcode());
        entity.setCost(dTO.getCost());
        Symbol symbol = new Symbol();
        symbol.setId(dTO.getItemsBarcodesDetail().getUnitId());
        entity.setSymbolId(symbol);
//        entity.setCostAvarage(dTO.getCostAvarage());

        if (dTO.getInvInvoiceId() != null) {
            ProWorkOrderDetail1 proWorkOrderDetail = new ProWorkOrderDetail1();
            proWorkOrderDetail.setId(dTO.getInvInvoiceId());
            entity.setProWorkOrderDetailId(proWorkOrderDetail);

            Map<String, Object> params = new HashMap<>();
            params.put("proWorkOrderHeadId", dTO.getInvInvoiceId());
            List<ProWorkOrderHead> details = dao.findListByQuery("SELECT e.proWorkOrderHeadId FROM ProWorkOrderDetail1 e WHERE e.id = :proWorkOrderHeadId ", params);
            ProWorkOrderHead proWorkOrderHead = details.get(0);
            entity.setCostAvarage(globalInventoryService.findCostAvarageForItemByDate(null, proWorkOrderHead.getBranchId().getId(), dTO.getItemsBarcodesDetail().getItemId(), proWorkOrderHead.getDate()));
        }

        if (dTO.getId() == null) {
            entity.setCreatedBy(isagUser);
            entity.setCreationDate(new Date());
        } else {
            IsagUser isagUser1 = new IsagUser();
            isagUser1.setId(dTO.getCreatedBy());
            entity.setCreatedBy(isagUser1);
            entity.setDeletedBy(dTO.getDeletedBy() != null ? isagUser1 : null);
            entity.setCreationDate(dTO.getCreatedDate());
            entity.setId(dTO.getId());
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser1);
            entity.setDeletionDate(dTO.getDeletedDate() != null ? new Date() : null);
        }
        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());
        return entity;
    }

    private ProWorkOrderDetailRecipe mapToEntityABI(ProWorkOrderDetailRecipeAPI dTO, Integer detailId, IsagUser isagUser) {
        ProWorkOrderDetailRecipe entity = new ProWorkOrderDetailRecipe();
        entity.setId(dTO.getId());
        entity.setQuantity(dTO.getQyantity());

        if (dTO.getItemIdRecipe() != null) {
            InvItem invItem = new InvItem();
            invItem.setId(dTO.getItemIdRecipe());
            entity.setItemId(invItem);

        }
        entity.setItemCode(dTO.getCode());
        entity.setCost(dTO.getCost());

        if (dTO.getUnitId() != null) {
            Symbol symbol = new Symbol();
            symbol.setId(dTO.getUnitId());
            entity.setSymbolId(symbol);

        }

        if (detailId  != null) {
            ProWorkOrderDetail1 proWorkOrderDetail = new ProWorkOrderDetail1();
            proWorkOrderDetail.setId(detailId);
            entity.setProWorkOrderDetailId(proWorkOrderDetail);

            Map<String, Object> params = new HashMap<>();
            params.put("proWorkOrderHeadId", detailId);
            List<ProWorkOrderHead> details = dao.findListByQuery("SELECT e.proWorkOrderHeadId FROM ProWorkOrderDetail1 e WHERE e.id = :proWorkOrderHeadId ", params);
            ProWorkOrderHead proWorkOrderHead = details.get(0);
            entity.setCostAvarage(globalInventoryService.findCostAvarageForItemByDate(null, proWorkOrderHead.getBranchId().getId(), dTO.getItemIdRecipe(), proWorkOrderHead.getDate()));
        }

        if (dTO.getId() == null) {
            entity.setCreatedBy(isagUser);
            entity.setCreationDate(new Date());
        } else {
            IsagUser isagUser1 = new IsagUser();
            entity.setCreatedBy(isagUser1);
            entity.setId(dTO.getId());
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser1);
        }
        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());
        return entity;
    }

    private InvDetailDTO mapToDTO(ProWorkOrderDetailRecipe entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap) {
        InvDetailDTO dto = new InvDetailDTO();
//        dto.setId(entity.getId());
//        dto.setIndex(entity.getId());
//        dto.setQuantity(entity.getQuantity());
//        InvItemDTO invItemDTO = new InvItemDTO();
//        invItemDTO.setId(entity.getItemId().getId());
//        dto.setItemId(invItemDTO);
//        dto.setItemCode(entity.getItemCode());
//        SymbolDTO symbolDTO = new SymbolDTO();
//        symbolDTO.setId(entity.getSymbolId().getId());
//        dto.setUnitId(symbolDTO);

        dto.setCost(entity.getCost());
        dto.setSerial(entity.getSerial());

        if (entity.getProWorkOrderDetailId() != null) {
            dto.setInvInvoiceId(entity.getProWorkOrderDetailId().getId());
        }

        dto.setId(entity.getId());
        dto.setIndex(entity.getId());
        dto.setQuantity(entity.getQuantity());
        dto.setScrewing(entity.getScrewing());
        dto.setQuantityOfUnit(entity.getQuantity());
        dto.setSerial(entity.getSerial());
        InvItemDTO invItemDTO = new InvItemDTO();
        invItemDTO.setId(entity.getItemId().getId());
        dto.setItemId(invItemDTO);
        dto.setItemCode(entity.getItemCode());
        SymbolDTO symbolDTO = new SymbolDTO();
        symbolDTO.setId(entity.getSymbolId().getId());
        dto.setUnitId(symbolDTO);

        if (entity.getItemId() != null && entity.getItemCode() != null && !entity.getItemCode().isEmpty()) {
            ItemsBarcodesDetailsView barcodesDetailsView = itemsBarcodeMap.get(entity.getItemCode());
            dto.setItemsBarcodesDetail(barcodesDetailsView);
            dto.setItemsBarcodesDetailTrans(dto.getItemsBarcodesDetail());
            dto.setItemName(dto.getItemsBarcodesDetail() != null ? dto.getItemsBarcodesDetail().getName() : "");
            dto.setItemCode(dto.getItemsBarcodesDetail() != null ? dto.getItemsBarcodesDetail().getBarcode() : null);
            dto.setScrewing(entity.getScrewing());
        }

        if (entity.getSymbolId() != null) {
            SymbolDTO unitDTO = new SymbolDTO();
            unitDTO.setId(entity.getSymbolId().getId());
            unitDTO.setName(entity.getSymbolId().getName());
            unitDTO.setSerial(entity.getSymbolId().getSerial());
            dto.setUnitName(entity.getSymbolId().getName());
            dto.setUnitId(unitDTO);
        }

        dto.setDeletedDate(entity.getDeletionDate());
        dto.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        dto.setBranchId(entity.getBranchId() != null ? entity.getBranchId().getId() : null);
        dto.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dto.setCreatedDate(entity.getCreationDate());
        dto.setCompanyId(entity.getCompanyId().getId() != null ? entity.getCompanyId().getId() : null);
        dto.setCreatedByName(entity.getCreatedBy() != null ? entity.getCreatedBy().getName() : null);

        return dto;
    }

    private List<InvDetailDTO> returnListDTO(List<ProWorkOrderDetailRecipe> list, Integer branchId) {
        List<InvDetailDTO> proWorkOrderDetailRecipeDTOList = new ArrayList<>();
        Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap = new HashMap<>();
        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = invPurchaseInvoiceDetailsService.findItemBarcodeDetails(list, branchId);

        for (ItemsBarcodesDetailsView itemsBarcodesDetailsView : itemsBarcodesDetailsViewList) {
            itemsBarcodeMap.put(itemsBarcodesDetailsView.getBarcode(), itemsBarcodesDetailsView);
        }
        for (ProWorkOrderDetailRecipe entity : list) {
            proWorkOrderDetailRecipeDTOList.add(mapToDTO(entity, itemsBarcodeMap));
        }
        return proWorkOrderDetailRecipeDTOList;
    }

//    @Override
//    public List<InvDetailDTO> getProWorkOrderDetailRecipeDtoListByItem(Integer itemId, Integer branchId) {
//        Map<String, Object> params = new HashMap<>();
//        params.put("itemId", itemId);
//        List<ProWorkOrderDetailRecipe> details = dao.findListByQuery("SELECT e FROM ProWorkOrderDetailRecipe e WHERE e.itemId.id = :itemId ", params);
//        List<InvDetailDTO> detailsdto = returnListDTO(details);
//        return detailsdto;
//    }
    @Override
    public List<InvDetailDTO> getProWorkOrderDetailRecipeDtoListByproWorkOrderDetailId(Integer proWorkOrderDetailId, Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("proWorkOrderDetailId", proWorkOrderDetailId);
        List<ProWorkOrderDetailRecipe> details = dao.findListByQuery("SELECT e FROM ProWorkOrderDetailRecipe e WHERE e.proWorkOrderDetailId.id = :proWorkOrderDetailId AND e.deletedBy IS NULL", params);
        List<InvDetailDTO> detailsdto = returnListDTO(details, branchId);
        return detailsdto;
    }

    @Override
    public void Save(List<InvDetailDTO> invDetailDTOs, IsagUser isagUser) {
        for (InvDetailDTO invDetailDTO : invDetailDTOs) {
            ProWorkOrderDetailRecipe proWorkOrderDetailRecipe = mapToEntity(invDetailDTO, isagUser);
            dao.updateEntity(proWorkOrderDetailRecipe);
        }
    }

    @Override
    public InvDetailDTO saveDetaiLDetail(InvDetailDTO invDetailDTO, Date date, Integer inventoryId, Boolean sellBuy, Boolean isdetail, IsagUser isagUser) {
        ProWorkOrderDetailRecipe proWorkOrderDetailRecipe = mapToEntity(invDetailDTO, isagUser);
        if (invDetailDTO.getId() == null) {
            Integer serial = genericService.getMaxGenericSerialForDetail(ProWorkOrderDetailRecipe.class, "proWorkOrderDetailId", invDetailDTO.getInvInvoiceId());
            proWorkOrderDetailRecipe.setSerial(serial);
        }
        if (isdetail) {
            setInitData(proWorkOrderDetailRecipe, invDetailDTO);
        } else {
            BigDecimal quantity = new BigDecimal((quantityItemsStoreAddExitService.getQuantatyItemByinventory(null, invDetailDTO.getItemsBarcodesDetail().getItemId().toString(), sellBuy, null)).setScale(3, BigDecimal.ROUND_UP).stripTrailingZeros().toPlainString());

            if (quantity.compareTo(invDetailDTO.getQuantity().multiply(invDetailDTO.getScrewing())) != -1) {
                proWorkOrderDetailRecipe.setCostAvarage(globalInventoryService.findCostAvarageForItemByDate(null, isagUser.getBranchId().getId(), invDetailDTO.getItemsBarcodesDetail().getItemId(), date));

                setInitData(proWorkOrderDetailRecipe, invDetailDTO);
            } else {
                invDetailDTO.setMsg("كميه الصنف" + invDetailDTO.getItemsBarcodesDetail().getBarcode() + " > " + invDetailDTO.getItemsBarcodesDetail().getName() + " > " + " غير متاحه بالمخزن");
                dao.rollbackQuery();
            }
        }

        return invDetailDTO;
    }

    private void setInitData(ProWorkOrderDetailRecipe proWorkOrderDetailRecipe, InvDetailDTO invDetailDTO) {
        proWorkOrderDetailRecipe = dao.updateEntity(proWorkOrderDetailRecipe);
        invDetailDTO.setId(proWorkOrderDetailRecipe.getId());
        invDetailDTO.setSerial(proWorkOrderDetailRecipe.getSerial());
        invDetailDTO.setCostAvarage(proWorkOrderDetailRecipe.getCostAvarage());
    }

    @Override
    public void delete(Integer id, IsagUser isagUser) {
        ProWorkOrderDetailRecipe proWorkOrderDetailRecipe = new ProWorkOrderDetailRecipe();
        proWorkOrderDetailRecipe.setId(id);     //        proWorkOrderDetailRecipe.setDeletedBy(isagUser);
//        proWorkOrderDetailRecipe.setDeletionDate(new Date());
//        dao.updateEntity(proWorkOrderDetailRecipe);
        dao.deleteEntity(proWorkOrderDetailRecipe);
    }

    @Override
    public void deleteByHeaderId(Integer id) {
        Map<String, Object> params = new HashMap();
        params.put("id", id);
        dao.executeDeleteQuery("delete from ProWorkOrderDetailRecipe d WHERE d.proWorkOrderDetailId.id=" + id);

    }

    @Override
    public void SaveRecipeApi(List<ProWorkOrderDetailRecipeAPI> proWorkOrderDetailRecipeAPIList, Integer detailId, IsagUser isagUser) {
        for (ProWorkOrderDetailRecipeAPI detailRecipeAPI : proWorkOrderDetailRecipeAPIList) {
            ProWorkOrderDetailRecipe proWorkOrderDetailRecipe = mapToEntityABI(detailRecipeAPI, detailId, isagUser);
            dao.updateEntity(proWorkOrderDetailRecipe);
        }
    }

}
