/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.AdditionsGroupDTO;
import com.isag.dto.OffersDetailsDTO;
import com.isag.entity.IsagUser;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface OffersDetailsService {

    public OffersDetailsDTO save(OffersDetailsDTO offersDetailsDTO, IsagUser isagUser);
    
      public void deleteOffersDTO(Integer id, IsagUser isagUser);
      
      public List<OffersDetailsDTO> offersDetailsDTOList(Integer offerId);

}
