package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.AttributeDTO;
import com.isag.entity.Attribute;
import com.isag.entity.IsagUser;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class AttributeServiceImple implements AttributeService {

    @EJB
    private GenericDAO dao;

    @EJB
    private AttributeDetailsService detailsService;

    public AttributeDTO addAttribute(Attribute entity) {
        return mapTODTO(dao.updateEntity(entity), null);
    }

    @Override
    public AttributeDTO save(AttributeDTO attributeDTO, IsagUser isagUser) {
        Attribute entity = mapToEntity(attributeDTO, isagUser);
        attributeDTO = mapTODTO(dao.updateEntity(entity), null);
        return attributeDTO;
    }

    @Override
    public List<AttributeDTO> saveList(List<AttributeDTO> attributeDTOsList) {
        for (AttributeDTO dTO : attributeDTOsList) {
            dTO = save(dTO, null);
        }
        return attributeDTOsList;
    }

    public AttributeDTO updateAttribute(Attribute entity) {
        return mapTODTO(dao.updateEntity(entity), null);
    }

    public void deleteAttribute(Attribute entity) {
        dao.deleteEntity(entity);
    }

    public AttributeDTO getAttribute(Integer id) {

        return mapTODTO(dao.findEntityById(Attribute.class, id), null);

    }

    @Override
    public List<AttributeDTO> getAttributeListByItemId(Integer itemId) {
        Map<String, Object> params = new HashMap<>();
        params.put("itemId", itemId);
        List<Attribute> entityList = dao.findListByQuery("SELECT ad.headId FROM  AttributeDetails ad WHERE ad.itemId.id = :itemId AND ad.itemId is not null  GROUP BY ad.headId", params);
        return returnListDTO(entityList, itemId);
    }

    public AttributeDTO mapTODTO(Attribute entity, Integer itemId) {
        AttributeDTO dTO = initMapToDTO(entity, itemId);
        return dTO;
    }

    private AttributeDTO initMapToDTO(Attribute entity, Integer itemId) {
        AttributeDTO dTO = new AttributeDTO();
        dTO.setIndex(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setId(entity.getId());
        dTO.setName(entity.getName());
        dTO.setParent(entity.getParent());
        dTO.setTerms(detailsService.getAttributeDetailsListByHeadIdAndItemId(dTO.getId(), itemId));
//        dTO.setDeletedDate(entity.getDeletionDate());
//        dTO.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        return dTO;
    }

    public Attribute mapToEntity(AttributeDTO dTO, IsagUser isagUser) {

        Attribute entity = new Attribute();
        entity.setId(dTO.getId());
        entity.setName(dTO.getName());
        entity.setParent(dTO.getParent());

        if (dTO.getId() == null) {
            entity.setCreatedBy(isagUser);
            entity.setCreationDate(new Date());

        } else {
            IsagUser isagUser1 = new IsagUser();
            isagUser1.setId(dTO.getCreatedBy());
            entity.setCreatedBy(isagUser1);
//            entity.setDeletedBy(dTO.getDeletedBy() != null ? isagUser1 : null);
            entity.setCreationDate(dTO.getCreatedDate());
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser);
//            entity.setDeletionDate(dTO.getDeletedDate() != null ? dTO.getDeletedDate() : null);
        }

        entity.setCompanyId(isagUser.getCompanyId());

        return entity;
    }

    private List<AttributeDTO> returnListDTO(List<Attribute> list, Integer itemId) {
        List<AttributeDTO> dTOList = new ArrayList<>();
        for (Attribute entity : list) {
            dTOList.add(mapTODTO(entity, itemId));
        }
        return dTOList;
    }

}
