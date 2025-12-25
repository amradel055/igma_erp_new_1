/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.VariationDTO;
import com.isag.dto.VariationDetailsDTO;
import com.isag.entity.IsagUser;
import com.isag.entity.ResItem;
import com.isag.entity.VariationProduct;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class VariationProductServiceImple implements VariationProductService {

    @EJB
    private GenericDAO dao;

    @EJB
    private VariationDetailsService detailsService;

    @Override
    public VariationDTO save(VariationDTO variationDTO, IsagUser isagUser) {
        VariationProduct entity = mapToEntity(variationDTO, isagUser);
        return mapTODTO(dao.updateEntity(entity));
    }

    @Override
    public List<VariationDTO> saveList(List<VariationDTO> variationDTOsList) {
        for (VariationDTO variationDTO : variationDTOsList) {
            variationDTO = save(variationDTO, null);
        }
        return variationDTOsList;
    }

    public VariationDTO addVariationProduct(VariationProduct entity) {
        return mapTODTO(dao.updateEntity(entity));
    }

    public VariationDTO updateVariationProduct(VariationProduct entity) {
        return mapTODTO(dao.updateEntity(entity));
    }

    public void deleteVariationProduct(VariationProduct entity) {
        dao.deleteEntity(entity);
    }

    public VariationDTO getVariationProduct(Integer id) {
        return mapTODTO(dao.findEntityById(VariationProduct.class, id));
    }

    @Override
    public List<VariationDTO> getVariationProductListByItemId(Integer itemId) {
        Map<String, Object> params = new HashMap<>();
        params.put("itemId", itemId);
        List<VariationProduct> entityList = dao.findEntityByQuery("SELECT v FROM VariationProduct v WHERE v.itemId.id =:itemId   ", params);
        if (entityList != null && !entityList.isEmpty()) {
            return returnListDTO(entityList);
        } else {
            return null;
        }
    }

    public VariationDTO mapTODTO(VariationProduct entity) {

        VariationDTO dTO = initMapToDTO(entity);

        return dTO;
    }

    private VariationDTO initMapToDTO(VariationProduct entity) {
        VariationDTO dTO = new VariationDTO();
        dTO.setIndex(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setId(entity.getId());
        dTO.setImage(entity.getImage());
        dTO.setDescribtion(entity.getDescribtion());
        dTO.setSalePrice(entity.getSalePrice());
        dTO.setPrice(entity.getPrice());
        dTO.setVariationDetails(detailsService.getVariationDetailsListByHeadId(dTO.getId()));
        StringBuilder variationName = null;
        for (VariationDetailsDTO detailDto : dTO.getVariationDetails()) {
            if (variationName == null) {
                variationName = new StringBuilder();
                variationName.append(detailDto.getAttributeDetailsName());
            } else {
                variationName.append("-").append(detailDto.getAttributeDetailsName());
            }
        }
        dTO.setVariationDetailsName(variationName.toString());
//        dTO.setDeletedDate(entity.getDeletionDate());
//        dTO.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        return dTO;
    }

    public VariationProduct mapToEntity(VariationDTO dTO, IsagUser isagUser) {

        VariationProduct entity = new VariationProduct();
        entity.setId(dTO.getId());

        if (dTO.getId() == null) {
            entity.setCreatedBy(isagUser);
            entity.setCreationDate(new Date());

        } else {
            IsagUser isagUser1 = new IsagUser();
            isagUser1.setId(dTO.getCreatedBy());
            entity.setCreatedBy(isagUser1);
//            entity.setDeletedBy(dTO.getDeletedBy() != null ? isagUser1 : null);
            entity.setCreationDate(dTO.getCreatedDate());
            entity.setId(dTO.getId());
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser);
//            entity.setDeletionDate(dTO.getDeletedDate() != null ? dTO.getDeletedDate() : null);
        }
        if (dTO.getItemId() != null) {
            ResItem item = new ResItem();
            item.setId(dTO.getItemId());
            entity.setItemId(item);
        }

        entity.setMsg(dTO.getMsg());
        entity.setImage(dTO.getImage());
        entity.setDescribtion(dTO.getDescribtion());
        entity.setSalePrice(dTO.getSalePrice());
        entity.setPrice(dTO.getPrice());
        entity.setCompanyId(isagUser.getCompanyId());

        return entity;
    }

    private List<VariationDTO> returnListDTO(List<VariationProduct> list) {
        List<VariationDTO> dTOList = new ArrayList<>();
        for (VariationProduct entity : list) {
            dTOList.add(mapTODTO(entity));
        }
        return dTOList;
    }

}
