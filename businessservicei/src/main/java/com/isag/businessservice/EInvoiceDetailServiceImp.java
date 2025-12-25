package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.EInvoiceDetailDTO;
import com.isag.entity.EInvoiceDetail;
import com.isag.entity.IsagUser;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class EInvoiceDetailServiceImp implements EInvoiceDetailService {
    
    @EJB
    private GenericDAO dao;
    
    @Override
    public String save(EInvoiceDetailDTO dto, IsagUser isagUser) {
        dto = validateDTO(dto, isagUser);
        if (dto.getMsg() == null) {
            EInvoiceDetail entity = mapToEntity(dto, isagUser);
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
    public List<EInvoiceDetailDTO> getEInvoiceDetailDTOByBranchId(Integer branchId) {
        
        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        List<EInvoiceDetail> list = dao.findListByQuery("SELECT t FROM EInvoiceDetail t WHERE t.branchId.id=:branchId", params);
        return mapToDTOList(list);
    }
    
    private EInvoiceDetailDTO validateDTO(EInvoiceDetailDTO dto, IsagUser isagUser) {
        if (isagUser == null) {
            dto.setMsg("يجب تسجيل الدخول");
        }

        return dto;
    }
    
    private EInvoiceDetail mapToEntity(EInvoiceDetailDTO dto, IsagUser isagUser) {
        EInvoiceDetail entity = new EInvoiceDetail();
        
        entity.setId(dto.getId());
        entity.setDescription(dto.getDescription());
        entity.setItemType(dto.getItemType());
        entity.setItemCode(dto.getItemCode());
        entity.setUnitType(dto.getUnitType());
        entity.setQuantity(dto.getQuantity());
        entity.setCurrencySold(dto.getCurrencySold());
        entity.setAmountEGP(dto.getAmountEGP());
        entity.setAmountSold(dto.getAmountSold());
        entity.setCurrencyExchangeRate(dto.getCurrencyExchangeRate());
        entity.setSalesTotal(dto.getSalesTotal());
        entity.setTotal(dto.getTotal());
        entity.setValueDifference(dto.getValueDifference());
        entity.setTotalTaxableFees(dto.getTotalTaxableFees());
        entity.setNetTotal(dto.getNetTotal());
        entity.setItemsDiscount(dto.getItemsDiscount());
        entity.setDiscountRate(dto.getDiscountRate());
        entity.setDiscountAmount(dto.getDiscountAmount());
        entity.setInternalCode(dto.getInternalCode());
        
       
        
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
    
    private List<EInvoiceDetailDTO> mapToDTOList(List<EInvoiceDetail> entityList) {
        List<EInvoiceDetailDTO> dtoList = new ArrayList<>();
        for (EInvoiceDetail entity : entityList) {
            EInvoiceDetailDTO dto = mapToDTO(entity);
            dtoList.add(dto);
        }
        return dtoList;
    }
    
    private EInvoiceDetailDTO mapToDTO(EInvoiceDetail entity) {
        EInvoiceDetailDTO dto = new EInvoiceDetailDTO();
        
        dto.setId(entity.getId());
        dto.setDescription(entity.getDescription());
        dto.setItemType(entity.getItemType());
        dto.setItemCode(entity.getItemCode());
        dto.setUnitType(entity.getUnitType());
        dto.setQuantity(entity.getQuantity());
        dto.setCurrencySold(entity.getCurrencySold());
        dto.setAmountEGP(entity.getAmountEGP());
        dto.setAmountSold(entity.getAmountSold());
        dto.setCurrencyExchangeRate(entity.getCurrencyExchangeRate());
        dto.setSalesTotal(entity.getSalesTotal());
        dto.setTotal(entity.getTotal());
        dto.setValueDifference(entity.getValueDifference());
        dto.setTotalTaxableFees(entity.getTotalTaxableFees());
        dto.setNetTotal(entity.getNetTotal());
        dto.setItemsDiscount(entity.getItemsDiscount());
        dto.setDiscountRate(entity.getDiscountRate());
        dto.setDiscountAmount(entity.getDiscountAmount());
        dto.setInternalCode(entity.getInternalCode());
        dto.setBranchId(entity.getBranchId() != null ? entity.getBranchId().getId() : null);
        dto.setCompanyId(entity.getCompanyId() != null ? entity.getCompanyId().getId() : null);
        dto.setCreatedDate(entity.getCreationDate());
        dto.setCreatedBy(entity.getCreatedBy().getId());
        
        return dto;
    }
}
