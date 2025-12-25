/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.DeliveryInfoDTO;
import com.isag.entity.DeliveryInfo;
import com.isag.entity.IsagUser;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;

/**
 *
 * @author hq003
 */
@Remote
public interface DeliveryInfoService {

    public DeliveryInfoDTO save(DeliveryInfoDTO deliveryInfoDTO, IsagUser isagUser);

    public void deleteFieldsDTO(Integer id, IsagUser isagUser);

    public DeliveryInfoDTO findItemDTOById(Integer id);

    public List<DeliveryInfoDTO> getallDeliverysByBranchIdDTO(Integer branchId);
}
