/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.api.dto.ProWorkOrderHeadAPI;
import com.isag.core.GenericDAO;
import com.isag.define.CompanyActivityClassEnum;
import com.isag.define.ScreenNameClassEnum;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.proWorkOrderHeadDTO;
import com.isag.entity.InvInventory;
import com.isag.entity.IsagUser;
import com.isag.entity.ProWorkOrderDetail1;
import com.isag.entity.ProWorkOrderHead;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;

import javax.ejb.Stateless;

/**
 *
 * @author WIN7
 */
@Stateless
public class ProWorkOrderHeadServiceImpl implements ProWorkOrderHeadService {

    @EJB
    private GenericDAO dao;
    @EJB
    ProWorkOrderDetailService proWorkOrderDetailService;
    @EJB
    ProWorkOrderDetaailRecipeService proWorkOrderDetaailRecipeService;
    @EJB
    GenericService genericService;
    @EJB
    InventorySetupService inventorySetupService;

    @Override
    public proWorkOrderHeadDTO save(proWorkOrderHeadDTO workOrderHeadDTO, IsagUser isagUser) {
        ProWorkOrderHead workOrderHead;
        workOrderHead = mapToEntity(workOrderHeadDTO, isagUser);
        if (workOrderHeadDTO.getId() == null) {
            Integer serial = genericService.getMaxSerialForInvoice(ProWorkOrderHead.class, isagUser.getBranchId().getId(), null, null);
            workOrderHead.setSerial(serial);
        }

        workOrderHead = dao.updateEntity(workOrderHead);

        workOrderHeadDTO = mapToDTO(workOrderHead);

        return workOrderHeadDTO;
    }

    private ProWorkOrderHead mapToEntity(proWorkOrderHeadDTO dTO, IsagUser isagUser) {

        ProWorkOrderHead entity = new ProWorkOrderHead();
        entity.setId(dTO.getId());
        entity.setDate(dTO.getDate());
        entity.setSerial(dTO.getSerial());

        if (dTO.getInventoryId() != null) {
            InvInventory invInventory = new InvInventory();
            invInventory.setId(dTO.getInventoryId());
            entity.setInventoryId(invInventory);
        }
        if (dTO.getId() == null) {
            entity.setCreatedBy(isagUser);
            entity.setCreationDate(new Date());
        } else {
            IsagUser isagUser1 = new IsagUser();
            isagUser1.setId(dTO.getCreatedBy());
            entity.setCreatedBy(isagUser1);
            entity.setDeletedBy(dTO.getDeletedBy() != null ? isagUser1 : null);
            entity.setCreationDate(dTO.getCreatedDate());
            entity.setId(dTO.getId());
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser1);
            entity.setDeletionDate(dTO.getDeletedDate() != null ? new Date() : null);
        }
        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());
        return entity;
    }
    
    
    
       private ProWorkOrderHead mapToEntityABI(ProWorkOrderHeadAPI dTO, IsagUser isagUser) {

        ProWorkOrderHead entity = new ProWorkOrderHead();
        entity.setId(dTO.getId());
        entity.setDate(new Date());
        entity.setSerial(dTO.getSerial());

        if (dTO.getInventoryId() != null) {
            InvInventory invInventory = new InvInventory();
            invInventory.setId(dTO.getInventoryId());
            entity.setInventoryId(invInventory);
        }
        if (dTO.getId() == null) {
            entity.setCreatedBy(isagUser);
            entity.setCreationDate(new Date());
        } else {
            IsagUser isagUser1 = new IsagUser();
            isagUser1.setId(dTO.getCreatedBy());
            entity.setCreatedBy(isagUser1);
//            entity.setDeletedBy(dTO.getDeletedBy() != null ? isagUser1 : null);
            entity.setCreationDate(dTO.getCreatedDate());
            entity.setId(dTO.getId());
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser1);
//            entity.setDeletionDate(dTO.getDeletedDate() != null ? new Date() : null);
        }
        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());
        return entity;
    }

    private proWorkOrderHeadDTO mapToDTO(ProWorkOrderHead entity) {
        proWorkOrderHeadDTO dto = new proWorkOrderHeadDTO();
        dto.setId(entity.getId());
        dto.setIndex(entity.getId());
        dto.setSerial(entity.getSerial());
        dto.setDate(entity.getDate());
        dto.setInventoryId(entity.getInventoryId().getId());
        dto.setDeletedDate(entity.getDeletionDate());
        dto.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        dto.setBranchId(entity.getBranchId() != null ? entity.getBranchId().getId() : null);
        dto.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dto.setCreatedDate(entity.getCreationDate());
        dto.setCompanyId(entity.getCompanyId().getId() != null ? entity.getCompanyId().getId() : null);
        dto.setCreatedByName(entity.getCreatedBy() != null ? entity.getCreatedBy().getName() : null);

        dto.setScreenName(ScreenNameClassEnum.PROWORKORDER);
        dto.setCompanyActivity(CompanyActivityClassEnum.RetailSale);
        dto.setInventorySetupDTO(inventorySetupService.getInventoryByBranchIdDTO(entity.getBranchId().getId()));

        if (entity.getActive() != null) {
            dto.setActive(true);
            dto.setActiveName("فعال");
        } else {
            dto.setActive(false);
            dto.setActiveName("غير فعال");
        }
        return dto;
    }

    private List<proWorkOrderHeadDTO> returnListDTO(List<ProWorkOrderHead> list) {
        List<proWorkOrderHeadDTO> proWorkDTOList = new ArrayList<>();
        for (ProWorkOrderHead entity : list) {
            proWorkDTOList.add(mapToDTO(entity));
        }
        return proWorkDTOList;
    }

    @Override
    public void SaveHeadAndDetail(proWorkOrderHeadDTO workOrderHeadDTO, List<InvDetailDTO> invDetailDTOs, IsagUser isagUser) {
        ProWorkOrderHead workOrderHead;
        workOrderHead = mapToEntity(workOrderHeadDTO, isagUser);
        if (workOrderHeadDTO.getId() != null) {
            dao.updateEntity(workOrderHead);
        } else {
            Integer workOrderNum = genericService.getMaxSerialForInvoice(ProWorkOrderHead.class, isagUser.getBranchId().getId(), null, null);
            workOrderHead.setSerial(workOrderNum);
            dao.updateEntity(workOrderHead);

        }
        proWorkOrderDetailService.SaveDetaiL(invDetailDTOs, isagUser);

//        proWorkOrderDetailService.SaveDetaiL(workOrderHeadDTO.getInvDetailDTO(), isagUser);

    }

    @Override
    public void delete(Integer id, IsagUser isagUser) {
        ProWorkOrderHead workOrderHead = new ProWorkOrderHead();
        workOrderHead.setId(id);
//        dao.deleteEntity(workOrderHead);
//        ProWorkOrderHead workOrderHead = dao.findEntityById(ProWorkOrderHead.class, id);
//        workOrderHead.setDeletedBy(isagUser);
//        workOrderHead.setDeletionDate(new Date());
//        dao.updateEntity(workOrderHead);

        Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        List<ProWorkOrderDetail1> details = dao.findListByQuery("SELECT e FROM ProWorkOrderDetail1 e WHERE e.proWorkOrderHeadId.id = :id AND e.deletedBy IS NULL", params);
        for (ProWorkOrderDetail1 orderDetail : details) {
            proWorkOrderDetailService.delete(orderDetail.getId(), isagUser);
        }
        dao.deleteEntity(workOrderHead);
    }

    @Override
    public proWorkOrderHeadDTO findProWorkById(Integer id) {

        ProWorkOrderHead proWorkOrderHead = dao.findEntityById(ProWorkOrderHead.class, id);

        return mapToDTO(proWorkOrderHead);
    }

    @Override
    public List<proWorkOrderHeadDTO> getAllProWorkOrder(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<ProWorkOrderHead> proWorkOrderHeadList = dao.findListByQuery("SELECT c FROM ProWorkOrderHead c WHERE c.branchId.id = :branchId AND c.deletedBy IS NULL ", params);
        List<proWorkOrderHeadDTO> workOrderHeadDTOList = returnListDTO(proWorkOrderHeadList);
        return workOrderHeadDTOList;
    }

    @Override
    public List<proWorkOrderHeadDTO> getAllProWorkOrder2(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<ProWorkOrderHead> proWorkOrderHeadList = dao.findListByQuery("SELECT c FROM ProWorkOrderHead c WHERE c.branchId.id = :branchId  AND c.active IS NULL AND c.deletedBy IS NULL ", params);
        List<proWorkOrderHeadDTO> workOrderHeadDTOList = returnListDTO(proWorkOrderHeadList);
        return workOrderHeadDTOList;
    }

    public void saveAuto(Integer inventoryId, List<InvDetailDTO> invDetailDTOList, Boolean sellBuy, IsagUser isagUser) {
        proWorkOrderHeadDTO workOrderHeadDTO = new proWorkOrderHeadDTO();
        workOrderHeadDTO.setDate(new Date());
        workOrderHeadDTO.setInventoryId(inventoryId);
        workOrderHeadDTO = save(workOrderHeadDTO, isagUser);
        for (InvDetailDTO invDetailDTO : invDetailDTOList) {
            proWorkOrderDetailService.SaveDetaiL(invDetailDTO, invDetailDTO.getInvDetailRecipeDTOList(), new Date(), inventoryId, sellBuy, isagUser);
        }
    }

    @Override
    public void updateActive(Integer id) {
        ProWorkOrderHead workOrderHead = new ProWorkOrderHead();
        workOrderHead = dao.findEntityById(ProWorkOrderHead.class, id);
        workOrderHead.setActive(1);
        dao.updateEntity(workOrderHead);

    }

    @Override
    public void saveAPIHead(ProWorkOrderHeadAPI workOrderHeadDTO, IsagUser isagUser) {
        ProWorkOrderHead workOrderHead;
        workOrderHead = mapToEntityABI(workOrderHeadDTO, isagUser);
        if (workOrderHeadDTO.getId() != null) {
            workOrderHead = dao.updateEntity(workOrderHead);
        } else {
            Integer workOrderNum = genericService.getMaxSerialForInvoice(ProWorkOrderHead.class, isagUser.getBranchId().getId(), null, null);
            workOrderHead.setSerial(workOrderNum);
            workOrderHead = dao.updateEntity(workOrderHead);
        }

        if (workOrderHead.getId() != null) {
            proWorkOrderDetailService.SaveDetaiLABI(workOrderHeadDTO.getProWorkOrderDetailAPI(), workOrderHead.getId(), isagUser);

        }

    }

}
