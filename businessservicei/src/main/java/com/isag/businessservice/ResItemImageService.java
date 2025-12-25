/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.ResItemImageDTO;
import com.isag.entity.IsagUser;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface ResItemImageService {

    public ResItemImageDTO save(ResItemImageDTO resItemImageDTO, IsagUser isagUser);

    public List<ResItemImageDTO> getResItemImages(Integer itemId);

    public List<ResItemImageDTO> saveList(List<ResItemImageDTO> resItemImageDTOList);

}
