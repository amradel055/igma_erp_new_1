/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.api.dto.ProWorkOrderDetailRecipeAPI;
import com.isag.dto.InvDetailDTO;
import com.isag.entity.IsagUser;
import com.isag.entity.Recipe;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq004
 */
@Remote
public interface RecipeService {

    public List<InvDetailDTO> getRecibeDtoListByItem(Integer branchId, Integer invItemMasterId);

    public InvDetailDTO Save(InvDetailDTO recibeDTO, IsagUser isagUser);

    public void delete(InvDetailDTO recibeDTO, IsagUser isagUser);

    public Integer findSerial(Integer id);

    public List <Recipe> returnInvDetailById(Integer itemId);
    
     public List<ProWorkOrderDetailRecipeAPI> getRecibeDtoListByItemAPI(Integer branchId, Integer invItemMasterId) ;
     
      public List<ProWorkOrderDetailRecipeAPI> getRecibeDtoList(Integer branchId)  ;
    
}
