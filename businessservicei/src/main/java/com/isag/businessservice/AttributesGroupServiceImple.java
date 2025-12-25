/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.AttributesGroupDTO;
import com.isag.entity.AttributesGroup;
import com.isag.entity.IsagUser;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class AttributesGroupServiceImple implements AttributesGroupService{

    @EJB
    GenericDAO dao;

    @Override
    public AttributesGroupDTO save(AttributesGroupDTO attributesGroupDTO, IsagUser isagUser) {
        AttributesGroup attributesGroup = mapToEntity(attributesGroupDTO, isagUser);
        attributesGroup = dao.updateEntity(attributesGroup);
        attributesGroupDTO = mapTODTO(attributesGroup);
        return attributesGroupDTO;
    }
    
    @Override
    public void deleteItemDTO(Integer id, IsagUser isagUser) {
        dao.deleteEntity(id);
//        AttributesGroup attributesGroup = dao.findEntityById(AttributesGroup.class, id);
//        attributesGroup.setDeletedBy(isagUser);
//        attributesGroup.setDeletionDate(new Date());
//        dao.updateEntity(attributesGroup);
    }

    public AttributesGroupDTO findItemDTOById(Integer id) {
        AttributesGroup attributesGroup = dao.findEntityById(AttributesGroup.class, id);
        return mapTODTO(attributesGroup);
    }

    
    @Override
    public List<AttributesGroupDTO> getallAttributesGroupByBranchIdDTO(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<AttributesGroup> attributesGroupList = dao.findListByQuery("SELECT g from AttributesGroup g WHERE g.branchId.id =:branchId ", params);
        return returnListDTO(attributesGroupList);
    }

    private List<AttributesGroupDTO> returnListDTO(List<AttributesGroup> list) {
        List<AttributesGroupDTO> attributesGroupDTOList = new ArrayList<>();
        for (AttributesGroup entity : list) {
            attributesGroupDTOList.add(mapTODTO(entity));
        }
        return attributesGroupDTOList;
    }

    public AttributesGroupDTO getAttributesGroupDTOById(Integer id, Integer currencySerial) {
        AttributesGroup attributesGroup = dao.findEntityById(AttributesGroup.class, id);
        return mapTODTO(attributesGroup);
    }

    public AttributesGroupDTO mapTODTO(AttributesGroup entity) {

        return initMapToDTO(entity);
    }

    private AttributesGroupDTO initMapToDTO(AttributesGroup entity) {
        AttributesGroupDTO dTO = new AttributesGroupDTO();
        dTO.setIndex(entity.getId());
        dTO.setId(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setName(entity.getName());
        dTO.setArrange(entity.getArrange());
//        dTO.setDeletedDate(entity.getDeletionDate());
//        dTO.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        return dTO;
    }

    public AttributesGroup mapToEntity(AttributesGroupDTO dTO, IsagUser isagUser) {

        AttributesGroup entity = new AttributesGroup();
        entity.setName(dTO.getName());
        entity.setArrange(dTO.getArrange());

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
//            entity.setDeletionDate(dTO.getDeletedDate() != null ? new Date() : null);
        }

        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());
        return entity;
    }

}
