/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.SliderDTO;
import com.isag.entity.IsagScreen;
import com.isag.entity.IsagUser;
import com.isag.entity.Slider;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;


@Stateless
public class SliderServiceImple implements SliderService {

    @EJB
    private GenericDAO dao;

    public SliderDTO save(SliderDTO sliderDTO, IsagUser igmaUser) {
        Slider slider = mapTOEntity(sliderDTO, igmaUser);
        slider = dao.updateEntity(slider);
        sliderDTO = mapTODTO(slider);
        return sliderDTO;
    }

    public void deleteSliderDTO(Integer id) {
        Slider slider = new Slider();
        slider.setId(id);
        dao.deleteEntity(slider);
    }

    public SliderDTO findSliderDTOById(Integer id) {
        Slider slider = dao.findEntityById(Slider.class, id);
        return mapTODTO(slider);
    }

    @Override
    public List<SliderDTO> getallSliderByBranchIdDTO(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<Slider> sliderList = dao.findListByQuery("SELECT g from Slider g WHERE g.branchId.id =:branchId ", params);
        return returnListDTO(sliderList);
    }

    @Override

    public List<SliderDTO> getallSliderByappIdAndPageIdAndPositionNumber(Integer branchId, Integer pageId, Integer positonNumber) {
        Map<String, Object> params = new HashMap<>();
        params.put("pageId", pageId);
        params.put("branchId", branchId);
        params.put("positonNumber", positonNumber);
        List<Slider> sliderList = dao.findListByQuery("SELECT g from Slider g WHERE g.branchId.id =:branchId AND g.pageNumber.id =:pageId AND g.positionNumber =:positionNumber", params);
        return returnListDTO(sliderList);
    }

   
    @Override
    public List<SliderDTO> getallSliderByAppIdDTOByType(Integer branchId, Integer itemType) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        params.put("itemType", itemType);
        List<Slider> sliderList = dao.findListByQuery("SELECT g from Slider g WHERE g.branchId.id =:branchId AND g.itemType =:itemType AND :date BETWEEN g.dateFrom AND g.dateTo ", params);
        return returnListDTO(sliderList);
    }

    
      @Override
    public List<SliderDTO> getallSliderByAppIdDTO(Integer branchId , Date date) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        params.put("date", date);
        List<Slider> sliderList = dao.findListByQuery("SELECT g from Slider g WHERE g.branchId.id =:branchId AND :date BETWEEN g.dateFrom AND g.dateTo ", params);
        return returnListDTO(sliderList);
    }

    private List<SliderDTO> returnListDTO(List<Slider> list) {
        List<SliderDTO> sliderDTOList = new ArrayList<>();
        for (Slider entity : list) {
            sliderDTOList.add(mapTODTO(entity));
        }
        return sliderDTOList;
    }

    public SliderDTO mapTODTO(Slider entity) {
        SliderDTO dTO = new SliderDTO();
        dTO.setId(entity.getId());
        dTO.setIndex(entity.getId());
        dTO.setName(entity.getName());
        dTO.setImgUrl(entity.getImgUrl());
        dTO.setTitle(entity.getTitle());

        if (entity.getDateFrom() != null) {
            dTO.setDateFrom(entity.getDateFrom());
        }
        if (entity.getDateTo() != null) {
            dTO.setDateTo(entity.getDateTo());

        }
        dTO.setItemId(entity.getItemId());
        dTO.setPageNumber(entity.getPageNumber() != null ? entity.getPageNumber().getId() : null);
        dTO.setPositionNumber(entity.getPositionNumber());
        dTO.setItemType(entity.getItemType());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setPageName(entity.getPageNumber() != null ? entity.getPageNumber().getNamear() : null);
        if (entity.getPositionNumber() != null) {
            switch (entity.getPositionNumber()) {
                case 0:
                    dTO.setSliderPosition("اعلي الصفحة");
                    break;
                case 1:
                    dTO.setSliderPosition("وسط الصفحة");
                    break;
                case 2:
                    dTO.setSliderPosition("اخر الصفحة");
                    break;

            }
        }

        if (entity.getItemType() != null) {
            switch (entity.getItemType()) {
                case 0:
                    dTO.setTypeName("منتج");
                    break;
                case 1:
                    dTO.setTypeName("قسم");
                    break;
                case 2:
                    dTO.setTypeName("الاكثر مبيعا");
                    break;
                case 3:
                    dTO.setTypeName("العروض");
                    break;
                case 4:
                    dTO.setTypeName("اكتشف المذيد");
                    break;
                case 5:
                    dTO.setTypeName("عروض");
                    break;

            }
        }
        return dTO;
    }

    public Slider mapTOEntity(SliderDTO dTO, IsagUser igmaUser) {
        Slider entity = new Slider();
        entity.setName(dTO.getName());
        entity.setImgUrl(dTO.getImgUrl());
        entity.setTitle(dTO.getTitle());
        entity.setItemId(dTO.getItemId());
        if (dTO.getPageNumber() != null) {
            IsagScreen screen = new IsagScreen();
            screen.setId(dTO.getPageNumber());
            entity.setPageNumber(screen);
        }

        if (dTO.getDateFrom() != null) {
            entity.setDateFrom(dTO.getDateFrom());

        }

        if (dTO.getDateTo() != null) {
            entity.setDateTo(dTO.getDateTo());

        }
        entity.setPositionNumber(dTO.getPositionNumber());
        entity.setItemType(dTO.getItemType());
        entity.setId(dTO.getId());
        entity.setBranchId(igmaUser.getBranchId());
        entity.setCompanyId(igmaUser.getCompanyId());

        if (dTO.getId() == null) {
            entity.setCreationDate(new Date());
            entity.setCreatedBy(igmaUser);
        } else {
            entity.setCreationDate(dTO.getCreatedDate());
            entity.setCreatedBy(new IsagUser(dTO.getCreatedBy()));
            entity.setModificationDate(new Date());
            entity.setModifiedBy(igmaUser);

        }

        return entity;
    }

 

    

}
