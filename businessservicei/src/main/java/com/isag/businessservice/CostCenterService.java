/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.igma.reports.searchBean.CostCenterSearchBean;
import com.isag.dto.CostCenterDTO;
import com.isag.entity.CostCenter;
import com.isag.entity.IsagUser;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq003
 */
@Remote
public interface CostCenterService {

    public List<CostCenter> getAllCostCenterRoots();

    public List<CostCenter> getCompanyCostCenterRoots(Integer companyId);

    public List<CostCenter> getAllCostCenters(Integer branchId);

    public List<CostCenter> getCompanyCostCenters(Integer companyId);

    public void deleteCostCenter(CostCenter selectedCS);

    public CostCenter addCostCenter(CostCenter newCostCenter);

    public void saveCostCenter(CostCenter newCostCenter);

    public CostCenter findCostCenter(Integer costCenterId);

    public CostCenter findCostCenterByCode(Integer parentCode, Integer branchId);

    public List<CostCenter> getBranchCostCentersActive(Integer id);

    public List<CostCenter> getAllSubCostCenterByBranchIdActive(Integer id);

    public List<CostCenter> getActiveSubCostCentersByBranch(Integer branchId);

    public List<CostCenter> getBranchWithoutParentCostCenters(Integer branchId);

    public List<CostCenter> getBranchCostCenterRoots(Integer id);

    public List<CostCenter> getAllCostCentersIndex(CostCenterSearchBean costCenterSearchBean);

    public List<CostCenter> getAllCostCenterByBranchIdAndAccNumOrShotCode(Integer selectedBranchId, Integer CostCenterCode);

    public List<CostCenter> getAllCostCenterByBranchIdAndAccNumOrShotCode(Integer selectedBranchId, Integer CostCenterCode, Integer CostCenterId);

    public List<CostCenter> getAllSubCostCenterByBranchIdActiveAndCostCenterId(Integer costCenterId);

    public List<CostCenter> getAllSubCostCenterByBranchIdActiveAndLevel(Integer branchId, Integer level);
    
    public List<CostCenterDTO> getActiveSubCostCentersByBranchDTO(Integer branchId);

    public List<CostCenterDTO> findByCompany(Integer companyId);

    public CostCenterDTO findById(Integer id);

    public CostCenterDTO save(CostCenterDTO costCenterDTO, IsagUser user);

    public void delete(Integer id);
}
