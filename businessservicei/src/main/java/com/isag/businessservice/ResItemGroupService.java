/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.AdditionsGroupDTO;
import com.isag.dto.OffersDTO;
import com.isag.dto.ResItemGroupDTO;
import com.isag.entity.IsagUser;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface ResItemGroupService {

    public ResItemGroupDTO save(ResItemGroupDTO resItemGroupDTO, IsagUser isagUser);

    public void deleteInvGroupDTO(Integer id, IsagUser isagUser);

    public List<ResItemGroupDTO> getallResItemInvGroupByBranchIdDTO(Integer branchId);

    public List<ResItemGroupDTO> saveList(List<ResItemGroupDTO> resItemGroupDTOList);

}
