/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.api.dto.GeneralDataMobileAPI;
import com.isag.api.dto.ProWorkOrderDetailAPI;
import com.isag.dto.InvDetailDTO;
import com.isag.entity.IsagUser;
import com.isag.entity.ProWorkOrderDetail1;
import java.util.Date;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq004
 */
@Remote
public interface ProWorkOrderDetailService {

    public void SaveDetaiL(List<InvDetailDTO> invDetailDTOs, IsagUser isagUser);

    public void delete(Integer id, IsagUser isagUser);

    public void deleteByHeaderId(Integer id);

    public List<InvDetailDTO> getproWorkOrderDetailDTOList(Integer branchId);

    public List<InvDetailDTO> getproWorkOrderDetailDTOListByHeadId(Integer headId, Integer branchId);

    public InvDetailDTO SaveDetaiL(InvDetailDTO invDetailDTO, List<InvDetailDTO> invDetailDetailListDTO, Date date, Integer inventoryId, Boolean sellBuy, IsagUser isagUser);

    public List<GeneralDataMobileAPI> FindProWorkOrderDetailDTOListByCost(Integer branchId, Date dateFrom, Date dateTo);

    public List<GeneralDataMobileAPI> FindProWorkOrderDetailDTOListByCostGroupInventory(Integer branchId, Date dateFrom, Date dateTo);

    public List<GeneralDataMobileAPI> FindProWorkOrderDetailDTOListByCostAndInventoryId(Integer branchId, Date dateFrom, Date dateTo, Integer inventoryId);

    public List<ProWorkOrderDetail1> findAllProWorkOrderDetail1(Integer branchId);

    public void recalcCostAvarage(ProWorkOrderDetail1 proWorkOrderDetail1);

    public void SaveDetaiLABI(ProWorkOrderDetailAPI proWorkOrderDetailAPI, Integer headId, IsagUser isagUser);
}
