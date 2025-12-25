/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.ResItemGroupDTO;
import com.isag.entity.InvGroup;
import com.isag.entity.IsagUser;
import com.isag.entity.ResItemGroup;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class ResItemGroupServiceImple implements ResItemGroupService {

    @EJB
    GenericDAO dao;

    @Override
    public ResItemGroupDTO save(ResItemGroupDTO resItemGroupDTO, IsagUser isagUser) {
        ResItemGroup resItemGroup = mapTOEntity(resItemGroupDTO, isagUser);
        resItemGroup = dao.updateEntity(resItemGroup);
        resItemGroupDTO = mapTODTO(resItemGroup);
        return resItemGroupDTO;
    }

    @Override
    public List<ResItemGroupDTO> saveList(List<ResItemGroupDTO> resItemGroupDTOList) {
        for (ResItemGroupDTO dTO : resItemGroupDTOList) {
            dTO = save(dTO, null);
        }
        return resItemGroupDTOList;
    }

    @Override
    public void deleteInvGroupDTO(Integer id, IsagUser isagUser) {
        dao.deleteEntity(id);
//        ResItemGroup resItemGroup = dao.findEntityById(ResItemGroup.class, id);
//        resItemGroup.setDeletedBy(isagUser);
//        resItemGroup.setDeletionDate(new Date());
//        dao.updateEntity(resItemGroup);
    }

    public ResItemGroupDTO findItemGroupGroupDTOById(Integer id) {
        ResItemGroup resItemGroup = dao.findEntityById(ResItemGroup.class, id);
        return mapTODTO(resItemGroup);
    }

    @Override
    public List<ResItemGroupDTO> getallResItemInvGroupByBranchIdDTO(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<InvGroup> invGroupList = dao.findListByQuery("SELECT g from InvGroup g WHERE g.branchId.id =:branchId  ", params);
        return returnListDTO2(invGroupList);
    }

    private List<ResItemGroupDTO> returnListDTO(List<ResItemGroup> list) {
        List<ResItemGroupDTO> resItemGroupDTOList = new ArrayList<>();
        for (ResItemGroup entity : list) {
            resItemGroupDTOList.add(mapTODTO(entity));
        }
        return resItemGroupDTOList;
    }

    private List<ResItemGroupDTO> returnListDTO2(List<InvGroup> list) {
        List<ResItemGroupDTO> resItemGroupDTOList = new ArrayList<>();
        for (InvGroup entity : list) {
            resItemGroupDTOList.add(mapTODTO2(entity));
        }
        return resItemGroupDTOList;
    }

    public ResItemGroupDTO mapTODTO2(InvGroup entity) {
        ResItemGroupDTO dTO = new ResItemGroupDTO();
        dTO.setId(entity.getId());
        dTO.setIndex(entity.getId());
        dTO.setImage(entity.getImage());
        dTO.setName(entity.getName());
        dTO.setSerial(entity.getCode());
        dTO.setGroupType(entity.getGroupType());
        dTO.setDeliveryTime(entity.getDeliveryTime());
        dTO.setFromOpen(entity.getFromOpen());
        dTO.setToOpen(entity.getToOpen());
        if (entity.getParent() != null) {
            ResItemGroupDTO itemGroupDTO = new ResItemGroupDTO();
            itemGroupDTO.setId(entity.getParent() != null ? entity.getParent().getId() : null);
            itemGroupDTO.setIndex(entity.getParent() != null ? entity.getParent().getId() : null);
            dTO.setParent(itemGroupDTO);
        }

        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        return dTO;
    }

    public ResItemGroupDTO mapTODTO(ResItemGroup entity) {
        ResItemGroupDTO dTO = new ResItemGroupDTO();
        dTO.setId(entity.getId());
        dTO.setIndex(entity.getId());
        dTO.setImage(entity.getImage());
        dTO.setName(entity.getName());
        dTO.setSerial(entity.getSerial());
        dTO.setGroupType(entity.getGroupType());
        dTO.setDeliveryTime(entity.getDeliveryTime());
        dTO.setFromOpen(entity.getFromOpen());
        dTO.setToOpen(entity.getToOpen());
        if (entity.getParent() != null) {
            ResItemGroupDTO itemGroupDTO = new ResItemGroupDTO();
            itemGroupDTO.setId(entity.getParent());
            itemGroupDTO.setIndex(entity.getParent());
            dTO.setParent(itemGroupDTO);
        }

        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        return dTO;
    }

    public ResItemGroup mapTOEntity(ResItemGroupDTO dTO, IsagUser isagUser) {
        ResItemGroup entity = new ResItemGroup();
        entity.setName(dTO.getName());
        entity.setSerial(dTO.getSerial());
        entity.setGroupType(dTO.getGroupType());
        entity.setFromOpen(dTO.getFromOpen());
        entity.setToOpen(dTO.getToOpen());
        entity.setImage(dTO.getImage());
        entity.setDeliveryTime(dTO.getDeliveryTime());

        if (dTO.getParent() != null) {
            entity.setParent(dTO.getParent().getId());
        }

        entity.setId(dTO.getId());
        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());

        if (dTO.getId() == null) {
            entity.setCreationDate(new Date());
            entity.setCreatedBy(isagUser);
        } else {
            entity.setCreationDate(dTO.getCreatedDate());
            entity.setCreatedBy(new IsagUser(dTO.getCreatedBy()));
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser);

        }

        return entity;
    }
    
       public InvGroup mapTOEntity2(ResItemGroupDTO dTO, IsagUser isagUser) {
        InvGroup entity = new InvGroup();
        entity.setName(dTO.getName());
        entity.setCode(dTO.getSerial());
        entity.setGroupType(dTO.getGroupType());
        entity.setFromOpen(dTO.getFromOpen());
        entity.setToOpen(dTO.getToOpen());
        entity.setImage(dTO.getImage());
        entity.setDeliveryTime(dTO.getDeliveryTime());

        if (dTO.getParent() != null) {
            InvGroup invGroup = new InvGroup();
            invGroup.setId(dTO.getParent().getId());
            entity.setParent(invGroup);
        }

        entity.setId(dTO.getId());
        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());

        if (dTO.getId() == null) {
            entity.setCreationDate(new Date());
            entity.setCreatedBy(isagUser);
        } else {
            entity.setCreationDate(dTO.getCreatedDate());
            entity.setCreatedBy(new IsagUser(dTO.getCreatedBy()));
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser);

        }

        return entity;
    }

}
