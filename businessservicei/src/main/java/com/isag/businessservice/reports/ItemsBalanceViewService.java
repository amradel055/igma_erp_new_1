/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice.reports;

import com.igma.reports.BankBalanceReportBean;
import com.isag.entity.GlBank;
import com.isag.entity.GlYear;
import com.isag.entity.Symbol;
import com.isag.views.ItemsBalanceView;
import java.util.Date;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface ItemsBalanceViewService {

    public List<ItemsBalanceView> getAllBankBalancesTransactions(Integer branchId, Date dateFrom, Date dateTo, Integer bankIdFrom, Integer bankIdTo, Integer itemSerialFrom, Integer itemSerialTo);

    public List<ItemsBalanceView> getAllBankBalancesTransactionsByBankId(Integer branchId, GlYear glYear, Date dateTo, StringBuilder builder, Integer itemSerialFrom, Integer itemSerialTo);

    public List<BankBalanceReportBean> searchItemsBalanceReport(
            List<GlBank> selectedBanksFrom,
            List<GlBank> selectedBanksTo,
            List<Symbol> selectedItemsFrom,
            List<Symbol> selectedItemsTo,
            Date dateFrom,
            Date dateTo,
            GlYear glYear,
            Integer branchId);
}
