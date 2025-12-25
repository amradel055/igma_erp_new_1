/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.AddtionsDTO;
import com.isag.entity.IsagUser;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface AddtionsService {

    public AddtionsDTO save(AddtionsDTO addtionsDTO, IsagUser isagUser);

    public void deleteItemDTO(Integer id, IsagUser isagUser);

    public List<AddtionsDTO> getallAddtionsByBranchIdDTO(Integer branchId);

    public List<AddtionsDTO> getallAddtionsBYitemIdDTO(Integer itemId);

    public List<AddtionsDTO> getallAddtionsBYGroupIdDTO(Integer additionsGroupId);

    public AddtionsDTO findItemDTOById(Integer id);
    
     public List<AddtionsDTO> saveList(List<AddtionsDTO> addtionsDTOsList, IsagUser isagUser);

}
