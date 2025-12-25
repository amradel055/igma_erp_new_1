/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice.reports;

import com.igma.reports.searchBean.SubAccountSummarySearchBean;
import com.isag.comparatorsVars.CashAccountItemsViewComparator;
import com.isag.core.GenericDAO;
import com.isag.dto.GlBankDTO;
import com.isag.entity.GlYear;
import com.isag.views.CashAccountItemsView;
import com.isag.views.SubAccountSummaryReport;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

/**
 *
 * @author WIN7
 */
@Stateless
public class CashAccountItemsViewServiceImpl implements CashAccountItemsViewService {

    @EJB
    private GenericDAO dao;

    @Override
    public List<CashAccountItemsView> findAllCashAccountSettlment(SubAccountSummarySearchBean cashAccountSettlementSearchBean) {
        Map<String, Object> params = new HashMap();
        params.put("branchId", cashAccountSettlementSearchBean.getBranchId());
        String sql = "SELECT cas FROM CashAccountItemsView cas WHERE cas.branchId = :branchId " + createSql(cashAccountSettlementSearchBean, params) + " order by cas.bankId asc ,cas.date ,cas.ordered ";

        return dao.findListByQuery(sql, params);
    }

    @Override
    public List<CashAccountItemsView> findAllRemainingCashAccountSettlment(SubAccountSummarySearchBean cashAccountSettlementSearchBean, StringBuilder stringBuilder) {
        Map<String, Object> params = new HashMap();
        params.put("branchId", cashAccountSettlementSearchBean.getBranchId());
        String sql = "SELECT cas FROM CashAccountItemsView cas WHERE cas.branchId = :branchId";
        StringBuilder sb = new StringBuilder();
        sb.append(sql);
        sb.append(" and cas.bankId in ( ");
        sb.append(stringBuilder);
        sb.append(" )");
      //  sb.append(" group by cas.bankId ");

        return dao.findListByQuery(sb.toString(), params);
    }

    @Override
    public List<CashAccountItemsView> findAllCashAccountSettlmentForLineCheck(SubAccountSummarySearchBean cashAccountSettlementSearchBean) {
        Map<String, Object> params = new HashMap();
        params.put("branchId", cashAccountSettlementSearchBean.getBranchId());
        String sql = "SELECT cas FROM CashAccountItemsView cas WHERE cas.branchId = :branchId and cas.paymentType = 2" + createSql(cashAccountSettlementSearchBean, params);

        return dao.findListByQuery(sql, params);
    }

    public String createSql(SubAccountSummarySearchBean cashAccountSettlementSearchBean, Map<String, Object> params) {
        StringBuilder sql = new StringBuilder();
        addGlBankFromAndTo(sql, params, cashAccountSettlementSearchBean);
        addDateFromAndTo(sql, cashAccountSettlementSearchBean);
        addType(sql, params, cashAccountSettlementSearchBean);
        addtransactionType(sql, params, cashAccountSettlementSearchBean);
        addserialFromAndTo(sql, params, cashAccountSettlementSearchBean);
        addItemsFromAndTo(sql, params, cashAccountSettlementSearchBean);
        // addOrderBy(sql, cashAccountSettlementSearchBean);
        return sql.toString();
    }

    private void addGlBankFromAndTo(StringBuilder sql, Map<String, Object> params, SubAccountSummarySearchBean cashAccountSettlementSearchBean) {
        // Handle multi-select bank list
        if (cashAccountSettlementSearchBean.getGlBankDTOListSelected() != null 
                && !cashAccountSettlementSearchBean.getGlBankDTOListSelected().isEmpty()) {
            StringBuilder bankIds = new StringBuilder();
            for (int i = 0; i < cashAccountSettlementSearchBean.getGlBankDTOListSelected().size(); i++) {
                if (i > 0) {
                    bankIds.append(",");
                }
                bankIds.append(cashAccountSettlementSearchBean.getGlBankDTOListSelected().get(i).getId());
            }
            sql.append(" and cas.bankId IN (").append(bankIds.toString()).append(")");
        } else {
            // Fallback to range selection
            if (cashAccountSettlementSearchBean.getGlBankFrom() != null && cashAccountSettlementSearchBean.getGlBankFrom().getId() > 0) {
                sql.append(" and cas.bankId >= :glBankFrom");
                params.put("glBankFrom", cashAccountSettlementSearchBean.getGlBankFrom().getId());
            }

            if (cashAccountSettlementSearchBean.getGlBankTo() != null && cashAccountSettlementSearchBean.getGlBankTo().getId() > 0) {
                sql.append(" and cas.bankId <= :glBankTo");
                params.put("glBankTo", cashAccountSettlementSearchBean.getGlBankTo().getId());
            }
        }
    }
    
    private void addItemsFromAndTo(StringBuilder sql, Map<String, Object> params, SubAccountSummarySearchBean cashAccountSettlementSearchBean) {
        // Handle multi-select item list
        if (cashAccountSettlementSearchBean.getItemSerialListSelected() != null 
                && !cashAccountSettlementSearchBean.getItemSerialListSelected().isEmpty()) {
            StringBuilder itemSerials = new StringBuilder();
            for (int i = 0; i < cashAccountSettlementSearchBean.getItemSerialListSelected().size(); i++) {
                if (i > 0) {
                    itemSerials.append(",");
                }
                itemSerials.append(cashAccountSettlementSearchBean.getItemSerialListSelected().get(i).getSerial());
            }
            sql.append(" and cas.itemSerial IN (").append(itemSerials.toString()).append(")");
        } else {
            // Fallback to range selection
            if (cashAccountSettlementSearchBean.getItemSerialFrom() != null && cashAccountSettlementSearchBean.getItemSerialFrom().getId() > 0) {
                sql.append(" and cas.itemSerial >= :itemSerialFrom");
                params.put("itemSerialFrom", cashAccountSettlementSearchBean.getItemSerialFrom().getSerial());
            }

            if (cashAccountSettlementSearchBean.getItemSerialTo()!= null && cashAccountSettlementSearchBean.getItemSerialTo().getId() > 0) {
                sql.append(" and cas.itemSerial <= :itemSerialTo");
                params.put("itemSerialTo", cashAccountSettlementSearchBean.getItemSerialTo().getSerial());
            }
        }
    }

    public void addDateFromAndTo(StringBuilder sql, SubAccountSummarySearchBean cashAccountSettlementSearchBean) {
        if (cashAccountSettlementSearchBean.getDateFrom() != null) {
            String d3 = new SimpleDateFormat("yyyy-MM-dd").format(cashAccountSettlementSearchBean.getDateFrom());
            sql.append(" and cas.date >= '").append(d3).append("'");
        }

        if (cashAccountSettlementSearchBean.getDateTo() != null) {
            String d3 = new SimpleDateFormat("yyyy-MM-dd").format(cashAccountSettlementSearchBean.getDateTo());
            sql.append(" and cas.date <= '").append(d3).append("'");
        }
    }

    private void addType(StringBuilder sql, Map<String, Object> params, SubAccountSummarySearchBean cashAccountSettlementSearchBean) {
        if (cashAccountSettlementSearchBean.getType() != null && cashAccountSettlementSearchBean.getType() != 3) {
            sql.append(" and cas.type = :type");
            params.put("type", cashAccountSettlementSearchBean.getType());
        }
    }
    
    private void addtransactionType(StringBuilder sql, Map<String, Object> params, SubAccountSummarySearchBean cashAccountSettlementSearchBean) {
        if (cashAccountSettlementSearchBean.getTransactionType() != null) {
            sql.append(" and cas.typeId = :transactionType");
            params.put("transactionType", cashAccountSettlementSearchBean.getTransactionType());
        }
    } 
     private void addserialFromAndTo(StringBuilder sql, Map<String, Object> params, SubAccountSummarySearchBean cashAccountSettlementSearchBean) {
        if (cashAccountSettlementSearchBean.getSerialFrom() != null ) {
            sql.append(" and cas.serial >= :serialFrom");
            params.put("serialFrom", cashAccountSettlementSearchBean.getSerialFrom().toString());
        }

        if (cashAccountSettlementSearchBean.getSerialTo() != null ) {
            sql.append(" and cas.serial <= :serialTo");
            params.put("serialTo", cashAccountSettlementSearchBean.getSerialTo().toString());
        }
    }

    private void addOrderBy(StringBuilder sql, SubAccountSummarySearchBean cashAccountSettlementSearchBean) {
        if (cashAccountSettlementSearchBean.getOrderBy() != null && cashAccountSettlementSearchBean.getOrderBy() == 0) {
            sql.append(" order by cas.date");
        } else {
            sql.append(" order by cas.value");
        }
    }

    public void addDateFromAndToForOpeningBalance(StringBuilder sql, SubAccountSummarySearchBean cashAccountSettlementSearchBean, GlYear glYear) {
//        if (glYear.getDateFrom() != null) {
//            String d3 = new SimpleDateFormat("yyyy-MM-dd").format(glYear.getDateFrom());
//            sql.append(" and cas.date >= '").append(d3).append("'");
//        }

        if (cashAccountSettlementSearchBean.getDateTo() != null) {
            String d3 = new SimpleDateFormat("yyyy-MM-dd").format(cashAccountSettlementSearchBean.getDateFrom());
            sql.append(" and cas.date ").append("< '").append(d3).append("'");
        }
    }

    public List<CashAccountItemsView> getTheListBasedOnBankIdGroup(List<Object[]> res) {

        List<CashAccountItemsView> cashAccountSettlmentViewList = new ArrayList<>();

        Iterator it = res.iterator();
        while (it.hasNext()) {
            Object[] line = (Object[]) it.next();
            CashAccountItemsView cashsIterated = new CashAccountItemsView();
            cashsIterated.setValue((BigDecimal) line[0]);
            cashsIterated.setBankId((Integer) line[1]);
            cashAccountSettlmentViewList.add(cashsIterated);
        }
        return cashAccountSettlmentViewList;
    }
    
    @Override
    public CashAccountItemsResult processAndBuildReports(SubAccountSummarySearchBean cashAccountSettlementSearchBean, Map<Integer, GlBankDTO> glBankMap) {
        CashAccountItemsResult result = new CashAccountItemsResult();
        
        // Initialize maps with zero values
        if (glBankMap != null && !glBankMap.isEmpty()) {
            for (GlBankDTO gb : glBankMap.values()) {
                result.getTotalForDebitMap().put(gb.getId(), BigDecimal.ZERO);
                result.getTotalForCreditMap().put(gb.getId(), BigDecimal.ZERO);
                result.getTotalForBalanceMap().put(gb.getId(), BigDecimal.ZERO);
                result.getOpeningBalanceMap().put(gb.getId(), BigDecimal.ZERO);
            }
        }
        
        // Handle multi-select banks or range selection
        Map<Integer, GlBankDTO> glBankCopyMap = new HashMap<>();
        if (cashAccountSettlementSearchBean.getGlBankDTOListSelected() != null 
                && !cashAccountSettlementSearchBean.getGlBankDTOListSelected().isEmpty()) {
            // Use selected banks from checkbox menu
            for (GlBankDTO selectedBank : cashAccountSettlementSearchBean.getGlBankDTOListSelected()) {
                if (glBankMap.containsKey(selectedBank.getId())) {
                    glBankCopyMap.put(selectedBank.getId(), glBankMap.get(selectedBank.getId()));
                }
            }
        } else if (cashAccountSettlementSearchBean.getGlBankFrom() != null 
                && cashAccountSettlementSearchBean.getGlBankTo() != null) {
            // Fallback to range selection
            for (Integer key : glBankMap.keySet()) {
                if (key >= cashAccountSettlementSearchBean.getGlBankFrom().getId() 
                        && key <= cashAccountSettlementSearchBean.getGlBankTo().getId()) {
                    glBankCopyMap.put(key, glBankMap.get(key));
                }
            }
        }
        result.setGlBankCopyMap(glBankCopyMap);
        
        // Fetch data from database
        List<CashAccountItemsView> cashAccountSettlementList = findAllCashAccountSettlment(cashAccountSettlementSearchBean);
        
        // Sort if needed
        if (cashAccountSettlementSearchBean.getOrderBy() != null && cashAccountSettlementSearchBean.getOrderBy() == 1) {
            cashAccountSettlementList.sort(new CashAccountItemsViewComparator());
        }
        
        // Process data and build reports
        List<SubAccountSummaryReport> cashAccountSettlementReports = new ArrayList<>();
        
        for (CashAccountItemsView cashAccountSettlmentView : cashAccountSettlementList) {
            if (glBankCopyMap.containsKey(cashAccountSettlmentView.getBankId())) {
                glBankCopyMap.remove(cashAccountSettlmentView.getBankId());
            }
            
            SubAccountSummaryReport cashAccountSettlment = new SubAccountSummaryReport();
            cashAccountSettlment.setId(cashAccountSettlmentView.getBanktransactionId());
            cashAccountSettlment.setBankId(cashAccountSettlmentView.getBankId());
            cashAccountSettlment.setBankName(cashAccountSettlmentView.getName());
            cashAccountSettlment.setDate(cashAccountSettlmentView.getDate());
            cashAccountSettlment.setRemark(cashAccountSettlmentView.getRemark());
            cashAccountSettlment.setRemark2(cashAccountSettlmentView.getRemark2());
            cashAccountSettlment.setCode(cashAccountSettlmentView.getCode());
            cashAccountSettlment.setCurrencyName(cashAccountSettlmentView.getCurrencyName());
            cashAccountSettlment.setCurrencyCode(cashAccountSettlmentView.getCurrencyCode());
            cashAccountSettlment.setSerial(cashAccountSettlmentView.getSerial() != null ? cashAccountSettlmentView.getSerial().toString() : null);
            cashAccountSettlment.setTransactionTypeNumber(cashAccountSettlmentView.getTypeId());
            
            // Handle debit/credit based on status and currency type
            if (cashAccountSettlmentView.getStatus() != null) {
                if (cashAccountSettlementSearchBean.getCurrencyType() == 1) {
                    if (cashAccountSettlmentView.getStatus() == 1) {
                        cashAccountSettlment.setDebitAmount(cashAccountSettlmentView.getValue().setScale(2, RoundingMode.UP));
                        cashAccountSettlment.setTransactionType(cashAccountSettlmentView.getTypeName());
                    } else if (cashAccountSettlmentView.getStatus() == 0) {
                        cashAccountSettlment.setCreditAmount(cashAccountSettlmentView.getValue().setScale(2, RoundingMode.UP));
                        cashAccountSettlment.setTransactionType(cashAccountSettlmentView.getTypeName());
                    }
                } else {
                    if (cashAccountSettlmentView.getStatus() == 1) {
                        cashAccountSettlment.setDebitAmount(cashAccountSettlmentView.getValueLocal().setScale(2, RoundingMode.UP));
                        cashAccountSettlment.setTransactionType(cashAccountSettlmentView.getTypeName());
                    } else if (cashAccountSettlmentView.getStatus() == 0) {
                        cashAccountSettlment.setCreditAmount(cashAccountSettlmentView.getValueLocal().setScale(2, RoundingMode.UP));
                        cashAccountSettlment.setTransactionType(cashAccountSettlmentView.getTypeName());
                    }
                }
            }
            
            // Calculate balances
            BigDecimal debit = cashAccountSettlment.getDebitAmount() != null ? cashAccountSettlment.getDebitAmount().setScale(2, RoundingMode.UP) : BigDecimal.ZERO;
            BigDecimal credit = cashAccountSettlment.getCreditAmount() != null ? cashAccountSettlment.getCreditAmount().setScale(2, RoundingMode.UP) : BigDecimal.ZERO;
            BigDecimal balance = result.getTotalForBalanceMap().get(cashAccountSettlment.getBankId());
            balance = balance.add(debit.subtract(credit));
            result.getTotalForBalanceMap().put(cashAccountSettlment.getBankId(), balance.setScale(2, RoundingMode.UP));
            cashAccountSettlment.setBalance(balance.setScale(2, RoundingMode.UP));
            
            // Fill debit and credit totals
            fillDebitAndCreditTotals(result, cashAccountSettlment, debit, credit);
            cashAccountSettlementReports.add(cashAccountSettlment);
        }
        
        // Set totals on each report
        if (cashAccountSettlementReports != null && !cashAccountSettlementReports.isEmpty()) {
            for (SubAccountSummaryReport cash : cashAccountSettlementReports) {
                cash.setTotalCredit(result.getTotalForCreditMap().get(cash.getBankId()).setScale(2, RoundingMode.UP));
                cash.setTotalDebit(result.getTotalForDebitMap().get(cash.getBankId()).setScale(2, RoundingMode.UP));
                cash.setOpeningBalance(result.getOpeningBalanceMap().get(cash.getBankId()).setScale(2, RoundingMode.UP));
            }
        }
        
        result.setCashAccountSettlementReports(cashAccountSettlementReports);
        return result;
    }
    
    private void fillDebitAndCreditTotals(CashAccountItemsResult result, SubAccountSummaryReport cashAccountSettlment, BigDecimal debit, BigDecimal credit) {
        BigDecimal catchDebit = result.getTotalForDebitMap().get(cashAccountSettlment.getBankId());
        BigDecimal catchCredit = result.getTotalForCreditMap().get(cashAccountSettlment.getBankId());
        catchDebit = catchDebit.add(debit);
        catchCredit = catchCredit.add(credit);
        result.getTotalForDebitMap().put(cashAccountSettlment.getBankId(), catchDebit.setScale(2, RoundingMode.UP));
        result.getTotalForCreditMap().put(cashAccountSettlment.getBankId(), catchCredit.setScale(2, RoundingMode.UP));
    }
}
