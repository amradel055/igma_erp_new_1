/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.SliderDTO;
import java.util.Date;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq004
 */
@Remote
public interface SliderService {
    
     public List<SliderDTO> getallSliderByBranchIdDTO(Integer branchId) ;
     
     public List<SliderDTO> getallSliderByappIdAndPageIdAndPositionNumber(Integer branchId, Integer pageId, Integer positonNumber)  ;
     
     public List<SliderDTO> getallSliderByAppIdDTOByType(Integer branchId, Integer itemType)  ;
     
     public List<SliderDTO> getallSliderByAppIdDTO(Integer branchId , Date date)  ;

}
