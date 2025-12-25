
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.TaxTypesDTO;
import com.isag.entity.IsagUser;
import com.isag.entity.TaxTypes;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class TaxTypeServiceImp implements TaxTypesService {

    @EJB
    private GenericDAO dao;
    
    
    @Override
    public String save(TaxTypesDTO dto, IsagUser isagUser) {
        dto = validateDTO(dto, isagUser);
        if(dto.getMsg()== null){
         TaxTypes entity = mapToEntity(dto, isagUser);
          try{
           dao.updateEntity(entity);
          }catch(Exception e){
           return "حدثت مشكله اثناء الحفظ" ;
          }
         return "تم الحفظ بنجاح" ;
        }else{
         return dto.getMsg();
        }
    }
    
    @Override
    public List<TaxTypesDTO> getTaxTypesListByBranchId(Integer branchId) {

        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        List<TaxTypes> list = dao.findListByQuery("SELECT t FROM TaxTypes t WHERE t.branchId.id=:branchId", params);
        return mapToDTOList(list);
    }

    private TaxTypesDTO validateDTO(TaxTypesDTO dto, IsagUser isagUser) {
        if (isagUser == null) {
            dto.setMsg("يجب تسجيل الدخول");
        }
        if (dto.getCode() == null) {
            dto.setMsg("يجب ادخال  كود الضريبه  ");
            return dto;
        }
         if (dto.getEnglishDescription()== null ) {
            dto.setMsg("يجب ادخال  وصف الضريبه بالانجليزيه  ");
            return dto;
        }
         if (dto.getArabicDescription()== null) {
            dto.setMsg("يجب ادخال وصف الضريبه باللغه العربيه  ");
            return dto;
        }
   

        return dto;
    }

    private TaxTypes mapToEntity(TaxTypesDTO dto, IsagUser isagUser) {
        TaxTypes entity = new TaxTypes();

        entity.setId(dto.getId());
        entity.setCode(dto.getCode());
        entity.setEnglishDescription(dto.getEnglishDescription());
        entity.setArabicDescription(dto.getArabicDescription());

        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());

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

    private List<TaxTypesDTO> mapToDTOList(List<TaxTypes> entityList) {
        List<TaxTypesDTO> dtoList = new ArrayList<>();
        for (TaxTypes entity : entityList) {
            TaxTypesDTO dto = mapToDTO(entity);
            dtoList.add(dto);
        }
        return dtoList;
    }

    private TaxTypesDTO mapToDTO(TaxTypes entity) {
        TaxTypesDTO dto = new TaxTypesDTO();

        dto.setId(entity.getId());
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
