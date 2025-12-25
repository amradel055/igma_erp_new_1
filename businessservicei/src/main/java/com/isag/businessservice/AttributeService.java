/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.AttributeDTO;
import com.isag.entity.IsagUser;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface AttributeService {

    public AttributeDTO save(AttributeDTO attributeDTO, IsagUser isagUser);

    public List<AttributeDTO> getAttributeListByItemId(Integer itemId);

    public List<AttributeDTO> saveList(List<AttributeDTO> attributeDTOsList);
}
