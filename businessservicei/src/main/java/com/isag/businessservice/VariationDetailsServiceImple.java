/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.VariationDetailsDTO;
import com.isag.entity.AttributeDetails;
import com.isag.entity.IsagUser;
import com.isag.entity.VariationDetails;
import com.isag.entity.VariationProduct;
import java.util.ArrayList;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class VariationDetailsServiceImple implements VariationDetailsService{

    @EJB
    private GenericDAO dao;

    public VariationDetailsDTO addVariationDetails(VariationDetails entity) {
        return mapTODTO(dao.updateEntity(entity));
    }

    public VariationDetailsDTO updateVariationDetails(VariationDetails entity) {
        return mapTODTO(dao.updateEntity(entity));
    }

    public void deleteVariationDetails(VariationDetails entity) {
        dao.deleteEntity(entity);
    }

    public VariationDetailsDTO getVariationDetails(Integer id) {
        return mapTODTO(dao.findEntityById(VariationDetails.class, id));
    }

    @Override
    public List<VariationDetailsDTO> getVariationDetailsListByHeadId(Integer varId) {
        Map<String, Object> params = new HashMap<>();
        params.put("varId", varId);
        List<VariationDetails> entityList = dao.findEntityByQuery("SELECT a FROM VariationDetails a WHERE  a.variationId.id =:varId " ,params);
        return returnListDTO(entityList);
    }

    public VariationDetailsDTO mapTODTO(VariationDetails entity) {

        VariationDetailsDTO dTO = initMapToDTO(entity);

        return dTO;
    }

    private VariationDetailsDTO initMapToDTO(VariationDetails entity) {
        VariationDetailsDTO dTO = new VariationDetailsDTO();
        dTO.setIndex(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setId(entity.getId());
        dTO.setAttributeDetailsId(entity.getAttributeDetailsId() != null ? entity.getAttributeDetailsId().getId() : null);
        dTO.setAttributeDetailsName(entity.getAttributeDetailsId() != null ? entity.getAttributeDetailsId().getValue() : null);
        dTO.setVariationId(entity.getVariationId() != null ? entity.getVariationId().getId() : null);
//        dTO.setDeletedDate(entity.getDeletionDate());
//        dTO.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        return dTO;
    }

    public VariationDetails mapToEntity(VariationDetailsDTO dTO, IsagUser isagUser) {

        VariationDetails entity = new VariationDetails();
        entity.setId(dTO.getId());
        if (dTO.getVariationId() != null) {
            VariationProduct var = new VariationProduct();
            entity.setVariationId(var);
        }
        if (dTO.getAttributeDetailsId() != null) {
            AttributeDetails attributeDetails = new AttributeDetails();
            attributeDetails.setId(dTO.getAttributeDetailsId());
            entity.setAttributeDetailsId(attributeDetails);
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
            entity.setModifiedBy(isagUser);
//            entity.setDeletionDate(dTO.getDeletedDate() != null ? dTO.getDeletedDate() : null);
        }

        entity.setCompanyId(isagUser.getCompanyId());

        return entity;
    }

    private List<VariationDetailsDTO> returnListDTO(List<VariationDetails> list) {
        List<VariationDetailsDTO> dTOList = new ArrayList<>();
        for (VariationDetails entity : list) {
            dTOList.add(mapTODTO(entity));
        }
        return dTOList;
    }

}
