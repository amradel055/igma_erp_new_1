/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.ResItemDTO;
import com.isag.entity.IsagUser;
import java.util.Date;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface ResItemService {

    public ResItemDTO save(ResItemDTO resItemDTO, IsagUser isagUser);

    public void deleteItemDTO(Integer id, IsagUser isagUser);

    public List<ResItemDTO> getallResItemByBranchIdDTO(Integer branchId, Integer currencySerial);

    public List<ResItemDTO> getallResItemByBranchIdAndGroupIdDTO(Integer branchId, Integer groupId, Integer currencySerial);

    public List<ResItemDTO> getOfferResItemByGroupId(Integer groupId, Integer currencySerial);

    public ResItemDTO getResItemDTOById(Integer id, Integer currencySerial);

    public List<ResItemDTO> saveList(List<ResItemDTO> resItemDTOList);

    public List<ResItemDTO> getallResItemByOfferDTO(Integer branchId, Date date, Integer currencySerial);



}
