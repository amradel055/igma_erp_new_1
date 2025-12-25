/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.OffersDTO;
import com.isag.entity.IsagUser;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface OffersService {

    public OffersDTO save(OffersDTO offersDTO, IsagUser isagUser);

    public void deleteItemDTO(OffersDTO dto, IsagUser isagUser);

    public List<OffersDTO> getallOffersByBranchIdDTO(Integer branchId);

    public List<OffersDTO> getallOffersByitemId(Integer itemId);

    public OffersDTO getallOffersByitemIdLast(Integer itemId);

    public List<OffersDTO> saveList(List<OffersDTO> offersDTOList);

    public OffersDTO findOfferDTOById(Integer id);

}
