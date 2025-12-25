package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.TaxSubTypesDTO;
import com.isag.entity.IsagUser;
import com.isag.entity.TaxSubTypes;
import com.isag.entity.TaxTypes;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class TaxSubTypeServiceImp implements TaxSubTypesService {

    @EJB
    private GenericDAO dao;

    @Override
    public String save(TaxSubTypesDTO dto, IsagUser isagUser) {
        dto = validateDTO(dto, isagUser);
        if (dto.getMsg() == null) {
            TaxSubTypes entity = mapToEntity(dto, isagUser);
            try {
                dao.updateEntity(entity);
            } catch (Exception e) {
                return "حدثت مشكله اثناء الحفظ";
            }
            return "تم الحفظ بنجاح";
        } else {
            return dto.getMsg();
        }
    }

    @Override
    public List<TaxSubTypesDTO> getTaxSubTypesListByBranchId(Integer branchId) {

        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        List<TaxSubTypes> list = dao.findListByQuery("SELECT t FROM TaxSubTypes t WHERE t.branchId.id=:branchId", params);
        return mapToDTOList(list);
    }

    private TaxSubTypesDTO validateDTO(TaxSubTypesDTO dto, IsagUser isagUser) {
        if (isagUser == null) {
            dto.setMsg("يجب تسجيل الدخول");
        }
        if (dto.getCode() == null) {
            dto.setMsg("يجب ادخال  كود الضريبه  ");
            return dto;
        }
        if (dto.getEnglishDescription() == null) {
            dto.setMsg("يجب ادخال  وصف الضريبه بالانجليزيه  ");
            return dto;
        }
        if (dto.getArabicDescription() == null) {
            dto.setMsg("يجب ادخال وصف الضريبه باللغه العربيه  ");
            return dto;
        }
        if (dto.getTaxTypeId() == null) {
            dto.setMsg("يجب ادخال مجموعه لضرائب ");
            return dto;
        }

        return dto;
    }

    private TaxSubTypes mapToEntity(TaxSubTypesDTO dto, IsagUser isagUser) {
        TaxSubTypes entity = new TaxSubTypes();

        entity.setId(dto.getId());
        entity.setCode(dto.getCode());
        entity.setEnglishDescription(dto.getEnglishDescription());
        entity.setArabicDescription(dto.getArabicDescription());
        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());

        if (dto.getTaxTypeId() != null) {
            TaxTypes taxTypes = new TaxTypes();
            taxTypes.setId(dto.getTaxTypeId());
            entity.setTaxTypeId(taxTypes);
        }

        if (dto.getId() == null) {
            entity.setCreationDate(new Date());
            entity.setCreatedBy(isagUser);
        } else {
            IsagUser user = new IsagUser();
            user.setId(dto.getCreatedBy());
            entity.setCreationDate(dto.getCreatedDate());
            entity.setCreatedBy(user);
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser);
        }

        return entity;
    }

    private List<TaxSubTypesDTO> mapToDTOList(List<TaxSubTypes> entityList) {
        List<TaxSubTypesDTO> dtoList = new ArrayList<>();
        for (TaxSubTypes entity : entityList) {
            TaxSubTypesDTO dto = mapToDTO(entity);
            dtoList.add(dto);
        }
        return dtoList;
    }

    private TaxSubTypesDTO mapToDTO(TaxSubTypes entity) {
        TaxSubTypesDTO dto = new TaxSubTypesDTO();

        dto.setId(entity.getId());
        dto.setTaxTypeId(entity.getTaxTypeId() != null ? entity.getTaxTypeId().getId() : null);
        dto.setCode(entity.getCode());
        dto.setArabicDescription(entity.getArabicDescription());
        dto.setEnglishDescription(entity.getEnglishDescription());
        dto.setBranchId(entity.getBranchId() != null ? entity.getBranchId().getId() : null);
        dto.setCompanyId(entity.getCompanyId() != null ? entity.getCompanyId().getId() : null);
        dto.setCreatedDate(entity.getCreationDate());
        dto.setCreatedBy(entity.getCreatedBy().getId());

        return dto;
    }
}
