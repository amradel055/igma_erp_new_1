/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice.reports;

import com.isag.dto.GlBankDTO;
import com.isag.views.SubAccountSummaryReport;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author WIN7
 */
public class CashAccountItemsResult implements Serializable {
    
    private List<SubAccountSummaryReport> cashAccountSettlementReports;
    private Map<Integer, GlBankDTO> glBankCopyMap;
    private Map<Integer, BigDecimal> totalForDebitMap;
    private Map<Integer, BigDecimal> totalForCreditMap;
    private Map<Integer, BigDecimal> totalForBalanceMap;
    private Map<Integer, BigDecimal> openingBalanceMap;
    private BigDecimal totalDebit;
    private BigDecimal totalCredit;
    
    public CashAccountItemsResult() {
        this.cashAccountSettlementReports = null;
        this.glBankCopyMap = new HashMap<>();
        this.totalForDebitMap = new HashMap<>();
        this.totalForCreditMap = new HashMap<>();
        this.totalForBalanceMap = new HashMap<>();
        this.openingBalanceMap = new HashMap<>();
        this.totalDebit = BigDecimal.ZERO;
        this.totalCredit = BigDecimal.ZERO;
    }

    public List<SubAccountSummaryReport> getCashAccountSettlementReports() {
        return cashAccountSettlementReports;
    }

    public void setCashAccountSettlementReports(List<SubAccountSummaryReport> cashAccountSettlementReports) {
        this.cashAccountSettlementReports = cashAccountSettlementReports;
    }

    public Map<Integer, GlBankDTO> getGlBankCopyMap() {
        return glBankCopyMap;
    }

    public void setGlBankCopyMap(Map<Integer, GlBankDTO> glBankCopyMap) {
        this.glBankCopyMap = glBankCopyMap;
    }

    public Map<Integer, BigDecimal> getTotalForDebitMap() {
        return totalForDebitMap;
    }

    public void setTotalForDebitMap(Map<Integer, BigDecimal> totalForDebitMap) {
        this.totalForDebitMap = totalForDebitMap;
    }

    public Map<Integer, BigDecimal> getTotalForCreditMap() {
        return totalForCreditMap;
    }

    public void setTotalForCreditMap(Map<Integer, BigDecimal> totalForCreditMap) {
        this.totalForCreditMap = totalForCreditMap;
    }

    public Map<Integer, BigDecimal> getTotalForBalanceMap() {
        return totalForBalanceMap;
    }

    public void setTotalForBalanceMap(Map<Integer, BigDecimal> totalForBalanceMap) {
        this.totalForBalanceMap = totalForBalanceMap;
    }

    public Map<Integer, BigDecimal> getOpeningBalanceMap() {
        return openingBalanceMap;
    }

    public void setOpeningBalanceMap(Map<Integer, BigDecimal> openingBalanceMap) {
        this.openingBalanceMap = openingBalanceMap;
    }

    public BigDecimal getTotalDebit() {
        return totalDebit;
    }

    public void setTotalDebit(BigDecimal totalDebit) {
        this.totalDebit = totalDebit;
    }

    public BigDecimal getTotalCredit() {
        return totalCredit;
    }

    public void setTotalCredit(BigDecimal totalCredit) {
        this.totalCredit = totalCredit;
    }
}
