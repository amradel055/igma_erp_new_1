/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.isag.businessservice;

import com.isag.dto.TaxTypesDTO;
import com.isag.entity.IsagUser;
import java.util.List;
import javax.ejb.Remote;

@Remote
public interface TaxTypesService {

    public String save(TaxTypesDTO dto, IsagUser isagUser);

    public List<TaxTypesDTO> getTaxTypesListByBranchId(Integer branchId);
}
