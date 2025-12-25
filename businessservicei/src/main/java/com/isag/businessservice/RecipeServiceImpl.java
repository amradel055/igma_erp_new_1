/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.api.dto.ProWorkOrderDetailRecipeAPI;
import com.isag.core.GenericDAO;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvItemDTO;
import com.isag.dto.SymbolDTO;
import com.isag.entity.InvItem;
import com.isag.entity.IsagUser;
import com.isag.entity.Recipe;
import com.isag.entity.Symbol;
import com.isag.views.ItemsBarcodesDetailsView;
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
public class RecipeServiceImpl implements RecipeService {

    @EJB
    private GenericDAO dao;
    @EJB
    InvPurchaseInvoiceDetailsService invPurchaseInvoiceDetailsService;
    @EJB
    GenericService genericService;

    @EJB
    private QuantityItemsStoreByDateService quantityItemsStoreAddExitService;

    private Recipe mapToEntity(InvDetailDTO dTO, IsagUser isagUser) {
        Recipe entity = new Recipe();
        entity.setId(dTO.getId());
        entity.setSerial(dTO.getSerial());
        entity.setQuantity(dTO.getQuantity());
        entity.setScrewing(dTO.getScrewing());
        entity.setNaturalLoss(dTO.getNaturalLoss());
        InvItem invItem = new InvItem();
        if (dTO.getItemsBarcodesDetail().getItemId() != null) {
            invItem.setId(dTO.getItemsBarcodesDetail().getItemId());
            entity.setItemId(invItem);
            entity.setItemCode(dTO.getItemsBarcodesDetail().getBarcode());
        }

        if (dTO.getItemMasterId().getId() != null) {
            InvItem invItemMaster = new InvItem();
            invItemMaster.setId(dTO.getItemMasterId().getId());
            entity.setItemMasterId(invItemMaster);
            entity.setItemCodeMaster(dTO.getItemMasterId().getCode());
        }

        if (dTO.getItemsBarcodesDetail().getUnitId() != null) {
            Symbol symbol = new Symbol();
            symbol.setId(dTO.getItemsBarcodesDetail().getUnitId());
            entity.setSymbolId(symbol);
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

    private InvDetailDTO mapToDTO(Recipe entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap) {
        InvDetailDTO dto = new InvDetailDTO();
        dto.setId(entity.getId());
        dto.setIndex(entity.getId());
        dto.setQuantity(entity.getQuantity());
        dto.setScrewing(entity.getScrewing());
        dto.setNaturalLoss(entity.getNaturalLoss());
        dto.setQuantityOfUnit(entity.getQuantity());
        dto.setSerial(entity.getSerial());
        dto.setCostAvarage(entity.getItemId().getCostAverage());

        if (entity.getItemId() != null) {
            InvItemDTO invItemDTO = new InvItemDTO();
            invItemDTO.setId(entity.getItemId().getId());
            dto.setItemId(invItemDTO);
        }
        if (entity.getItemMasterId() != null) {
            InvItemDTO invItemDTO1 = new InvItemDTO();
            invItemDTO1.setId(entity.getItemMasterId().getId());
            dto.setItemMasterId(invItemDTO1);
            dto.setItemCodeMaster(entity.getItemMasterId().getCode());
            dto.setItemCode(entity.getItemCode());
        }
        if (entity.getSymbolId() != null) {
            SymbolDTO symbolDTO = new SymbolDTO();
            symbolDTO.setId(entity.getSymbolId().getId());
            dto.setUnitId(symbolDTO);
        }

        if (entity.getItemMasterId() != null && entity.getItemMasterId().getCode() != null && !entity.getItemMasterId().getCode().isEmpty()) {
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

    private List<InvDetailDTO> returnListDTO(List<Recipe> list, Integer branchId) {
        List<InvDetailDTO> recibeDTOList = new ArrayList<>();
        Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap = new HashMap<>();
        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = invPurchaseInvoiceDetailsService.findItemBarcodeDetails(list, branchId);

        for (ItemsBarcodesDetailsView itemsBarcodesDetailsView : itemsBarcodesDetailsViewList) {
            itemsBarcodeMap.put(itemsBarcodesDetailsView.getBarcode(), itemsBarcodesDetailsView);
        }
        for (Recipe entity : list) {
            recibeDTOList.add(mapToDTO(entity, itemsBarcodeMap));
        }
        return recibeDTOList;
    }

    @Override
    public List<InvDetailDTO> getRecibeDtoListByItem(Integer branchId, Integer invItemMasterId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        params.put("invItemMasterId", invItemMasterId);
        List<Recipe> details = dao.findListByQuery("SELECT e FROM Recipe e WHERE e.branchId.id = :branchId AND e.itemMasterId.id = :invItemMasterId", params);
        List<InvDetailDTO> detailsdto = returnListDTO(details, branchId);
        return detailsdto;
    }

//    @Override
//    public List<InvDetailDTO> getRecibeDtoListByItemInProworkOrder(Integer branchId, Integer invItemMasterId,Integer inventoryId) {
//        List<InvDetailDTO> list = getRecibeDtoListByItem(branchId, invItemMasterId);
//        for(InvDetailDTO detailDTO : list){
//             detailDTO.setAvailableQuantityRow(new BigDecimal((quantityItemsStoreAddExitService.getQuantatyItemByinventory(inventoryId, detailDTO.getItemsBarcodesDetail().getItemId(), false, null)).setScale(3, BigDecimal.ROUND_UP).stripTrailingZeros().toPlainString()));
//            if ((detailDTO.getAvailableQuantityRow() == null || detailDTO.getAvailableQuantityRow().compareTo(BigDecimal.ZERO) < 1) && !sellNegative && !isEdit) {
//                detailDTO.setItemsBarcodesDetail(null);
//                detailDTO.setItemsBarcodesDetailTrans(null);
//                detailDTO.setQuantity(BigDecimal.ZERO);
//                detailDTO.setCost(BigDecimal.ZERO);
//                detailDTO.setMsg("الصنف لا يوجد به كمية بالمخزن");
//            }
//        }
//        return detailsdto;
//    }
    @Override
    public InvDetailDTO Save(InvDetailDTO recibeDTO, IsagUser isagUser) {
        Recipe entity = mapToEntity(recibeDTO, isagUser);
        if (recibeDTO.getSerial() == null) {
            Integer max = genericService.getMaxGenericSerialForDetail(Recipe.class, "itemMasterId", recibeDTO.getItemMasterId().getId());
            entity.setSerial(max);
        }
        entity = dao.updateEntity(entity);
        recibeDTO.setId(entity.getId());
        recibeDTO.setSerial(entity.getSerial());
        return recibeDTO;
    }

    @Override
    public void delete(InvDetailDTO recibeDTO, IsagUser isagUser) {
        Recipe recibe = mapToEntity(recibeDTO, isagUser);
        dao.deleteEntity(recibe);
    }

    @Override
    public Integer findSerial(Integer id) {
        if (id != null) {
            return dao.findEntityById(Recipe.class, id).getSerial();
        }
        return null;
    }

    @Override
    public List<Recipe> returnInvDetailById(Integer itemId) {
        Map<String, Object> params = new HashMap<>();
        params.put("itemId", itemId);
        List<Recipe> recipeList = dao.findListByQuery("SELECT s FROM Recipe s WHERE s.itemMasterId.id =:itemId  ", params);
        return recipeList;
    }

    @Override
    public List<ProWorkOrderDetailRecipeAPI> getRecibeDtoListByItemAPI(Integer branchId, Integer invItemMasterId) {
        List<ProWorkOrderDetailRecipeAPI> proWorkOrderDetailRecipeAPIList = new ArrayList<>();
        List<InvDetailDTO> invDetailDTOList = getRecibeDtoListByItem(branchId, invItemMasterId);
        if (invDetailDTOList != null && !invDetailDTOList.isEmpty()) {
            for (InvDetailDTO invDetailDTO : invDetailDTOList) {
                ProWorkOrderDetailRecipeAPI proWorkOrderDetailRecipeAPI = new ProWorkOrderDetailRecipeAPI();
                proWorkOrderDetailRecipeAPI.setItemIdRecipe(invDetailDTO.getItemId() != null ? invDetailDTO.getItemId().getId() : null);
                proWorkOrderDetailRecipeAPI.setItemNameRecipe(invDetailDTO.getItemName());
                proWorkOrderDetailRecipeAPI.setCode(invDetailDTO.getItemCode());
                proWorkOrderDetailRecipeAPI.setUnitId(invDetailDTO.getUnitId() != null ? invDetailDTO.getUnitId().getId() : null);
                proWorkOrderDetailRecipeAPI.setScrewing(invDetailDTO.getScrewing());
                proWorkOrderDetailRecipeAPI.setQyantity(invDetailDTO.getQuantity());
                proWorkOrderDetailRecipeAPIList.add(proWorkOrderDetailRecipeAPI);
            }
        }
        return proWorkOrderDetailRecipeAPIList;
    }

    @Override
    public List<ProWorkOrderDetailRecipeAPI> getRecibeDtoList(Integer branchId) {
        List<ProWorkOrderDetailRecipeAPI> proWorkOrderDetailRecipeAPIList = new ArrayList<>();
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<Recipe> details = dao.findListByQuery("SELECT e FROM Recipe e WHERE e.branchId.id = :branchId ", params);
//        List<InvDetailDTO> detailsdto = returnListDTO(details, branchId);
        if (details != null && !details.isEmpty()) {
            for (Recipe invDetailDTO : details) {
                ProWorkOrderDetailRecipeAPI proWorkOrderDetailRecipeAPI = new ProWorkOrderDetailRecipeAPI();
                proWorkOrderDetailRecipeAPI.setItemIdRecipe(invDetailDTO.getItemId() != null ? invDetailDTO.getItemId().getId() : null);
                proWorkOrderDetailRecipeAPI.setItemNameRecipe(invDetailDTO.getItemId() != null ? invDetailDTO.getItemId().getName() : null);
                proWorkOrderDetailRecipeAPI.setCode(invDetailDTO.getItemCode());
                proWorkOrderDetailRecipeAPI.setUnitId(invDetailDTO.getSymbolId()!= null ? invDetailDTO.getSymbolId().getId() : null);
                proWorkOrderDetailRecipeAPI.setScrewing(invDetailDTO.getScrewing());
                proWorkOrderDetailRecipeAPI.setQyantity(invDetailDTO.getQuantity());
                proWorkOrderDetailRecipeAPIList.add(proWorkOrderDetailRecipeAPI);
            }
        }
        return proWorkOrderDetailRecipeAPIList;
    }
}
