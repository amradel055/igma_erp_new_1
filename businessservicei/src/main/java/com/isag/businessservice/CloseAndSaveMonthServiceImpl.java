/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.CloseAndSaveMonthDTO;
import com.isag.dto.GlYearDTO;
import com.isag.entity.Branch;
import com.isag.entity.CloseAndSaveMonth;
import com.isag.entity.GlYear;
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
 * @author hq004
 */
@Stateless
public class CloseAndSaveMonthServiceImpl implements CloseAndSaveMonthService {

    @EJB
    private GenericDAO dao;

    @Override
    public void deleteCloseAndSaveMonth(CloseAndSaveMonth CloseAndSaveMonth) {
        dao.deleteEntity(CloseAndSaveMonth);
    }

    @Override
    public List<CloseAndSaveMonth> getAllCloseAndSaveMonths() {
        return dao.findAll(CloseAndSaveMonth.class);
    }

    @Override
    public CloseAndSaveMonth addCloseAndSaveMonth(CloseAndSaveMonth CloseAndSaveMonth) {
        return dao.updateEntity(CloseAndSaveMonth);
    }

    @Override
    public CloseAndSaveMonth findCloseAndSaveMonth(Integer CloseAndSaveMonthId) {
        return dao.findEntityById(CloseAndSaveMonth.class, CloseAndSaveMonthId);
    }

    @Override
    public CloseAndSaveMonth updateCloseAndSaveMonth(CloseAndSaveMonth CloseAndSaveMonth) {
        return dao.updateEntity(CloseAndSaveMonth);
    }

    @Override
    public List<CloseAndSaveMonth> getAllCloseAndSaveMonthsByBranchId(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        return dao.findListByQuery("SELECT c FROM CloseAndSaveMonth c WHERE c.branchId.id =:branchId", params);

    }

    @Override
    public List<CloseAndSaveMonth> findCloseAndSaveMonth(Integer monthId, Integer monthNumber, Integer yearId, Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("monthNumber", monthNumber);
        params.put("yearId", yearId);
        params.put("branchId", branchId);

        String query = "SELECT c FROM CloseAndSaveMonth c WHERE c.branchId.id =:branchId and c.year.id = :yearId and c.monthNumber = :monthNumber";
        if (monthId != null && monthId > 0) {
            query += " And c.id != :monthId";
            params.put("monthId", monthId);
        }

        return dao.findListByQuery(query, params);

    }

    @Override
    public List<CloseAndSaveMonth> getCloseAndSaveMonthsByYearIdAndMounthNumberAndBranchId(Integer branchId, Integer yearId, Integer monthNumber) {
        Map<String, Object> params = new HashMap<>();

        params.put("branchId", branchId);
        params.put("yearId", yearId);
        params.put("monthNumber", monthNumber);
        return dao.findListByQuery("SELECT c FROM CloseAndSaveMonth c "
                + "WHERE c.branchId.id =:branchId AND c.year.id = :yearId AND c.monthNumber = :monthNumber AND c.status= 1 ", params);
    }
 @Override
    public boolean isCloseAndSaveMonthsByYearIdAndMounthNumberAndBranchIdExist(Integer branchId, Integer yearId, Integer monthNumber) {
        Map<String, Object> params = new HashMap<>();

        params.put("branchId", branchId);
        params.put("yearId", yearId);
        params.put("monthNumber", monthNumber);
        List<CloseAndSaveMonth> closeAndSaveMonthList
                = dao.findListByQuery("SELECT c FROM CloseAndSaveMonth c "
                        + "WHERE c.branchId.id =:branchId AND c.year.id = :yearId AND c.monthNumber = :monthNumber AND c.status= 1 ", params);
        if (closeAndSaveMonthList != null && !closeAndSaveMonthList.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public CloseAndSaveMonthDTO update(CloseAndSaveMonthDTO dto, IsagUser user) {
        return save(dto, user);
    }

    @Override
    public boolean existsByMonthAndYearAndBranch(Integer month, Integer year, Integer branchId) {
        return isCloseAndSaveMonthsByYearIdAndMounthNumberAndBranchIdExist(branchId, year, month);
    }

    @Override
    public void delete(Integer id) {
        CloseAndSaveMonth entity = dao.findEntityById(CloseAndSaveMonth.class, id);
        if (entity != null) {
            dao.deleteEntity(entity);
        }
    }

    @Override
    public CloseAndSaveMonthDTO save(CloseAndSaveMonthDTO dto, IsagUser user) {
        CloseAndSaveMonth entity = mapFromDTO(dto, user);
        CloseAndSaveMonth savedEntity = dao.updateEntity(entity);
        return mapToDTO(savedEntity);
    }

    @Override
    public List<CloseAndSaveMonthDTO> findByBranch(Integer branchId) {
        List<CloseAndSaveMonth> entities = getAllCloseAndSaveMonthsByBranchId(branchId);
        List<CloseAndSaveMonthDTO> dtoList = new ArrayList<>();
        if (entities != null) {
            for (CloseAndSaveMonth entity : entities) {
                dtoList.add(mapToDTO(entity));
            }
        }
        return dtoList;
    }

    @Override
    public CloseAndSaveMonthDTO findById(Integer id) {
        CloseAndSaveMonth entity = findCloseAndSaveMonth(id);
        if (entity != null) {
            return mapToDTO(entity);
        }
        return null;
    }

    private CloseAndSaveMonthDTO mapToDTO(CloseAndSaveMonth entity) {
        CloseAndSaveMonthDTO dto = new CloseAndSaveMonthDTO();
        dto.setId(entity.getId());
        dto.setMonthNumber(entity.getMonthNumber());
        dto.setMonthName(entity.getMonthName());
        dto.setStatus(entity.getStatus());

        if (entity.getBranchId() != null) {
            dto.setBranchId(entity.getBranchId().getId());
        }

        if (entity.getYear() != null) {
            GlYearDTO yearDTO = new GlYearDTO();
            yearDTO.setId(entity.getYear().getId());
            yearDTO.setYear(entity.getYear().getYear());
            yearDTO.setName(entity.getYear().getName());
            yearDTO.setDateFrom(entity.getYear().getDateFrom());
            yearDTO.setDateTo(entity.getYear().getDateTo());
            yearDTO.setOpenning(entity.getYear().getOpenning());
            yearDTO.setIsDefault(entity.getYear().getIsDefault());
            if (entity.getYear().getBranchId() != null) {
                yearDTO.setBranchId(entity.getYear().getBranchId().getId());
            }
            dto.setYear(yearDTO);
        }

        dto.setCreatedDate(entity.getCreationDate());
        if (entity.getCreatedBy() != null) {
            dto.setCreatedBy(entity.getCreatedBy().getId());
        }
        dto.setModificationDate(entity.getModificationDate());
        if (entity.getModifiedBy() != null) {
            dto.setModifiedBy(entity.getModifiedBy().getId());
        }

        return dto;
    }

    private CloseAndSaveMonth mapFromDTO(CloseAndSaveMonthDTO dto, IsagUser user) {
        CloseAndSaveMonth entity;

        if (dto.getId() != null) {
            entity = dao.findEntityById(CloseAndSaveMonth.class, dto.getId());
            if (entity == null) {
                entity = new CloseAndSaveMonth();
            }
            entity.setModificationDate(new Date());
            entity.setModifiedBy(user);
        } else {
            entity = new CloseAndSaveMonth();
            entity.setCreationDate(new Date());
            entity.setCreatedBy(user);
        }

        entity.setMonthNumber(dto.getMonthNumber());
        entity.setMonthName(dto.getMonthName());
        entity.setStatus(dto.getStatus());

        if (dto.getBranchId() != null) {
            Branch branch = new Branch();
            branch.setId(dto.getBranchId());
            entity.setBranchId(branch);
        } else if (user.getBranchId() != null) {
            entity.setBranchId(user.getBranchId());
        }

        if (dto.getYear() != null && dto.getYear().getId() != null) {
            GlYear year = new GlYear();
            year.setId(dto.getYear().getId());
            entity.setYear(year);
        }

        return entity;
    }

}
