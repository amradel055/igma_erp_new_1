/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.api.dto.ProWorkOrderHeadAPI;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.proWorkOrderHeadDTO;
import com.isag.entity.IsagUser;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq004
 */
@Remote
public interface ProWorkOrderHeadService {

    public proWorkOrderHeadDTO save(proWorkOrderHeadDTO workOrderHeadDTO, IsagUser isagUser);

    public void SaveHeadAndDetail(proWorkOrderHeadDTO workOrderHeadDTO, List<InvDetailDTO> invDetailDTOs, IsagUser isagUser);

    public void delete(Integer id, IsagUser isagUser);

    public List<proWorkOrderHeadDTO> getAllProWorkOrder(Integer branchId);

    public List<proWorkOrderHeadDTO> getAllProWorkOrder2(Integer branchId);

    public proWorkOrderHeadDTO findProWorkById(Integer id);

    public void updateActive(Integer id);

    public void saveAPIHead(ProWorkOrderHeadAPI workOrderHeadDTO, IsagUser isagUser);

}
