/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.isag.businessservice;

import com.isag.dto.TaxSubTypesDTO;
import com.isag.entity.IsagUser;
import java.util.List;
import javax.ejb.Remote;

@Remote
public interface TaxSubTypesService {

   public String save(TaxSubTypesDTO dto, IsagUser isagUser) ;

   public List<TaxSubTypesDTO> getTaxSubTypesListByBranchId(Integer branchId);
}
