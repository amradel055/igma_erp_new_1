/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.DeliveryInfoDTO;
import com.isag.entity.DeliveryInfo;
import com.isag.entity.IsagUser;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

/**
 *
 */
@Stateless
public class DeliveryInfoServiceImple implements DeliveryInfoService {

    @EJB
    private GenericDAO dao;

    @Override
    public DeliveryInfoDTO save(DeliveryInfoDTO deliveryInfoDTO, IsagUser isagUser) {
        DeliveryInfo deliveryInfo = mapTOEntity(deliveryInfoDTO, isagUser);
        deliveryInfo = dao.updateEntity(deliveryInfo);
        deliveryInfoDTO = mapTODTO(deliveryInfo);
        return deliveryInfoDTO;
    }

    @Override
    public void deleteFieldsDTO(Integer id, IsagUser isagUser) {
//        DeliveryInfo deliveryInfo = dao.findEntityById(DeliveryInfo.class, id);
//        deliveryInfo.setDeletedBy(isagUser);
//        deliveryInfo.setDeletionDate(new Date());
//        dao.updateEntity(deliveryInfo);
        dao.deleteEntity(id);
    }

    @Override
    public DeliveryInfoDTO findItemDTOById(Integer id) {
        DeliveryInfo deliveryInfo = dao.findEntityById(DeliveryInfo.class, id);
        return mapTODTO(deliveryInfo);
    }

    @Override
    public List<DeliveryInfoDTO> getallDeliverysByBranchIdDTO(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<DeliveryInfo> deliveryInfo = dao.findListByQuery("SELECT g from DeliveryInfo g WHERE g.branchId.id =:branchId AND g.deletedBy is null ",params);
        return returnListDTO(deliveryInfo);
    }

    private List<DeliveryInfoDTO> returnListDTO(List<DeliveryInfo> list) {
        List<DeliveryInfoDTO> deliveryInfoDTOList = new ArrayList<>();
        for (DeliveryInfo entity : list) {
            deliveryInfoDTOList.add(mapTODTO(entity));
        }
        return deliveryInfoDTOList;
    }

    public DeliveryInfoDTO mapTODTO(DeliveryInfo entity) {
        DeliveryInfoDTO dTO = new DeliveryInfoDTO();
        dTO.setId(entity.getId());
        dTO.setIndex(entity.getId());
//        dTO.setDeletedDate(entity.getDeletionDate());
//        dTO.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setName(entity.getName());
        dTO.setAddress(entity.getAddress());
        dTO.setAge(entity.getAge());
        dTO.setMobile(entity.getMobile());
        dTO.setCarNum(entity.getCarNum());
        dTO.setNationalNum(entity.getNationalNum());
        dTO.setRemark(entity.getRemark());

        return dTO;
    }

    public DeliveryInfo mapTOEntity(DeliveryInfoDTO dTO, IsagUser isagUser) {
        DeliveryInfo entity = new DeliveryInfo();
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
//            entity.setDeletedBy(dTO.getDeletedBy() != null ? isagUser : null);
//            entity.setDeletionDate(dTO.getDeletedDate() != null ? new Date() : null);

        }
        entity.setName(dTO.getName());
        entity.setAddress(dTO.getAddress());
        entity.setAge(dTO.getAge());
        entity.setMobile(dTO.getMobile());
        entity.setCarNum(dTO.getCarNum());
        entity.setNationalNum(dTO.getNationalNum());
        entity.setRemark(dTO.getRemark());
        return entity;
    }
}
