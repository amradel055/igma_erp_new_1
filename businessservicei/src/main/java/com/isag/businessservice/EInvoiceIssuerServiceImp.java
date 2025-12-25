
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.EInvoiceIssuerDTO;
import com.isag.entity.EInvoiceIssuer;
import com.isag.entity.IsagUser;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class EInvoiceIssuerServiceImp implements EInvoiceIssuerService {

    @EJB
    private GenericDAO dao;
    
    
    @Override
    public String save(EInvoiceIssuerDTO dto, IsagUser isagUser) {
        dto = validateDTO(dto, isagUser);
        if(dto.getMsg()== null){
         EInvoiceIssuer entity = mapToEntity(dto, isagUser);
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
    public List<EInvoiceIssuerDTO> getIssueraListByBranchId(Integer branchId) {

        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        List<EInvoiceIssuer> list = dao.findListByQuery("SELECT i FROM EInvoiceIssuer i WHERE i.branchId.id=:branchId", params);
        return mapToDTOList(list);
    }

    private EInvoiceIssuerDTO validateDTO(EInvoiceIssuerDTO dto, IsagUser isagUser) {
        if (isagUser == null) {
            dto.setMsg("يجب تسجيل الدخول");
        }
        if (dto.getName() == null) {
            dto.setMsg("يجب ادخال اسم المستخدم  ");
            return dto;
        }
         if (dto.getType() == null) {
            dto.setMsg("يجب ادخال  نوع المستخدم  ");
            return dto;
        }
         if (dto.getStreet()== null) {
            dto.setMsg("يجب ادخال  اسم الشارع   ");
            return dto;
        }
          if (dto.getBuildingNumber()== null) {
            dto.setMsg("يجب ادخال رقم البنايه  ");
            return dto;
        }
        if (dto.getIssuerId() == null) {
            dto.setMsg("يجب ادخال الرقم القومي      ");
            return dto;
        }

        if (dto.getCountry() == null) {
            dto.setMsg("يجب ادخال البلد  ");
            return dto;
        }

        if (dto.getGovernate() == null) {
            dto.setMsg("يجب ادخال  المحافظه");
            return dto;
        }
        if (dto.getIssuerBranchId() == null) {
            dto.setMsg("يجب ادخال الرقم الضريبي للفرع  ");
            return dto;

        }
        if (dto.getRegionCity()== null) {
            dto.setMsg("يجب ادخال المدينه  ");
            return dto;
        }

        return dto;
    }

    private EInvoiceIssuer mapToEntity(EInvoiceIssuerDTO dto, IsagUser isagUser) {
        EInvoiceIssuer entity = new EInvoiceIssuer();

        entity.setId(dto.getId());
        entity.setAdditionalInfo(dto.getAdditionalInfo());
        entity.setBuildingNumber(dto.getBuildingNumber());
        entity.setCountry(dto.getCountry());
        entity.setFloor(dto.getFloor());
        entity.setIssuerBranchId(dto.getIssuerBranchId());
        entity.setIssuerId(dto.getIssuerId());
        entity.setLandmark(dto.getLandmark());
        entity.setType(dto.getType());
        entity.setPostalCode(dto.getPostalCode());
        entity.setRegionCity(dto.getRegionCity());
        entity.setRoom(dto.getRoom());
        entity.setStreet(dto.getStreet());
        entity.setName(dto.getName());
        entity.setGovernate(dto.getGovernate());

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

    private List<EInvoiceIssuerDTO> mapToDTOList(List<EInvoiceIssuer> entityList) {
        List<EInvoiceIssuerDTO> dtoList = new ArrayList<>();
        for (EInvoiceIssuer entity : entityList) {
            EInvoiceIssuerDTO dto = mapToDTO(entity);
            dtoList.add(dto);
        }
        return dtoList;
    }

    private EInvoiceIssuerDTO mapToDTO(EInvoiceIssuer entity) {
        EInvoiceIssuerDTO dto = new EInvoiceIssuerDTO();

        dto.setId(entity.getId());
        dto.setAdditionalInfo(entity.getAdditionalInfo());
        dto.setBuildingNumber(entity.getBuildingNumber());
        dto.setCountry(entity.getCountry());
        dto.setFloor(entity.getFloor());
        dto.setIssuerBranchId(entity.getIssuerBranchId());
        dto.setIssuerId(entity.getIssuerId());
        dto.setLandmark(entity.getLandmark());
        dto.setType(entity.getType());
        dto.setPostalCode(entity.getPostalCode());
        dto.setRegionCity(entity.getRegionCity());
        dto.setRoom(entity.getRoom());
        dto.setStreet(entity.getStreet());
        dto.setName(entity.getName());
        dto.setGovernate(entity.getGovernate());
        dto.setBranchId(entity.getBranchId() != null ? entity.getBranchId().getId() : null);
        dto.setCompanyId(entity.getCompanyId() != null ? entity.getCompanyId().getId() : null);
        dto.setCreatedDate(entity.getCreationDate());
        dto.setCreatedBy(entity.getCreatedBy().getId());

        return dto;
    }
}
