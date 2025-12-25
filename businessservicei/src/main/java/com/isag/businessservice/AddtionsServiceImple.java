/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.AddtionsDTO;
import com.isag.entity.AdditionsGroup;
import com.isag.entity.Addtions;
import com.isag.entity.Branch;
import com.isag.entity.InvPurchaseInvoiceDetail;
import com.isag.entity.IsagUser;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class AddtionsServiceImple implements AddtionsService {

    @EJB
    private GenericDAO dao;

    @Override
    public AddtionsDTO save(AddtionsDTO addtionsDTO, IsagUser isagUser) {

        Addtions addtions = mapToEntity(addtionsDTO, isagUser);
        try {
            addtions = dao.updateEntity(addtions);
            addtionsDTO = mapTODTO(addtions);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return addtionsDTO;

    }

    @Override
    public List<AddtionsDTO> saveList(List<AddtionsDTO> addtionsDTOsList, IsagUser isagUser) {

        for (AddtionsDTO dTO : addtionsDTOsList) {
            dTO = save(dTO, isagUser);
        }
        return addtionsDTOsList;
    }

    @Override
    public void deleteItemDTO(Integer id, IsagUser isagUser) {
//        Addtions addtions = dao.findEntityById(Addtions.class, id);
        dao.deleteEntity(id);
//        addtions.setDeletedBy(isagUser);
//        addtions.setDeletionDate(new Date());
//        dao.updateEntity(addtions);
    }

    @Override
    public AddtionsDTO findItemDTOById(Integer id) {
        Addtions addtions = dao.findEntityById(Addtions.class, id);
        return mapTODTO(addtions);
    }

    @Override
    public List<AddtionsDTO> getallAddtionsByBranchIdDTO(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<Addtions> addtionsList = dao.findListByQuery("SELECT g from Addtions g WHERE g.branchId.id =:branchId ", params);
        return returnListDTO(addtionsList);
    }

    @Override
    public List<AddtionsDTO> getallAddtionsBYitemIdDTO(Integer itemId) {
        Map<String, Object> params = new HashMap<>();
        params.put("itemId", itemId);
        List<Addtions> addtionsList = dao.findListByQuery("SELECT g from Addtions g WHERE g.itemId.id =:itemId ", params);
        return returnListDTO(addtionsList);
    }

    private List<AddtionsDTO> returnListDTO(List<Addtions> list) {
        List<AddtionsDTO> addtionsDTOList = new ArrayList<>();
        if (list != null && !list.isEmpty()) {
            for (Addtions entity : list) {
                addtionsDTOList.add(mapTODTO(entity));
            }
        }
        return addtionsDTOList;
    }

    public AddtionsDTO getAddtionsDTOById(Integer id) {
        Addtions addtions = dao.findEntityById(Addtions.class, id);
        return mapTODTO(addtions);
    }

    public AddtionsDTO mapTODTO(Addtions entity) {

        return initMapToDTO(entity);
    }

    private AddtionsDTO initMapToDTO(Addtions entity) {
        AddtionsDTO dTO = new AddtionsDTO();
        dTO.setIndex(entity.getId());
        dTO.setId(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setName(entity.getName());
        dTO.setPrice(entity.getPrice());
//        dTO.setDeletedDate(entity.getDeletionDate());
        dTO.setAdditionsGroupId(entity.getAdditionsGroupId() != null ? entity.getAdditionsGroupId().getId() : null);
//        dTO.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        dTO.setItemId(entity.getItemId() != null ? entity.getItemId().getId() : null);
        return dTO;
    }

    public Addtions mapToEntity( AddtionsDTO dTO, IsagUser isagUser) {

        Addtions entity = new Addtions();
        entity.setName(dTO.getName());
        entity.setPrice(dTO.getPrice());

        AdditionsGroup additionsGroup = new AdditionsGroup();
        additionsGroup.setId(dTO.getAdditionsGroupId());
        entity.setAdditionsGroupId(additionsGroup);
        if (isagUser != null) {
            if (dTO.getId() == null) {
                entity.setCreatedBy(isagUser);
                entity.setCreationDate(new Date());
            } else {
                IsagUser isagUser1 = new IsagUser();
                isagUser1.setId(dTO.getCreatedBy());
                entity.setCreatedBy(isagUser1);
//                entity.setDeletedBy(dTO.getDeletedBy() != null ? isagUser1 : null);
                entity.setCreationDate(dTO.getCreatedDate());
                entity.setId(dTO.getId());
                entity.setModificationDate(new Date());
                entity.setModifiedBy(isagUser);
//                entity.setDeletionDate(dTO.getDeletedDate() != null ? new Date() : null);
            }

            entity.setBranchId(isagUser.getBranchId());
            entity.setCompanyId(isagUser.getCompanyId());
        } else {
            entity.setCreationDate(new Date());

            if (dTO.getBranchId() != null) {
                Branch branch = new Branch();
                branch.setId(dTO.getBranchId());
                entity.setBranchId(branch);
            }

            if (dTO.getCreatedBy() != null) {
                IsagUser isagUser1 = new IsagUser();
                isagUser1.setId(dTO.getCreatedBy());
                entity.setCreatedBy(isagUser1);
            }

        }

        if (dTO.getItemId() != null) {
            InvPurchaseInvoiceDetail item = new InvPurchaseInvoiceDetail();
            item.setId(dTO.getItemId());
            entity.setItemId(item);
        }
        return entity;
    }

    @Override
    public List<AddtionsDTO> getallAddtionsBYGroupIdDTO(Integer additionsGroupId) {
        Map<String, Object> params = new HashMap<>();
        params.put("additionsGroupId", additionsGroupId);
        List<Addtions> addtionsList = dao.findListByQuery("SELECT g from Addtions g WHERE g.additionsGroupId.id =:additionsGroupId ", params);
        return returnListDTO(addtionsList);
    }

}
