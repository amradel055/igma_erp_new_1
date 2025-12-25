/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.AttributeDetailsDTO;
import com.isag.entity.Attribute;
import com.isag.entity.AttributeDetails;
import com.isag.entity.IsagUser;
import com.isag.entity.ResItem;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class AttributeDetailsServiceImple implements AttributeDetailsService{

    @EJB
    private GenericDAO dao;

    public AttributeDetailsDTO addAttributeDetails(AttributeDetails entity) {
        return mapTODTO(dao.updateEntity(entity));
    }

    public AttributeDetailsDTO updateAttributeDetails(AttributeDetails entity) {
        return mapTODTO(dao.updateEntity(entity));
    }

    public void deleteAttributeDetails(AttributeDetails entity) {
        dao.deleteEntity(entity);
    }

    public AttributeDetailsDTO getAttributeDetails(Integer id) {
        return mapTODTO(dao.findEntityById(AttributeDetails.class, id));
    }

    @Override
    public List<AttributeDetailsDTO> getAttributeDetailsListByHeadIdAndItemId(Integer headId, Integer itemId) {
        Map<String, Object> params = new HashMap<>();
        params.put("headId", headId);
        params.put("itemId", itemId);
        List<AttributeDetails> entityList = dao.findListByQuery("SELECT a FROM AttributeDetails a WHERE  a.headId.id =:headId AND a.itemId.id = :itemId order by a.orderBy" ,params);
        return returnListDTO(entityList);
    }

    public AttributeDetailsDTO mapTODTO(AttributeDetails entity) {

        AttributeDetailsDTO dTO = initMapToDTO(entity);

        return dTO;
    }

    private AttributeDetailsDTO initMapToDTO(AttributeDetails entity) {
        AttributeDetailsDTO dTO = new AttributeDetailsDTO();
        dTO.setIndex(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setId(entity.getId());
        dTO.setOrderBy(entity.getOrderBy());
        dTO.setValue(entity.getValue());
        dTO.setHeadId(entity.getHeadId() != null ? entity.getHeadId().getId() : null);
        dTO.setItemId(entity.getItemId() != null ? entity.getItemId().getId() : null);
//        dTO.setDeletedDate(entity.getDeletionDate());
//        dTO.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        dTO.setAttributesGroupId(entity.getAttributesGroupId());
        return dTO;
    }

    public AttributeDetails mapToEntity(AttributeDetailsDTO dTO, IsagUser isagUser) {

        AttributeDetails entity = new AttributeDetails();
        entity.setId(dTO.getId());
        entity.setOrderBy(dTO.getOrderBy());
        entity.setValue(entity.getValue());
        entity.setAttributesGroupId(dTO.getAttributesGroupId());

        if (dTO.getHeadId() != null) {
            Attribute attribute = new Attribute();
            attribute.setId(dTO.getHeadId());
            entity.setHeadId(attribute);
        }
        if (dTO.getItemId() != null) {
            ResItem item = new ResItem();
            item.setId(dTO.getItemId());
            entity.setItemId(item);
        }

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
            entity.setModifiedBy(isagUser1);
//            entity.setDeletionDate(dTO.getDeletedDate() != null ? dTO.getDeletedDate() : null);
        }

        entity.setCompanyId(isagUser.getCompanyId());

        return entity;
    }

    private List<AttributeDetailsDTO> returnListDTO(List<AttributeDetails> list) {
        List<AttributeDetailsDTO> dTOList = new ArrayList<>();
        for (AttributeDetails entity : list) {
            dTOList.add(mapTODTO(entity));
        }
        return dTOList;
    }

}
