/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.api.dto.ProWorkOrderDetailRecipeAPI;
import com.isag.dto.InvDetailDTO;
import com.isag.entity.IsagUser;
import java.util.Date;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq004
 */
@Remote
public interface ProWorkOrderDetaailRecipeService {

  public void delete(Integer id, IsagUser isagUser) ;

    public void Save(List<InvDetailDTO> invDetailDTOs, IsagUser isagUser);
    
    public InvDetailDTO saveDetaiLDetail(InvDetailDTO invDetailDTO, Date date, Integer inventoryId,Boolean sellBuy,Boolean isdetail, IsagUser isagUser);
    
//    public List<InvDetailDTO> getProWorkOrderDetailRecipeDtoListByItem(Integer itemId);
    
    public List<InvDetailDTO> getProWorkOrderDetailRecipeDtoListByproWorkOrderDetailId(Integer proWorkOrderDetailId, Integer branchId) ;
    
    public void deleteByHeaderId(Integer id) ;
    
    public void SaveRecipeApi(List<ProWorkOrderDetailRecipeAPI> proWorkOrderDetailRecipeAPIList, Integer detailId, IsagUser isagUser);
    

}
