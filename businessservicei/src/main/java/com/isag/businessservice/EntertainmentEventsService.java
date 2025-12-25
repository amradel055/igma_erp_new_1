/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.api.dto.EntertainmentEventsDTOAPI;
import com.isag.entity.IsagUser;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface EntertainmentEventsService {

    public EntertainmentEventsDTOAPI save(EntertainmentEventsDTOAPI entertainmentEventsDTOAPI, IsagUser isagUser);

    public List<EntertainmentEventsDTOAPI> saveList(List<EntertainmentEventsDTOAPI> entertainmentEventsDTOAPIs, IsagUser isagUser);

    public void deleteItemDTO(Integer id);

    public EntertainmentEventsDTOAPI findEntertainmentEventsDTOById(Integer id);

    public List<EntertainmentEventsDTOAPI> getallEntertainmentEventsByBranchIdDTO(Integer branchId);

    public List<EntertainmentEventsDTOAPI> getallAddtionsBYOrganizationId(Integer organizationId);

    public EntertainmentEventsDTOAPI getallAddtionsBYSerial(Integer serial);
    
    public List<EntertainmentEventsDTOAPI> getALLEntertainmentEventsByTypeAndBranchId(int first, int pageSize, String sortField, Boolean asc, Integer branchId, Map<String, Object> filters);
    
    public Long getTotalRegistors(Integer branchId, Map<String, Object> filters) ;

}
