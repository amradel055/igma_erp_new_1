/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.bussinessservice.global;

import com.isag.core.GenericDAO;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

/**
 *
 * @author amr
 */
@Stateless
public class GlobalInventoryServiceImpl implements GlobalInventoryService {

    @EJB
    private GenericDAO dao;

    @Override
    public synchronized BigDecimal findCostAvarageForItemByDate(Integer inventoryId, Integer branchId, Integer itemId, Date date) {
//        Map<String, Object> params = new HashMap();
        Map<String, Object> params1 = new HashMap();
//        params.put("inventoryId", inventoryId);
//        params.put("branchId", branchId);
//        params.put("itemId", itemId);
//        params.put("date", date);
        StringBuilder sql = new StringBuilder();
        List<BigDecimal> itemsStores = null;
        sql.append(" select cost_avarage from ( select ipid.cost_avarage , ipi.date from inv_purchase_invoice ipi left join inv_purchase_invoice_detail ipid on ipi.id = ipid.inv_purchase_invoice_id\n"
                + "where ipi.branch_id = " + branchId + " and ipi.type = 0 and ipi.date <= '" + Utility.formateDateWithOutTime(date) + "' and ipid.item_id = " + itemId + " \n"
                + "union all\n"
                + "select pwod.cost_avarage , pwo.date  from pro_work_order_head pwo left join pro_work_order_detail pwod on pwo.id = pwod.pro_work_order_id\n"
                + "where pwo.branch_id = " + branchId + " and pwo.date <= '" + Utility.formateDateWithOutTime(date) + "' and pwod.item_id = " + itemId + " ) s order by date DESC ");
//        sql.append("SELECT ipid.costAvarage FROM InvPurchaseInvoiceDetail ipid LEFT JOIN InvPurchaseInvoice ipi WHERE ipid.invPurchaseInvoiceId.id = ipi.id  AND  ipi.branchId.id = :branchId and ipi.type = false AND ipid.itemId.id = :itemId AND ipi.date <= :date order by ipi.date DESC");
//        sql.append("SELECT ipid.costAvarage FROM InvPurchaseInvoiceDetail ipid LEFT JOIN InvPurchaseInvoice ipi WHERE ipid.invPurchaseInvoiceId.id = ipi.id  AND ipi.invInventoryId.id = :inventoryId AND ipi.branchId.id = :branchId and ipi.type = false AND ipid.itemId.id = :itemId AND ipi.date <= :date order by ipi.date DESC");
//        sql.append("SELECT i.costAverage FROM InvItem i where i.id = :itemId ");

        itemsStores = dao.executeNativeQuery(sql.toString());
//        itemsStores = dao.findListByQuery(sql.toString(), params);

        if (itemsStores == null || itemsStores.isEmpty()) {
            params1.put("itemId", itemId);
            StringBuilder query = new StringBuilder();
            query.append("SELECT i.cost FROM InvOpenningBalanceItemDetail i where i.itemId.id = :itemId ");
            itemsStores = dao.findListByQuery(query.toString(), params1);
        }

        return (itemsStores != null && itemsStores.size() > 0) ? itemsStores.get(0) : null;
    }

}
