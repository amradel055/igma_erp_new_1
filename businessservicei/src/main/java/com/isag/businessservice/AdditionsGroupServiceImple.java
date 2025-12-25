/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.AdditionsGroupDTO;
import com.isag.entity.AdditionsGroup;
import com.isag.entity.IsagUser;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class AdditionsGroupServiceImple implements AddtionsGroupService {

    @EJB
    GenericDAO dao;

    @EJB
    ResItemImageService itemImageService;
    @EJB
    OffersService offersService;
    @EJB
    ReviewService reviewService;
    @EJB
    AddtionsService addtionsService;

    @Override
    public AdditionsGroupDTO save(AdditionsGroupDTO additionsGroupDTO, IsagUser isagUser) {
        AdditionsGroup additionsGroup = mapToEntity(additionsGroupDTO, isagUser);
        additionsGroup = dao.updateEntity(additionsGroup);
        additionsGroupDTO = mapTODTO(additionsGroup);
        return additionsGroupDTO;
    }

    @Override
    public void deleteItemDTO(Integer id, IsagUser isagUser) {
//        AdditionsGroup additionsGroup = dao.findEntityById(AdditionsGroup.class, id);
        dao.deleteEntity(id);
//        additionsGroup.setDeletedBy(isagUser);
//        additionsGroup.setDeletionDate(new Date());
//        dao.updateEntity(additionsGroup);
    }

    public AdditionsGroupDTO findItemDTOById(Integer id) {
        AdditionsGroup additionsGroup = dao.findEntityById(AdditionsGroup.class, id);
        return mapTODTO(additionsGroup);
    }

    @Override
    public List<AdditionsGroupDTO> getallAdditionsBranchIdDTO(Integer BranchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("BranchId", BranchId);
        List<AdditionsGroup> additionsGroupList = dao.findListByQuery("SELECT g from AdditionsGroup g WHERE g.branchId.id =:branchId ", params);
        return returnListDTO(additionsGroupList);
    }

    private List<AdditionsGroupDTO> returnListDTO(List<AdditionsGroup> list) {
        List<AdditionsGroupDTO> additionsGroupDTOList = new ArrayList<>();
        for (AdditionsGroup entity : list) {
            additionsGroupDTOList.add(mapTODTO(entity));
        }
        return additionsGroupDTOList;
    }

    public AdditionsGroupDTO getAdditionsGroupDTOById(Integer id, Integer currencySerial) {
        AdditionsGroup additionsGroup = dao.findEntityById(AdditionsGroup.class, id);
        return mapTODTO(additionsGroup);
    }

    public AdditionsGroupDTO mapTODTO(AdditionsGroup entity) {

        return initMapToDTO(entity);
    }

    private AdditionsGroupDTO initMapToDTO(AdditionsGroup entity) {
        AdditionsGroupDTO dTO = new AdditionsGroupDTO();
        dTO.setIndex(entity.getId());
        dTO.setId(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setName(entity.getName());
        dTO.setAddtionsDTOList(addtionsService.getallAddtionsBYGroupIdDTO(dTO.getId()));
//        dTO.setDeletedDate(entity.getDeletionDate());
//        dTO.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        return dTO;
    }

    public AdditionsGroup mapToEntity(AdditionsGroupDTO dTO, IsagUser isagUser) {

        AdditionsGroup entity = new AdditionsGroup();

        entity.setName(dTO.getName());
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
