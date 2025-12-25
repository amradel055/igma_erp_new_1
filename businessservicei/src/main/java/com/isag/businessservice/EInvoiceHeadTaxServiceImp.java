package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.EInvoiceHeadTaxDTO;
import com.isag.entity.EInvoiceHead;
import com.isag.entity.EInvoiceHeadTax;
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
public class EInvoiceHeadTaxServiceImp implements EInvoiceHeadTaxService {

    @EJB
    private GenericDAO dao;

    @Override
    public String save(EInvoiceHeadTaxDTO dto, IsagUser isagUser) {
        dto = validateDTO(dto, isagUser);
        if (dto.getMsg() == null) {
            EInvoiceHeadTax entity = mapToEntity(dto, isagUser);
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
    public List<EInvoiceHeadTaxDTO> getEInvoiceHeadTaxDTOByBranchId(Integer branchId) {

        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        List<EInvoiceHeadTax> list = dao.findListByQuery("SELECT t FROM EInvoiceHeadTax t WHERE t.branchId.id=:branchId", params);
        return mapToDTOList(list);
    }

    private EInvoiceHeadTaxDTO validateDTO(EInvoiceHeadTaxDTO dto, IsagUser isagUser) {
        if (isagUser == null) {
            dto.setMsg("يجب تسجيل الدخول");
        }
        if (dto.getAmount()== null) {
            dto.setMsg("يجب ادخال كميه  ");
            return dto;
        }
        if (dto.getTaxId()== null) {
            dto.setMsg("يجب ادخال نوع الضريبه ");
            return dto;
        }
        if (dto.geteInvoiceHeadId()== null) {
            dto.setMsg("يجب ادخال الفاتوره ");
            return dto;
        }
       
        return dto;
    }

    private EInvoiceHeadTax mapToEntity(EInvoiceHeadTaxDTO dto, IsagUser isagUser) {
        EInvoiceHeadTax entity = new EInvoiceHeadTax();

        entity.setId(dto.getId());
        entity.setAmount(dto.getAmount());
        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());

        if (dto.getTaxId()!= null) {
            TaxTypes taxTypes = new TaxTypes();
            taxTypes.setId(dto.getTaxId());
            entity.setTaxId(taxTypes);
        }
         if (dto.geteInvoiceHeadId()!= null) {
             EInvoiceHead eInvoiceHead = new EInvoiceHead();
            eInvoiceHead.setId(dto.geteInvoiceHeadId());
            entity.seteInvoiceHeadId(eInvoiceHead);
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

    private List<EInvoiceHeadTaxDTO> mapToDTOList(List<EInvoiceHeadTax> entityList) {
        List<EInvoiceHeadTaxDTO> dtoList = new ArrayList<>();
        for (EInvoiceHeadTax entity : entityList) {
            EInvoiceHeadTaxDTO dto = mapToDTO(entity);
            dtoList.add(dto);
        }
        return dtoList;
    }

    private EInvoiceHeadTaxDTO mapToDTO(EInvoiceHeadTax entity) {
        EInvoiceHeadTaxDTO dto = new EInvoiceHeadTaxDTO();

        dto.setId(entity.getId());
        dto.setTaxId(entity.getTaxId()!= null ? entity.getTaxId().getId() : null);
        dto.seteInvoiceHeadId(entity.geteInvoiceHeadId()!= null ? entity.geteInvoiceHeadId().getId() : null);
        dto.setAmount(entity.getAmount());
        dto.setBranchId(entity.getBranchId() != null ? entity.getBranchId().getId() : null);
        dto.setCompanyId(entity.getCompanyId() != null ? entity.getCompanyId().getId() : null);
        dto.setCreatedDate(entity.getCreationDate());
        dto.setCreatedBy(entity.getCreatedBy().getId());

        return dto;
    }
}
