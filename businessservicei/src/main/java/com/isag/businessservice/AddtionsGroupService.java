/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.AdditionsGroupDTO;
import com.isag.entity.IsagUser;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface AddtionsGroupService {

    public AdditionsGroupDTO save(AdditionsGroupDTO additionsGroupDTO, IsagUser isagUser);

    public void deleteItemDTO(Integer id, IsagUser isagUser);

    public List<AdditionsGroupDTO> getallAdditionsBranchIdDTO(Integer BranchId);

}
