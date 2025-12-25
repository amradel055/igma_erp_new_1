/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.OffersDTO;
import com.isag.dto.ResItemDTO;
import com.isag.entity.InvGroup;
import com.isag.entity.InvItem;
import com.isag.entity.IsagUser;
import com.isag.entity.Symbol;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class ResItemServiceImple implements ResItemService {

    @EJB
    private GenericDAO dao;
    @EJB
    OffersService offersService;
    @EJB
    AttributeService attributeService;
    @EJB
    VariationProductService variationProductService;
    @EJB
    AddtionsService addtionsService;
    @EJB
    ResItemImageService itemImageService;
    @EJB
    CurrencyOperationService currencyOperationService;
    @EJB
    ReviewService reviewService;

    @Override
    public ResItemDTO save(ResItemDTO resItemDTO, IsagUser isagUser) {
        InvItem invItem = mapToEntity(resItemDTO, isagUser);
        invItem = dao.updateEntity(invItem);
        if (resItemDTO.getAttributeList() != null) {
            attributeService.saveList(resItemDTO.getAttributeList());
        }
        if (resItemDTO.getVariationsList() != null) {
            variationProductService.saveList(resItemDTO.getVariationsList());
        }
        if (resItemDTO.getAddtionsDTOList() != null) {
            addtionsService.saveList(resItemDTO.getAddtionsDTOList(), null);
        }
        if (resItemDTO.getItemImages() != null) {
            itemImageService.saveList(resItemDTO.getItemImages());
        }
        if (resItemDTO.getItemOffers() != null) {
            offersService.saveList(resItemDTO.getItemOffers());
        }
        resItemDTO = mapTODTO(invItem, 1);
        return resItemDTO;
    }

    @Override
    public List<ResItemDTO> saveList(List<ResItemDTO> resItemDTOList) {
        for (ResItemDTO dTO : resItemDTOList) {
            dTO = save(dTO, null);
        }
        return resItemDTOList;
    }

    @Override
    public void deleteItemDTO(Integer id, IsagUser isagUser) {
        dao.deleteEntity(id);
//        ResItem resItem = dao.findEntityById(ResItem.class, id);
//        resItem.setDeletedBy(isagUser);
//        resItem.setDeletionDate(new Date());
//        dao.updateEntity(resItem);
    }

    public ResItemDTO findItemDTOById(Integer id, Integer currencySerial) {
        InvItem resItem = dao.findEntityById(InvItem.class, id);
        return mapTODTO(resItem, currencySerial);
    }

    @Override
    public List<ResItemDTO> getallResItemByBranchIdDTO(Integer branchId, Integer currencySerial) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<InvItem> resItemList = dao.findListByQuery("SELECT g from InvItem g WHERE g.branchId.id =:branchId AND e.active = 1  ORDER BY e.code  ", params);
        return returnListDTO(resItemList, currencySerial);
    }

    @Override
    public List<ResItemDTO> getallResItemByBranchIdAndGroupIdDTO(Integer branchId, Integer groupId, Integer currencySerial) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        params.put("groupId", groupId);
        List<InvItem> resItemList = dao.findListByQuery("SELECT g from InvItem g WHERE g.branchId.id =:branchId AND g.groupId.id =:groupId AND e.active = 1  ORDER BY e.code ", params);
        return returnListDTO(resItemList, currencySerial);
    }
    

    private List<ResItemDTO> returnListDTO(List<InvItem> list, Integer currencySerial) {
        List<ResItemDTO> resItemDTOList = new ArrayList<>();
        for (InvItem entity : list) {
            resItemDTOList.add(mapTODTO(entity, currencySerial));
        }
        return resItemDTOList;
    }

    @Override
    public ResItemDTO getResItemDTOById(Integer id, Integer currencySerial) {
        InvItem invItem = dao.findEntityById(InvItem.class, id);
        return mapTODTO(invItem, currencySerial);
    }

    @Override
    public List<ResItemDTO> getOfferResItemByGroupId(Integer groupId, Integer currencySerial) {
        Map<String, Object> params = new HashMap<>();
        params.put("groupId", groupId);
        return returnListDTO(dao.findListByQuery("SELECT s FROM InvItem s WHERE  s.groupId.id =:groupId   ", params), currencySerial);
    }

    public ResItemDTO mapTODTO(InvItem entity, Integer currencySerial) {

        return initMapToDTO(entity, currencySerial);
    }

    private ResItemDTO initMapToDTO(InvItem entity, Integer currencySerial) {
        ResItemDTO dTO = new ResItemDTO();
        BigDecimal rate = currencyOperationService.getCurrencyRate(currencySerial, new Date(), entity.getBranchId().getId());
        dTO.setIndex(entity.getId());
        dTO.setId(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setName(entity.getName());
        dTO.setGroupId(entity.getGroupId() != null ? entity.getGroupId().getId() : null);
        dTO.setUnitName(entity.getUnitId() != null ? entity.getUnitId().getName() : null);
        dTO.setGroupName(entity.getGroupId() != null ? entity.getGroupId().getName() : null);
        dTO.setTime(entity.getTime());
        dTO.setDiscribtion(entity.getDiscription());
        dTO.setUnitId(entity.getUnitId().getId() != null ? entity.getUnitId().getId() : null);
        dTO.setRemark(entity.getRemark());
        dTO.setImage(entity.getImage());
        dTO.setAddtionsDTOList(addtionsService.getallAddtionsBYitemIdDTO(entity.getId()));
        OffersDTO offersDTO = offersService.findOfferDTOById(dTO.getId());
        if (offersDTO != null) {
            dTO.setOfferId(offersDTO.getId());
            if (offersDTO.getOfferType() == 1) {
                dTO.setSalePrice((dTO.getPrice().subtract(offersDTO.getOfferValue())).multiply(rate));
                dTO.setSaleItem(Boolean.TRUE);
                dTO.setDiscountValue(offersDTO.getOfferValue().multiply(rate));
                dTO.setDiscountType(BigDecimal.ONE);

            } else if (offersDTO.getOfferType() == 0) {
                BigDecimal discountValue = dTO.getPrice().multiply(
                        offersDTO.getOfferValue().divide(new BigDecimal(100).setScale(2, RoundingMode.CEILING)));
                dTO.setSalePrice((dTO.getPrice().subtract(discountValue)).multiply(rate));
                dTO.setDiscountRate(offersDTO.getOfferValue());
                dTO.setDiscountType(BigDecimal.ZERO);

                dTO.setSaleItem(Boolean.TRUE);
            }
            dTO.setSaleItem(Boolean.TRUE);
        } else {
            dTO.setSaleItem(Boolean.FALSE);
        }

        dTO.setReviewsStars(reviewService.getReviewAverageByItem(entity.getId()));
        dTO.setAttributeList(attributeService.getAttributeListByItemId(dTO.getId()));
        dTO.setVariationsList(variationProductService.getVariationProductListByItemId(dTO.getId()));
        dTO.setItemImages(itemImageService.getResItemImages(dTO.getId()));
        dTO.setItemOffers(offersService.getallOffersByitemId(dTO.getId()));
        return dTO;
    }

   

    public InvItem mapToEntity(ResItemDTO dTO, IsagUser isagUser) {

        InvItem entity = new InvItem();
        entity.setCode(dTO.getCode());
        entity.setName(dTO.getName());
        InvGroup resItemGroup = new InvGroup();
        resItemGroup.setId(dTO.getGroupId());
        entity.setGroupId(resItemGroup);
        entity.setSellPrice(dTO.getPrice());
        entity.setTime(dTO.getTime());
        entity.setDiscription(dTO.getDiscribtion());
        Symbol symbol = new Symbol();
        symbol.setId(dTO.getUnitId());
        entity.setUnitId(symbol);
        entity.setRemark(dTO.getRemark());
        entity.setImage(dTO.getImage());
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
            entity.setModifiedBy(isagUser);
        }

        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());
        return entity;
    }
    
     @Override
    public List<ResItemDTO> getallResItemByOfferDTO(Integer branchId, Date date, Integer currencySerial) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<InvItem> resItemList = dao.findListByQuery("SELECT g.itemId from OffersDetails g WHERE g.branchId.id =:branchId and :date between g.offerId.dateFrom AND g.offerId.dateTo  ", params);
        return returnListDTO(resItemList, currencySerial);
    }
    
    
 
    

}
