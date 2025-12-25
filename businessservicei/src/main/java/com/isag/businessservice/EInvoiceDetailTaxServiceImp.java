package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.EInvoiceDetailTaxDTO;
import com.isag.entity.EInvoiceDetail;
import com.isag.entity.EInvoiceDetailTax;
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
public class EInvoiceDetailTaxServiceImp implements EInvoiceDetailTaxService {

    @EJB
    private GenericDAO dao;

    @Override
    public String save(EInvoiceDetailTaxDTO dto, IsagUser isagUser) {
        dto = validateDTO(dto, isagUser);
        if (dto.getMsg() == null) {
            EInvoiceDetailTax entity = mapToEntity(dto, isagUser);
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
    public List<EInvoiceDetailTaxDTO> getEInvoiceHeadTaxDTOByBranchId(Integer branchId) {

        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        List<EInvoiceDetailTax> list = dao.findListByQuery("SELECT t FROM EInvoiceDetailTax t WHERE t.branchId.id=:branchId", params);
        return mapToDTOList(list);
    }

    private EInvoiceDetailTaxDTO validateDTO(EInvoiceDetailTaxDTO dto, IsagUser isagUser) {
        if (isagUser == null) {
            dto.setMsg("يجب تسجيل الدخول");
        }
        if (dto.getAmount() == null) {
            dto.setMsg("يجب ادخال كميه  ");
            return dto;
        }
        if (dto.getRate()== null) {
            dto.setMsg("يجب ادخال كميه  ");
            return dto;
        }
        if (dto.getTaxId() == null) {
            dto.setMsg("يجب ادخال نوع الضريبه ");
            return dto;
        }
        if (dto.getSubTaxId()== null) {
            dto.setMsg("يجب ادخالنوع الفاتوره الفرعيه  ");
            return dto;
        }
         if (dto.getDetailId()== null) {
            dto.setMsg("يجب ادخال الصنف ");
            return dto;
        }

        return dto;
    }

    private EInvoiceDetailTax mapToEntity(EInvoiceDetailTaxDTO dto, IsagUser isagUser) {
        EInvoiceDetailTax entity = new EInvoiceDetailTax();

        entity.setId(dto.getId());
        entity.setAmount(dto.getAmount());
        entity.setRate(dto.getRate());
        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());

        if (dto.getTaxId() != null) {
            TaxTypes taxTypes = new TaxTypes();
            taxTypes.setId(dto.getTaxId());
            entity.setTaxId(taxTypes);
        }
        if (dto.getSubTaxId() != null) {
            TaxSubTypes taxSubTypes = new TaxSubTypes();
            taxSubTypes.setId(dto.getSubTaxId());
            entity.setSubTaxId(taxSubTypes);
        }
        if (dto.getDetailId() != null) {
            EInvoiceDetail eInvoiceDetail = new EInvoiceDetail();
            eInvoiceDetail.setId(dto.getDetailId());
            entity.setDetailId(eInvoiceDetail);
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

    private List<EInvoiceDetailTaxDTO> mapToDTOList(List<EInvoiceDetailTax> entityList) {
        List<EInvoiceDetailTaxDTO> dtoList = new ArrayList<>();
        for (EInvoiceDetailTax entity : entityList) {
            EInvoiceDetailTaxDTO dto = mapToDTO(entity);
            dtoList.add(dto);
        }
        return dtoList;
    }

    private EInvoiceDetailTaxDTO mapToDTO(EInvoiceDetailTax entity) {
        EInvoiceDetailTaxDTO dto = new EInvoiceDetailTaxDTO();

        dto.setId(entity.getId());
        dto.setTaxId(entity.getTaxId() != null ? entity.getTaxId().getId() : null);
        dto.setSubTaxId(entity.getSubTaxId() != null ? entity.getSubTaxId().getId() : null);
        dto.setDetailId(entity.getDetailId()!= null ? entity.getDetailId().getId() : null);
        dto.setAmount(entity.getAmount());
        dto.setRate(entity.getRate());
        dto.setBranchId(entity.getBranchId() != null ? entity.getBranchId().getId() : null);
        dto.setCompanyId(entity.getCompanyId() != null ? entity.getCompanyId().getId() : null);
        dto.setCreatedDate(entity.getCreationDate());
        dto.setCreatedBy(entity.getCreatedBy().getId());

        return dto;
    }
}
