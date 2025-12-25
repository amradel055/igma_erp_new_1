/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice.reports;

import com.igma.reports.BankBalanceReportBean;
import com.isag.core.GenericDAO;
import com.isag.entity.GlYear;
import com.isag.views.ItemsBalanceView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

/**
 *
 * @author hq002
 */
@Stateless
public class ItemsBalanceViewServiceImpl implements ItemsBalanceViewService {

    @EJB
    private GenericDAO dao;

    @Override
    public List<ItemsBalanceView> getAllBankBalancesTransactions(Integer branchId, Date dateFrom, Date dateTo, Integer bankIdFrom, Integer bankIdTo, Integer itemSerialFrom, Integer itemSerialTo) {
        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
        StringBuilder queryBuilder = new StringBuilder();
        queryBuilder.append("SELECT bbv FROM ItemsBalanceView bbv WHERE bbv.branchId = :branchId ");
        appendDateForQueryBuilder(queryBuilder, dateFrom, dateTo);
        addItemFromAndTo(queryBuilder, params, itemSerialFrom, itemSerialTo);
        addGlBankFromAndTo(queryBuilder, params, bankIdFrom, bankIdTo);
        List<ItemsBalanceView> data = dao.findListByQuery(queryBuilder.toString(), params);

        return data;
    }

    private void appendDateForQueryBuilder(StringBuilder queryBuilder, Date dateFrom, Date dateTo) {
        if (dateFrom != null) {
            String formatDateFrom = new SimpleDateFormat("yyyy-MM-dd").format(dateFrom);
            queryBuilder.append(" and bbv.date >= '").append(formatDateFrom).append(" 00-00-00'");
        }

        if (dateTo != null) {
            String formatDateTo = new SimpleDateFormat("yyyy-MM-dd").format(dateTo);
            queryBuilder.append(" and bbv.date <= '").append(formatDateTo).append(" 23-59-59'");
        }
    }

    private void addGlBankFromAndTo(StringBuilder sql, Map<String, Object> params, Integer bankIdFrom, Integer bankIdTo) {
        if (bankIdFrom != null && bankIdFrom > 0) {
            sql.append(" and bbv.bankIdFrom >= :bankIdFrom");
            params.put("bankIdFrom", bankIdFrom);
        }

        if (bankIdTo != null && bankIdTo > 0) {
            sql.append(" and bbv.bankIdTo <= :bankIdTo");
            params.put("bankIdTo", bankIdTo);
        }
    }
    
    private void addItemFromAndTo(StringBuilder sql, Map<String, Object> params, Integer itemSerialFrom, Integer itemSerialTo) {
        if (itemSerialFrom != null && itemSerialFrom > 0) {
            sql.append(" and bbv.itemSerial >= :itemSerialFrom");
            params.put("itemSerialFrom", itemSerialFrom);
        }

        if (itemSerialTo != null && itemSerialTo > 0) {
            sql.append(" and bbv.itemSerial <= :itemSerialTo");
            params.put("itemSerialTo", itemSerialTo);
        }
    }

    @Override
    public List<ItemsBalanceView> getAllBankBalancesTransactionsByBankId(Integer branchId, GlYear glYear, Date dateTo, StringBuilder builder, Integer itemSerialFrom, Integer itemSerialTo) {
        Map<String, Object> params = new HashMap();
        params.put("branchId", branchId);
//        params.put("glYear", glYear.getYear());
        StringBuilder queryBuilder = new StringBuilder();
        queryBuilder.append("SELECT bbv FROM ItemsBalanceView bbv WHERE bbv.branchId = :branchId ");
        appendDateForQueryBuilder(queryBuilder, glYear.getDateFrom(), dateTo);
        addItemFromAndTo(queryBuilder, params, itemSerialFrom, itemSerialTo);
        appendBanksIdFromAndTo(queryBuilder, params, builder);
//        queryBuilder.append(" and bbv.glYear = :glYear");
        List<ItemsBalanceView> data = dao.findListByQuery(queryBuilder.toString(), params);

        return data;
    }

    private void appendBanksIdFromAndTo(StringBuilder sql, Map<String, Object> params, StringBuilder builder) {
        if (builder != null && builder.length() > 0) {
            sql.append(" and (bbv.bankIdfrom in (").append(builder).append(")");
            sql.append(" or bbv.bankIdTo in (").append(builder).append("))");
        }
    }

    @Override
    public List<BankBalanceReportBean> searchItemsBalanceReport(
            List<com.isag.entity.GlBank> selectedBanksFrom,
            List<com.isag.entity.GlBank> selectedBanksTo,
            List<com.isag.entity.Symbol> selectedItemsFrom,
            List<com.isag.entity.Symbol> selectedItemsTo,
            Date dateFrom,
            Date dateTo,
            com.isag.entity.GlYear glYear,
            Integer branchId) {

        // Build bank IDs
        StringBuilder bankBuilder = new StringBuilder();
        java.util.Set<Integer> selectedBankIds = new java.util.HashSet<>();

        if (selectedBanksFrom != null && !selectedBanksFrom.isEmpty()) {
            for (com.isag.entity.GlBank bank : selectedBanksFrom) {
                selectedBankIds.add(bank.getId());
            }
        }

        if (selectedBanksTo != null && !selectedBanksTo.isEmpty()) {
            for (com.isag.entity.GlBank bank : selectedBanksTo) {
                selectedBankIds.add(bank.getId());
            }
        }

        if (!selectedBankIds.isEmpty()) {
            boolean first = true;
            for (Integer bankId : selectedBankIds) {
                if (!first) {
                    bankBuilder.append(",");
                }
                bankBuilder.append(bankId);
                first = false;
            }
        }

        // Build item serials and set
        java.util.Set<Integer> serchedItemsSet = new java.util.HashSet<>();
        Integer itemSerialFrom = null;
        Integer itemSerialTo = null;

        if (selectedItemsFrom != null && !selectedItemsFrom.isEmpty()) {
            for (com.isag.entity.Symbol symbol : selectedItemsFrom) {
                serchedItemsSet.add(symbol.getSerial());
            }
        }

        if (selectedItemsTo != null && !selectedItemsTo.isEmpty()) {
            for (com.isag.entity.Symbol symbol : selectedItemsTo) {
                serchedItemsSet.add(symbol.getSerial());
            }
        }

        // Get min and max for query optimization
        if (!serchedItemsSet.isEmpty()) {
            itemSerialFrom = java.util.Collections.min(serchedItemsSet);
            itemSerialTo = java.util.Collections.max(serchedItemsSet);
        }

        // Use glYear dates if dateFrom/dateTo are null
        Date actualDateFrom = dateFrom != null ? dateFrom : (glYear != null ? glYear.getDateFrom() : new Date());
        Date actualDateTo = dateTo != null ? dateTo : (glYear != null ? glYear.getDateTo() : new Date());

        // Fetch items balance view data
        List<ItemsBalanceView> itemsBalanceViewList =
            getAllBankBalancesTransactionsByBankId(branchId, glYear, actualDateTo, bankBuilder, itemSerialFrom, itemSerialTo);

        // Process the results
        return processItemsBalanceData(itemsBalanceViewList, actualDateFrom, serchedItemsSet);
    }

    private List<BankBalanceReportBean> processItemsBalanceData(
            List<ItemsBalanceView> itemsBalanceViewList,
            Date dateFrom,
            java.util.Set<Integer> serchedItemsSet) {

        java.util.Map<Integer, BankBalanceReportBean> balanceViewMap = new java.util.HashMap<>();
        List<BankBalanceReportBean> bankBalanceReportBeanList = new java.util.ArrayList<>();

        if (itemsBalanceViewList != null && !itemsBalanceViewList.isEmpty()) {
            for (ItemsBalanceView balanceReportView : itemsBalanceViewList) {
                BankBalanceReportBean balanceReportBean;

                if (balanceReportView.getItemSerial() != null && serchedItemsSet.contains(balanceReportView.getItemSerial())) {
                    balanceReportBean = new BankBalanceReportBean();
                    if (!balanceViewMap.containsKey(balanceReportView.getItemSerial())) {
                        balanceReportBean.setBankId(balanceReportView.getBankIdTo());
                        balanceReportBean.setSerial(balanceReportView.getSerial().toString());
                        balanceReportBean.setBankName(balanceReportView.getBankNameTo() == null ? balanceReportBean.getBankName() : balanceReportView.getBankNameTo());
                        balanceReportBean.setItemName(balanceReportView.getItemName());
                        balanceReportBean.setItemSerial(balanceReportView.getItemSerial());
                        balanceReportBean.setAccountIdTo(balanceReportView.getAccountIdTo());
                        if (balanceReportView.getDate().before(dateFrom)) {
                            balanceReportBean.setPreviousBalance(balanceReportView.getValueLocal() == null ? java.math.BigDecimal.ZERO : balanceReportView.getValueLocal().setScale(2, java.math.RoundingMode.UP));
                        } else {
                            balanceReportBean.setCredit(java.math.BigDecimal.ZERO);
                            balanceReportBean.setDebit(balanceReportView.getValueLocal() != null ? balanceReportView.getValueLocal().setScale(2, java.math.RoundingMode.UP) : java.math.BigDecimal.ZERO);
                        }
                    } else {
                        balanceReportBean = balanceViewMap.get(balanceReportView.getItemSerial());
                        if (balanceReportView.getDate().before(dateFrom)) {
                            balanceReportBean.setPreviousBalance(balanceReportView.getValueLocal() == null ? balanceReportBean.getPreviousBalance().setScale(2, java.math.RoundingMode.UP) : (balanceReportView.getValueLocal().add(balanceReportBean.getPreviousBalance())).setScale(2, java.math.RoundingMode.UP));
                        } else {
                            balanceReportBean.setDebit(balanceReportView.getValueLocal() != null ? (balanceReportBean.getDebit().add(balanceReportView.getValueLocal())).setScale(2, java.math.RoundingMode.UP) : balanceReportBean.getDebit().setScale(2, java.math.RoundingMode.UP));
                        }
                    }

                    balanceReportBean.setBalance((balanceReportBean.getDebit().subtract(balanceReportBean.getCredit()).add(balanceReportBean.getPreviousBalance() != null ? balanceReportBean.getPreviousBalance() : java.math.BigDecimal.ZERO)).setScale(2, java.math.RoundingMode.UP));

                    if (balanceReportBean.getCredit().compareTo(java.math.BigDecimal.ZERO) != 0 || balanceReportBean.getDebit().compareTo(java.math.BigDecimal.ZERO) != 0) {
                        balanceViewMap.put(balanceReportView.getItemSerial(), balanceReportBean);
                    }
                }
            }
        }

        bankBalanceReportBeanList = new java.util.ArrayList<>(balanceViewMap.values());
        return bankBalanceReportBeanList;
    }

}
