/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice.reports;

import com.igma.reports.searchBean.SubAccountSummarySearchBean;
import com.isag.views.CashAccountItemsView;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;

/**
 *
 * @author WIN7
 */
@Remote
public interface CashAccountItemsViewService {

    public List<CashAccountItemsView> findAllCashAccountSettlment(SubAccountSummarySearchBean cashAccountSettlementSearchBean);

    public List<CashAccountItemsView> findAllCashAccountSettlmentForLineCheck(SubAccountSummarySearchBean cashAccountSettlementSearchBean);

    public List<CashAccountItemsView> findAllRemainingCashAccountSettlment(SubAccountSummarySearchBean cashAccountSettlementSearchBean, StringBuilder stringBuilder);
    
    public CashAccountItemsResult processAndBuildReports(SubAccountSummarySearchBean cashAccountSettlementSearchBean, Map<Integer, com.isag.dto.GlBankDTO> glBankMap);
}
