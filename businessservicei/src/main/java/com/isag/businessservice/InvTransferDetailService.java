package com.isag.businessservice;

import com.isag.api.dto.GeneralDataMobileAPI;
import com.isag.api.dto.GeneralInvTransferData;
import com.isag.define.ScreenNameClassEnum;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvInvoiceDTO;
import com.isag.entity.InvTransferDetail;
import com.isag.entity.IsagUser;
import java.util.Date;

import javax.ejb.Remote;
import java.util.List;

/**
 * @author khaled
 */
@Remote
public interface InvTransferDetailService {

    void addInvTransferDetails(InvTransferDetail details);

    void deleteInvTransferDetails(InvTransferDetail details);

    InvTransferDetail updateInvTransferDetails(InvTransferDetail details);

    List<InvTransferDetail> getAllInvTransferDetails();

    List<InvTransferDetail> getAllInvTransferDetails(Integer id);

    InvTransferDetail findInvTransferDetailsById(Integer invTransferDetailsId);

    List<InvTransferDetail> getAllInvTransferDetailsByInvTransferId(Integer invTransferId);

    public List<InvTransferDetail> getAllInvTransferDetailsByInvTransferIdWithStatus(Integer invTransferId);

    public List<InvDetailDTO> getAllInvTransferDetailsByInvPurchaseInvoiceIdDTO(InvInvoiceDTO invPurchaseInvoiceDTO, Integer branchId);

    public void deleteInvTransferDetailListDTO(List<InvDetailDTO> invDetailDTOList);

    public String addInvTransferDetailsDTO(List<InvDetailDTO> invPurchaseInvoiceDetailList, InvInvoiceDTO invInvoiceDTO,
            ScreenNameClassEnum screenNameClassEnum, IsagUser isagUser);

    public List<GeneralDataMobileAPI> FindInvTransferDetailListByCostAverage(Integer branchId, Date dateFrom, Date dateTo);

    public List<GeneralDataMobileAPI> FindInvTransferDetailListByGroupInventory(Integer branchId, Date dateFrom, Date dateTo);

    public List<GeneralDataMobileAPI> FindInvTransverListByCostAndInventoryId(Integer branchId, Date dateFrom, Date dateTo, Integer inventoryId);

    public List<GeneralInvTransferData> getAllInvTransferFromAndTo(Integer invTransferId) ;
}
