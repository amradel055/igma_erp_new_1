/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.api.dto.EntertainmentEventsDTOAPI;
import com.isag.core.GenericDAO;
import com.isag.entity.Branch;
import com.isag.entity.EntertainmentEvents;
import com.isag.entity.InvOrganizationSite;
import com.isag.entity.IsagUser;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class EntertainmentEventsServiceImpl implements EntertainmentEventsService {

    @EJB
    private GenericDAO dao;
    @EJB
    private OrganizationSiteService organizationSiteService;

    @Override
    public EntertainmentEventsDTOAPI save(EntertainmentEventsDTOAPI entertainmentEventsDTOAPI, IsagUser isagUser) {

        EntertainmentEvents entertainmentEvents = mapToEntity(entertainmentEventsDTOAPI, isagUser);
        try {
            entertainmentEvents = dao.updateEntity(entertainmentEvents);
            entertainmentEventsDTOAPI = mapTODTO(entertainmentEvents);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return entertainmentEventsDTOAPI;

    }

    @Override
    public List<EntertainmentEventsDTOAPI> saveList(List<EntertainmentEventsDTOAPI> entertainmentEventsDTOAPIs, IsagUser isagUser) {

        for (EntertainmentEventsDTOAPI dTO : entertainmentEventsDTOAPIs) {
            dTO = save(dTO, isagUser);
        }
        
        return entertainmentEventsDTOAPIs;
    }

    @Override
    public void deleteItemDTO(Integer id) {
        dao.deleteEntity(id);
    }

    @Override
    public EntertainmentEventsDTOAPI findEntertainmentEventsDTOById(Integer id) {
        EntertainmentEvents entertainmentEvents = dao.findEntityById(EntertainmentEvents.class, id);
        return mapTODTO(entertainmentEvents);
    }

    @Override
    public List<EntertainmentEventsDTOAPI> getallEntertainmentEventsByBranchIdDTO(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<EntertainmentEvents> list = dao.findListByQuery("SELECT g from EntertainmentEvents g WHERE g.branchId.id =:branchId ", params);
        return returnListDTO(list);
    }

    private List<EntertainmentEventsDTOAPI> returnListDTO(List<EntertainmentEvents> list) {
        List<EntertainmentEventsDTOAPI> addtionsDTOList = new ArrayList<>();
        if (list != null && !list.isEmpty()) {
            for (EntertainmentEvents entity : list) {
                addtionsDTOList.add(mapTODTO(entity));
            }
        }
        return addtionsDTOList;
    }

    public EntertainmentEventsDTOAPI getAddtionsDTOById(Integer id) {
        EntertainmentEvents entertainmentEvents = dao.findEntityById(EntertainmentEvents.class, id);
        return mapTODTO(entertainmentEvents);
    }

    public EntertainmentEventsDTOAPI mapTODTO(EntertainmentEvents entity) {

        return initMapToDTO(entity);
    }

    private EntertainmentEventsDTOAPI initMapToDTO(EntertainmentEvents entity) {
        EntertainmentEventsDTOAPI dTO = new EntertainmentEventsDTOAPI();
        dTO.setIndex(entity.getId());
        dTO.setId(entity.getId());
        dTO.setCreatedDate(entity.getCreationDate());
        dTO.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dTO.setArea(entity.getArea());
        dTO.setValue(entity.getValue());
        dTO.setPayedValue(entity.getPayedValue());
        dTO.setBothNum(entity.getBothNum());
        dTO.setCityName(entity.getCityName());
        dTO.setFirstAccountNumber(entity.getFirstAccountNumber());
        dTO.setFirstSide(entity.getFirstSide());
        dTO.setIbnNumber(entity.getIbnNumber());
        dTO.setHallName(entity.getHallName());
        dTO.setCountryName(entity.getCountryName());
        
        if (entity.getOrganizationId() != null) {
            dTO.setOrganizationSite(organizationSiteService.mapToDTOSmall(entity.getOrganizationId()));// here
        }
        dTO.setOrganizationId(entity.getOrganizationId() == null ? null : entity.getOrganizationId().getId());
        dTO.setOrganizationMobile(entity.getOrganizationId() == null ? null : entity.getOrganizationId().getMobile());
        dTO.setOrganizationName(entity.getOrganizationId() == null ? null : entity.getOrganizationId().getName());
        dTO.setPeriod(entity.getPeriod());
        dTO.setPeriodFrom(entity.getPeriodFrom());
        dTO.setPeriodTo(entity.getPeriodTo());
        dTO.setSecondSide(entity.getSecondSide());
        dTO.setSerial(entity.getSerial());
        dTO.setDate(entity.getDate());
        dTO.setRemarks(entity.getRemarks());

        return dTO;
    }

    public EntertainmentEvents mapToEntity(EntertainmentEventsDTOAPI dTO, IsagUser isagUser) {

        EntertainmentEvents entity = new EntertainmentEvents();

        entity.setId(dTO.getId());
        entity.setDate(dTO.getDate());
        entity.setRemarks(dTO.getRemarks());
        entity.setArea(dTO.getArea());
        entity.setValue(dTO.getValue());
        entity.setPayedValue(dTO.getPayedValue());
        entity.setBothNum(dTO.getBothNum());
        entity.setCityName(dTO.getCityName());
        entity.setFirstAccountNumber(dTO.getFirstAccountNumber());
        entity.setFirstSide(dTO.getFirstSide());
        entity.setIbnNumber(dTO.getIbnNumber());
        entity.setHallName(dTO.getHallName());
        entity.setCountryName(dTO.getCountryName());
        if (dTO.getOrganizationId() != null) {
            InvOrganizationSite invOrganizationSite = new InvOrganizationSite();
            invOrganizationSite.setId(dTO.getOrganizationId());
            entity.setOrganizationId(invOrganizationSite);
        }else if (dTO.getOrganizationSite() != null) {
            InvOrganizationSite invOrganizationSite = new InvOrganizationSite();
            invOrganizationSite.setId(dTO.getOrganizationSite().getId());
            entity.setOrganizationId(invOrganizationSite);
        }
        
        
        
        entity.setPeriod(dTO.getPeriod());
        entity.setPeriodFrom(dTO.getPeriodFrom());
        entity.setPeriodTo(dTO.getPeriodTo());
        entity.setSecondSide(dTO.getSecondSide());
        entity.setSerial(dTO.getSerial());

        if (isagUser != null) {
            if (dTO.getId() == null) {
                entity.setCreatedBy(isagUser);
                entity.setCreationDate(new Date());
            } else {
                IsagUser isagUser1 = new IsagUser();
                isagUser1.setId(dTO.getCreatedBy());
                entity.setCreatedBy(isagUser1);
                entity.setCreationDate(dTO.getCreatedDate());
                entity.setId(dTO.getId());
                entity.setModificationDate(new Date());
                entity.setModifiedBy(isagUser);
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

        return entity;
    }

    @Override
    public List<EntertainmentEventsDTOAPI> getallAddtionsBYOrganizationId(Integer organizationId) {
        Map<String, Object> params = new HashMap<>();
        params.put("organizationId", organizationId);
        List<EntertainmentEvents> list = dao.findListByQuery("SELECT g from EntertainmentEvents g WHERE g.organizationId.id =:organizationId ", params);
        return returnListDTO(list);
    }
    
    @Override
    public EntertainmentEventsDTOAPI getallAddtionsBYSerial(Integer serial) {
        Map<String, Object> params = new HashMap<>();
        params.put("serial", serial);
        List<EntertainmentEvents> list = dao.findListByQuery("SELECT g from EntertainmentEvents g WHERE g.serial =:serial ", params);
        return (list != null && !list.isEmpty() && list.get(0) != null) ?  mapTODTO(list.get(0)) : null;
    }
    
    @Override
    public List<EntertainmentEventsDTOAPI> getALLEntertainmentEventsByTypeAndBranchId(int first, int pageSize, String sortField, Boolean asc, Integer branchId, Map<String, Object> filters) {
        filters.put("branchId", branchId);
        StringBuilder builder = new StringBuilder();
        builder.append("SELECT s FROM EntertainmentEvents s WHERE  s.branchId.id = :branchId ");
        appendFilter(filters, builder);
        builder.append(" order by s.serial DESC");
        List<EntertainmentEvents> details = dao.findListByQuery(builder.toString(), filters, first, pageSize);
        return returnListDTO(details);
    }
    
    @Override
    public Long getTotalRegistors(Integer branchId, Map<String, Object> filters) {
        StringBuilder builder = new StringBuilder();
        filters.put("branchId", branchId);
        builder.append("SELECT count(s) FROM EntertainmentEvents s WHERE   s.branchId.id = :branchId ");
        appendFilter(filters, builder);
        Long details = dao.findEntityByQuery(builder.toString(), filters);
        return details == null ? 0 : details;
    }

    private void appendFilter(Map<String, Object> filters, StringBuilder builder) {
        if (filters.get("globalFilter") != null && !filters.get("globalFilter").toString().isEmpty()) {
            String filter = " and (  s.organizationId.name like CONCAT('%',:globalFilter ,'%') OR s.organizationId.phone like CONCAT('%',:globalFilter ,'%') OR s.organizationId.mobile like CONCAT('%',:globalFilter ,'%') OR s.organizationId.nationId like CONCAT('%',:globalFilter ,'%')  OR s.remarks like CONCAT('%',:globalFilter ,'%'))";
            builder.append(filter);
        } else {
            filters.remove("globalFilter");
        }
    }

}
