/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.OffersDetailsDTO;
import com.isag.entity.IsagUser;
import com.isag.entity.Offers;
import com.isag.entity.OffersDetails;
import com.isag.entity.ResItem;
import com.isag.entity.ResItemGroup;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class OffersDetailsServiceImple implements OffersDetailsService {

    @EJB
    private GenericDAO dao;

    @Override
    public OffersDetailsDTO save(OffersDetailsDTO offersDetailsDTO, IsagUser isagUser) {
        OffersDetails offersDetails = mapToEntity(offersDetailsDTO, isagUser);
        offersDetails = dao.updateEntity(offersDetails);
        offersDetailsDTO = mapTODTO(offersDetails);
        return offersDetailsDTO;
    }

    @Override
    public void deleteOffersDTO(Integer id, IsagUser isagUser) {
        dao.deleteEntity(id);
//        OffersDetails offersDetails = dao.findEntityById(OffersDetails.class, id);
//        offersDetails.setDeletedBy(isagUser);
//        offersDetails.setDeletionDate(new Date());
//        dao.updateEntity(offersDetails);
    }

    @Override
    public List<OffersDetailsDTO> offersDetailsDTOList(Integer offerId) {
        Map<String, Object> params = new HashMap<>();
        params.put("offerId", offerId);
        List<OffersDetails> offersDetailList = dao.findListByQuery("SELECT g from OffersDetails g WHERE g.offerId.id =:offerId ", params);
        return returnListDTO(offersDetailList);

    }

    public OffersDetailsDTO addOffers(OffersDetails offersDetail) {
        return mapTODTO(dao.updateEntity(offersDetail));
    }

    public OffersDetailsDTO updateOffers(OffersDetails offersDetail) {
        return mapTODTO(dao.updateEntity(offersDetail));
    }

    public void deleteOffers(OffersDetails offersDetail) {
        dao.deleteEntity(offersDetail);
    }

    public OffersDetailsDTO mapTODTO(OffersDetails entity) {

        OffersDetailsDTO dTO = initMapToDTO(entity);

        return dTO;
    }

    private OffersDetailsDTO initMapToDTO(OffersDetails entity) {
        OffersDetailsDTO dTO = new OffersDetailsDTO();
        dTO.setIndex(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setId(entity.getId());
        dTO.setItemId(entity.getItemId() != null ? entity.getItemId().getId() : null);
        dTO.setGroupId(entity.getGroupId() != null ? entity.getGroupId().getId() : null);
        dTO.setOfferId(entity.getOfferId() != null ? entity.getOfferId().getId() : null);
        dTO.setStatus(entity.getStatus());
//        dTO.setDeletedDate(entity.getDeletionDate());
//        dTO.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        return dTO;
    }

    public OffersDetails mapToEntity(OffersDetailsDTO dTO, IsagUser isagUser) {

        OffersDetails entity = new OffersDetails();

        if (dTO.getId() == null) {
            entity.setCreatedBy(isagUser);
            entity.setCreationDate(new Date());

        } else {
            entity.setId(dTO.getId());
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

//        IgmaOwner owner = new IgmaOwner();
//        owner.setId(dTO.getIgmaOwnerId());
//        entity.setOwnerId(owner);
        if (dTO.getItemId() != null) {
            ResItem item = new ResItem();
            item.setId(dTO.getItemId());
            entity.setItemId(item);
        }
        if (dTO.getGroupId() != null) {
            ResItemGroup group = new ResItemGroup();
            group.setId(dTO.getGroupId());
            entity.setGroupId(group);
        }

        Offers offers = new Offers();
        offers.setId(dTO.getOfferId());
        entity.setOfferId(offers);
        entity.setStatus(dTO.getStatus());

        return entity;
    }

    private List<OffersDetailsDTO> returnListDTO(List<OffersDetails> list) {
        List<OffersDetailsDTO> dTOList = new ArrayList<>();
        for (OffersDetails entity : list) {
            dTOList.add(mapTODTO(entity));
        }
        return dTOList;
    }

}
