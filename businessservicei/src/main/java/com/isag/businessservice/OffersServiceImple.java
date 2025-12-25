/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.OffersDTO;
import com.isag.dto.OffersDetailsDTO;
import com.isag.entity.IsagUser;
import com.isag.entity.Offers;
import java.util.ArrayList;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class OffersServiceImple implements OffersService {

    @EJB
    private GenericDAO dao;
    @EJB
    private OffersDetailsService offersDetailsService;

    @Override
    public OffersDTO save(OffersDTO offersDTO, IsagUser isagUser) {
        Offers offers = mapToEntity(offersDTO, isagUser);
        offers = dao.updateEntity(offers);
        for (OffersDetailsDTO dto : offersDTO.getOffersDetailsDTOList()) {
            dto.setOfferId(offers.getId());
            offersDetailsService.save(dto, isagUser);
        }
        offersDTO = mapTODTO(offers);
        return offersDTO;

    }

    @Override
    public List<OffersDTO> saveList(List<OffersDTO> offersDTOList) {
        for (OffersDTO dto : offersDTOList) {
            dto = save(dto, null);
        }
        return offersDTOList;
    }

    @Override
    public void deleteItemDTO(OffersDTO dto, IsagUser isagUser) {
//        Offers offers = mapToEntity(dto, isagUser);
//        offers.setDeletedBy(isagUser);
//        offers.setDeletionDate(new Date());
//        
        for (OffersDetailsDTO detailDto : dto.getOffersDetailsDTOList()) {
            offersDetailsService.deleteOffersDTO(detailDto.getId(), isagUser);
        }
        dao.deleteEntity(dto.getId());
    }

    @Override
    public OffersDTO findOfferDTOById(Integer id) {
        Offers offers = dao.findEntityById(Offers.class, id);
        return mapTODTO(offers);
    }

    public OffersDTO addOffers(Offers offers) {
        return mapTODTO(dao.updateEntity(offers));
    }

    public OffersDTO updateOffers(Offers offers) {
        return mapTODTO(dao.updateEntity(offers));
    }

    public void deleteOffers(Offers offers) {
        dao.deleteEntity(offers);
    }

    @Override
    public List<OffersDTO> getallOffersByBranchIdDTO(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<Offers> offersList = dao.findListByQuery("SELECT g from Offers g WHERE g.branchId.id =:branchId", params);
        return returnListDTO(offersList);
    }

    @Override
    public List<OffersDTO> getallOffersByitemId(Integer itemId) {
        Map<String, Object> params = new HashMap<>();
        params.put("itemId", itemId);
        params.put("date", new Date());
        List<Offers> offersList = dao.findListByQuery("SELECT o.offerId FROM OffersDetails o WHERE o.itemId.id = :itemId AND :date BETWEEN o.offerId.dateFrom AND o.offerId.dateTo ", params);
        return returnListDTO(offersList);
    }

    @Override
    public OffersDTO getallOffersByitemIdLast(Integer itemId) {
        Map<String, Object> params = new HashMap<>();
        params.put("itemId", itemId);
        params.put("date", new Date());
        List<Offers> offersList = dao.findListByQuery("SELECT o.offerId FROM OffersDetails o WHERE o.itemId.id = :itemId AND :date BETWEEN o.offerId.dateFrom AND o.offerId.dateTo ", params);
        if (offersList != null && !offersList.isEmpty()) {
            OffersDTO dto = mapTODTO(offersList.get(0));
            return dto;
        }
        return null;
    }

    public OffersDTO mapTODTO(Offers entity) {

        OffersDTO dTO = initMapToDTO(entity);

        return dTO;
    }

    private OffersDTO initMapToDTO(Offers entity) {
        OffersDTO dTO = new OffersDTO();
        dTO.setIndex(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setId(entity.getId());
        dTO.setDateFrom(entity.getDateFrom());
        dTO.setDateTo(entity.getDateTo());
        dTO.setName(entity.getName());
        dTO.setOfferMax(entity.getMaxValue());
        dTO.setOfferMin(entity.getMinValue());
        dTO.setOfferLimit(entity.getOfferLimit());
        dTO.setOfferType(entity.getOfferType());
        dTO.setOfferValue(entity.getOfferValue());
        dTO.setDescribtion(entity.getDescribtion());
//        dTO.setDeletedDate(entity.getDeletionDate());
//        dTO.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        dTO.setOffersDetailsDTOList(offersDetailsService.offersDetailsDTOList(entity.getId()));
        dTO.setBranchId(entity.getBranchId().getId());
        if (dTO.getOfferType() == 0) {
            dTO.setOfferTypeName("نسبة");
        } else {
            dTO.setOfferTypeName("قيمة ");

        }

        return dTO;
    }

    public Offers mapToEntity(OffersDTO dTO, IsagUser isagUser) {

        Offers entity = new Offers();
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
        entity.setBranchId(isagUser.getBranchId());
//        IgmaOwner owner = new IgmaOwner();
//        owner.setId(dTO.getIgmaOwnerId());
//        entity.setOwnerId(owner);
        entity.setDateFrom(dTO.getDateFrom());
        entity.setDateTo(dTO.getDateTo());
        entity.setName(dTO.getName());
        entity.setMaxValue(dTO.getOfferMax());
        entity.setMinValue(dTO.getOfferMin());
        entity.setOfferLimit(dTO.getOfferLimit());
        entity.setOfferType(dTO.getOfferType());
        entity.setOfferValue(dTO.getOfferValue());
        entity.setDescribtion(dTO.getDescribtion());
        return entity;
    }

    private List<OffersDTO> returnListDTO(List<Offers> list) {
        List<OffersDTO> dTOList = new ArrayList<>();
        for (Offers entity : list) {
            dTOList.add(mapTODTO(entity));
        }
        return dTOList;
    }

}
