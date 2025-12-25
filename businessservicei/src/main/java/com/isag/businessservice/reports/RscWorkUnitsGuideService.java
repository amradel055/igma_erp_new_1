/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice.reports;

import com.igma.reports.RscWorkUnitsGuideBean;
import com.igma.reports.searchBean.RscWorkUnitsGuideSearchBean;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author Mostafa
 */
@Remote
public interface RscWorkUnitsGuideService {
        public List<RscWorkUnitsGuideBean> getAllRscWorkUnitsGuideBeanBySearchBean(RscWorkUnitsGuideSearchBean rscWorkUnitsGuideSearchBean,Integer branchId);
}
