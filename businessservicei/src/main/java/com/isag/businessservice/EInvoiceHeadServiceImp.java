package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.EInvoiceHeadDTO;
import com.isag.entity.EInvoiceHead;
import com.isag.entity.EInvoiceIssuer;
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
public class EInvoiceHeadServiceImp implements EInvoiceHeadService {

    @EJB
    private GenericDAO dao;

    @Override
    public String save(EInvoiceHeadDTO dto, IsagUser isagUser) {
        dto = validateDTO(dto, isagUser);
        if (dto.getMsg() == null) {
            EInvoiceHead entity = mapToEntity(dto, isagUser);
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
    public List<EInvoiceHeadDTO> getEInvoiceDetailDTOByBranchId(Integer branchId) {

        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        List<EInvoiceHead> list = dao.findListByQuery("SELECT t FROM EInvoiceHead t WHERE t.branchId.id=:branchId", params);
        return mapToDTOList(list);
    }

    private EInvoiceHeadDTO validateDTO(EInvoiceHeadDTO dto, IsagUser isagUser) {
        if (isagUser == null) {
            dto.setMsg("يجب تسجيل الدخول");
            return dto;

        }

        if (dto.getIssuerId() == null) {
            dto.setMsg("يجب اختيار البائع");
            return dto;

        }

        if (dto.getReceiverId() == null) {
            dto.setMsg("يجب اختيار متلقي الخدمه");
            return dto;

        }

        return dto;
    }

    private EInvoiceHead mapToEntity(EInvoiceHeadDTO dto, IsagUser isagUser) {
        EInvoiceHead entity = new EInvoiceHead();

        entity.setId(dto.getId());
        if (dto.getIssuerId() != null) {
            EInvoiceIssuer issuer = new EInvoiceIssuer();
            issuer.setId(dto.getIssuerId());
            entity.setIssuerId(issuer);
        }
        if (dto.getReceiverId() != null) {
            InvOrganizationSite recevier = new InvOrganizationSite();
            recevier.setId(dto.getReceiverId());
            entity.setReceiverId(recevier);
        }
        entity.setDocumentType(dto.getDocumentType());
        entity.setDocumentTypeVersion(dto.getDocumentTypeVersion());
        entity.setDateTimeIssued(dto.getDateTimeIssued());
        entity.setTaxPayerActivityCode(dto.getTaxPayerActivityCode());
        entity.setInternalId(dto.getInternalId());
        entity.setPurchaseOrderDescription(dto.getPurchaseOrderDescription());
        entity.setPurchaseOrderReference(dto.getPurchaseOrderReference());
        entity.setSalesOrderDescription(dto.getSalesOrderDescription());
        entity.setProforma_invoice_number(dto.getProforma_invoice_number());
        entity.setPaymentBankName(dto.getPaymentBankName());
        entity.setPaymentBankAddress(dto.getPaymentBankAddress());
        entity.setPaymentBankAccountNo(dto.getPaymentBankAccountNo());
        entity.setPaymentBankAccountBan(dto.getPaymentBankAccountBan());
        entity.setPaymentSwiftCode(dto.getPaymentSwiftCode());
        entity.setPaymentTerms(dto.getPaymentTerms());
        entity.setDeliveryApproach(dto.getDeliveryApproach());
        entity.setDeliveryPackaging(dto.getDeliveryPackaging());
        entity.setDeliveryDateValidity(dto.getDeliveryDateValidity());
        entity.setDeliveryExportPort(dto.getDeliveryExportPort());
        entity.setDeliveryCountryOfOrigin(dto.getDeliveryCountryOfOrigin());
        entity.setDeliveryGrossWeight(dto.getDeliveryGrossWeight());
        entity.setDeliveryNetWeight(dto.getDeliveryNetWeight());
        entity.setDeliveryTerms(dto.getDeliveryTerms());
        entity.setTotalSalesAmount(dto.getTotalSalesAmount());
        entity.setTotalDiscountAmount(dto.getTotalDiscountAmount());
        entity.setNetAmount(dto.getNetAmount());
        entity.setExtraDiscountAmount(dto.getExtraDiscountAmount());
        entity.setTotalItemsDiscountAmount(dto.getTotalItemsDiscountAmount());
        entity.setTotalAmount(dto.getTotalAmount());
        entity.setSignatureType(dto.getSignatureType());
        entity.setSignatureValue(dto.getSignatureValue());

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

    private List<EInvoiceHeadDTO> mapToDTOList(List<EInvoiceHead> entityList) {
        List<EInvoiceHeadDTO> dtoList = new ArrayList<>();
        for (EInvoiceHead entity : entityList) {
            EInvoiceHeadDTO dto = mapToDTO(entity);
            dtoList.add(dto);
        }
        return dtoList;
    }

    private EInvoiceHeadDTO mapToDTO(EInvoiceHead entity) {
        EInvoiceHeadDTO dto = new EInvoiceHeadDTO();

        dto.setId(entity.getId());
        dto.setIssuerId(entity.getIssuerId() != null ? entity.getIssuerId().getId() : null);
        dto.setReceiverId(entity.getReceiverId() != null ? entity.getReceiverId().getId() : null);
        dto.setDocumentType(entity.getDocumentType());
        dto.setDocumentTypeVersion(entity.getDocumentTypeVersion());
        dto.setDateTimeIssued(entity.getDateTimeIssued());
        dto.setTaxPayerActivityCode(entity.getTaxPayerActivityCode());
        dto.setInternalId(entity.getInternalId());
        dto.setPurchaseOrderDescription(entity.getPurchaseOrderDescription());
        dto.setPurchaseOrderReference(entity.getPurchaseOrderReference());
        dto.setSalesOrderDescription(entity.getSalesOrderDescription());
        dto.setProforma_invoice_number(entity.getProforma_invoice_number());
        dto.setPaymentBankName(entity.getPaymentBankName());
        dto.setPaymentBankAddress(entity.getPaymentBankAddress());
        dto.setPaymentBankAccountNo(entity.getPaymentBankAccountNo());
        dto.setPaymentBankAccountBan(entity.getPaymentBankAccountBan());
        dto.setPaymentSwiftCode(entity.getPaymentSwiftCode());
        dto.setPaymentTerms(entity.getPaymentTerms());
        dto.setDeliveryApproach(entity.getDeliveryApproach());
        dto.setDeliveryPackaging(entity.getDeliveryPackaging());
        dto.setDeliveryDateValidity(entity.getDeliveryDateValidity());
        dto.setDeliveryExportPort(entity.getDeliveryExportPort());
        dto.setDeliveryCountryOfOrigin(entity.getDeliveryCountryOfOrigin());
        dto.setDeliveryGrossWeight(entity.getDeliveryGrossWeight());
        dto.setDeliveryNetWeight(entity.getDeliveryNetWeight());
        dto.setDeliveryTerms(entity.getDeliveryTerms());
        dto.setTotalSalesAmount(entity.getTotalSalesAmount());
        dto.setTotalDiscountAmount(entity.getTotalDiscountAmount());
        dto.setNetAmount(entity.getNetAmount());
        dto.setExtraDiscountAmount(entity.getExtraDiscountAmount());
        dto.setTotalItemsDiscountAmount(entity.getTotalItemsDiscountAmount());
        dto.setTotalAmount(entity.getTotalAmount());
        dto.setSignatureType(entity.getSignatureType());
        dto.setSignatureValue(entity.getSignatureValue());
        dto.setBranchId(entity.getBranchId() != null ? entity.getBranchId().getId() : null);
        dto.setCompanyId(entity.getCompanyId() != null ? entity.getCompanyId().getId() : null);
        dto.setCreatedDate(entity.getCreationDate());
        dto.setCreatedBy(entity.getCreatedBy().getId());

        return dto;
    }
}
