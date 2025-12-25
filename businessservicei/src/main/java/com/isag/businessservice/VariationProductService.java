/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.OffersDTO;
import com.isag.dto.VariationDTO;
import com.isag.entity.IsagUser;
import com.isag.entity.VariationProduct;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface VariationProductService {

    public VariationDTO save(VariationDTO variationDTO, IsagUser isagUser);

    public List<VariationDTO> getVariationProductListByItemId(Integer itemId);

    public VariationDTO mapTODTO(VariationProduct entity);

    public List<VariationDTO> saveList(List<VariationDTO> variationDTOsList) ;

}
