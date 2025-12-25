package com.isag.businessservice;

import com.isag.define.ScreenNameClassEnum;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvInvoiceDTO;
import com.isag.dto.InvStripDTO;
import com.isag.dto.InvStripDetailDTO;
import com.isag.dto.QuantityItemsStoreDTO;
import com.isag.entity.InvStripDetail;
import com.isag.entity.IsagUser;

import javax.ejb.Remote;
import java.util.List;

/**
 * @author khaled
 */
@Remote
public interface InvStripDetailService {

    void addInvStripDetails(InvStripDetail details);

    void deleteInvStripDetails(InvStripDetail details);

    InvStripDetail updateInvStripDetails(InvStripDetail details);

    List<InvStripDetail> getAllInvStripDetails();

    List<InvStripDetail> getAllInvStripDetails(Integer id);

    public List<InvDetailDTO> getAllInvTransferDetailsByInvPurchaseInvoiceIdDTO(InvInvoiceDTO invInvoiceDTO, Integer branchId);

    public void deleteInvTransferDetailListDTO(List<InvDetailDTO> invDetailDTOList);

    public String addInvStripDetailsDTO(List<InvDetailDTO> invPurchaseInvoiceDetailList, InvInvoiceDTO invInvoiceDTO, ScreenNameClassEnum screenNameClassEnum, IsagUser isagUser);
    
    List<InvStripDetailDTO> getAllInvStripDetailsDTO(Integer id, IsagUser isagUser);
    
    public List<InvDetailDTO> getAllInvStripDetailsDTOASINVDEtail(Integer id, IsagUser isagUser);
    
    public List<InvStripDetailDTO> mapToDTOList1(List<QuantityItemsStoreDTO> quantityItemsStoreList, InvStripDTO invStrip, IsagUser isagUser);
    
     public InvStripDTO updateSummition(InvStripDetailDTO detailEntity, InvStripDTO invStrip);
     
     public InvDetailDTO addInvStripDetailsDTONew(InvDetailDTO invDetailDTO, Integer InvStripDetailId, IsagUser isagUser);
    
    public void deleteInvStripDetailDTO(InvDetailDTO invDetailDTO);
}
