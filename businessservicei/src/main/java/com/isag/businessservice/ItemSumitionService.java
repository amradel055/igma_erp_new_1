/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.InvDetailDTO;
import com.isag.entity.IsagUser;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq004
 */
@Remote
public interface ItemSumitionService {

 public List<InvDetailDTO> getRecibeDtoListByItem(Integer branchId, Integer invItemMasterId);

    public InvDetailDTO Save(InvDetailDTO recibeDTO, IsagUser isagUser) ;

    public void delete(InvDetailDTO recibeDTO, IsagUser isagUser) ;
    
    public Integer findSerial(Integer id);

}
