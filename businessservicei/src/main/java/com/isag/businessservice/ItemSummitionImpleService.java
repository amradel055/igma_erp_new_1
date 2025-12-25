/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvItemDTO;
import com.isag.dto.SymbolDTO;
import com.isag.entity.InvItem;
import com.isag.entity.IsagUser;
import com.isag.entity.ItemSummition;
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
public class ItemSummitionImpleService implements ItemSumitionService {

    @EJB
    private GenericDAO dao;
    @EJB
    InvPurchaseInvoiceDetailsService invPurchaseInvoiceDetailsService;

    private ItemSummition mapToEntity(InvDetailDTO dTO, IsagUser isagUser) {
        ItemSummition entity = new ItemSummition();
        entity.setId(dTO.getId());
        entity.setNumber(dTO.getNumber());

        InvItem invItem = new InvItem();
        invItem.setId(dTO.getItemsBarcodesDetail().getItemId());
        entity.setItemId(invItem);
        entity.setItemCode(dTO.getItemsBarcodesDetail().getBarcode());

        InvItem invItemMaster = new InvItem();
        invItemMaster.setId(dTO.getItemMasterId().getId());
        entity.setItemMasterId(invItemMaster);
        entity.setItemCodeMaster(dTO.getItemMasterId().getCode());
        entity.setScrewing(dTO.getScrewing());

        Symbol symbol = new Symbol();
        symbol.setId(dTO.getItemsBarcodesDetail().getUnitId());
        entity.setSymbolId(symbol);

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

    private InvDetailDTO mapToDTO(ItemSummition entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap) {
        InvDetailDTO dto = new InvDetailDTO();
        dto.setId(entity.getId());
        dto.setIndex(entity.getId());
        dto.setNumber(entity.getNumber());
        dto.setSerial(entity.getSerial());
        InvItemDTO invItemDTO = new InvItemDTO();
        invItemDTO.setId(entity.getItemId().getId());
        dto.setItemId(invItemDTO);
        InvItemDTO invItemDTO1 = new InvItemDTO();
        invItemDTO1.setId(entity.getItemMasterId().getId());
        dto.setItemMasterId(invItemDTO1);
        dto.setItemCodeMaster(entity.getItemMasterId().getCode());
        dto.setItemCode(entity.getItemCode());
        SymbolDTO symbolDTO = new SymbolDTO();
        symbolDTO.setId(entity.getSymbolId().getId());
        dto.setUnitId(symbolDTO);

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

    private List<InvDetailDTO> returnListDTO(List<ItemSummition> list, Integer branchId) {
        List<InvDetailDTO> recibeDTOList = new ArrayList<>();
        Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap = new HashMap<>();
        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = invPurchaseInvoiceDetailsService.findItemBarcodeDetails(list, branchId);

        for (ItemsBarcodesDetailsView itemsBarcodesDetailsView : itemsBarcodesDetailsViewList) {
            itemsBarcodeMap.put(itemsBarcodesDetailsView.getBarcode(), itemsBarcodesDetailsView);
        }
        for (ItemSummition entity : list) {
            recibeDTOList.add(mapToDTO(entity, itemsBarcodeMap));
        }
        return recibeDTOList;
    }

    @Override
    public List<InvDetailDTO> getRecibeDtoListByItem(Integer branchId, Integer invItemMasterId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        params.put("invItemMasterId", invItemMasterId);
        List<ItemSummition> details = dao.findListByQuery("SELECT e FROM ItemSummition e WHERE e.branchId.id = :branchId AND e.itemMasterId.id = :invItemMasterId", params);
        List<InvDetailDTO> detailsdto = returnListDTO(details, branchId);
        return detailsdto;
    }

    @Override
    public InvDetailDTO Save(InvDetailDTO recibeDTO, IsagUser isagUser) {
        ItemSummition recibe = mapToEntity(recibeDTO, isagUser);
        recibe = dao.updateEntity(recibe);
        recibeDTO.setId(recibe.getId());
        return recibeDTO;
    }

    @Override
    public void delete(InvDetailDTO recibeDTO, IsagUser isagUser) {
        ItemSummition recibe = mapToEntity(recibeDTO, isagUser);
        dao.deleteEntity(recibe);
    }

    @Override
    public Integer findSerial(Integer id) {
        if (id != null) {
            return dao.findEntityById(ItemSummition.class, id).getSerial();
        }
        return null;
    }
}
