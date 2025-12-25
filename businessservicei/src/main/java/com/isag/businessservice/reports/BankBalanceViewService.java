/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice.reports;

import com.isag.dto.BankBalanceReportBeanNew;
import com.isag.dto.BankBalanceReportSearchBean;
import com.isag.dto.BankBalanceViewNew;
import com.isag.entity.GlBank;
import com.isag.entity.GlYear;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface BankBalanceViewService {

    public List<BankBalanceViewNew> getAllBankBalancesTransactions(Integer branchId, Date dateFrom, Date dateTo, Integer bankIdFrom, Integer bankIdTo);

    public List<BankBalanceViewNew> getAllBankBalancesTransactionsByBankId(Integer branchId, GlYear glYear, Date dateTo, StringBuilder builder);

    public List<BankBalanceReportBeanNew> searchNative(BankBalanceReportSearchBean bankBalanceReportSearchBean);

    public BigDecimal findBalanceForBankId(Integer bankId);

    public BigDecimal findCashBalanceByDate(Integer bankId);

    public BigDecimal findSettelmentBalanceByDate(Integer bankId);

    public BigDecimal findTransferBalanceByDate(Integer bankId);

    public BigDecimal findCashBalanceByMonth(Integer bankId);

    public BigDecimal findSettelmentBalanceByMonth(Integer bankId);

    public BigDecimal findTransferBalanceByMonth(Integer bankId);

    public Integer FindInvoiceNumCashSettTranByTypeByDate(List<GlBank> glbankIdList, Integer branchId, Integer transactionType);

    public Integer FindInvoiceNumCashSettTranByTypeByMonth(List<GlBank> glbankIdList, Integer branchId, Integer transactionType);

    public List<BankBalanceReportBeanNew> searchBankBalanceReport(
            List<GlBank> selectedBanksFrom,
            List<GlBank> selectedBanksTo,
            Date dateFrom,
            Date dateTo,
            GlYear glYear,
            Integer branchId);

}
