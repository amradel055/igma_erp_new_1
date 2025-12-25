/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.bussinessservice.global.Utility;
import com.isag.core.GenericDAO;
import com.isag.views.QuantityItemsStoreByDate;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

/**
 *
 * @author anady
 */
@Stateless
public class QuantityItemsStoreServiceByDateImpl implements QuantityItemsStoreByDateService {

    @EJB
    private GenericDAO dao;

    @Override
    public List<QuantityItemsStoreByDate> findInventoryItemsList(Integer inventoryId, Integer branchId, Boolean sellBuy) {
        Map<String, Object> params = new HashMap();
        params.put("inventoryId", inventoryId);
        params.put("branchId", branchId);
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT inv FROM QuantityItemsStoreByDate inv WHERE inv.inventoryId = :inventoryId AND inv.branchId = :branchId");
        if (sellBuy) {
            sql.append(" and inv.screenCode NOT IN (1 , 2)");
        } else {
            sql.append(" and inv.screenCode NOT IN (3 , 4)");
        }
        return dao.findListByQuery(sql.toString(), params);

    }

    @Override
    public synchronized BigDecimal findInventoryItem(Integer inventoryId, Integer branchId, Integer itemId, Boolean sellBuy, Date date) {
        dao.executeNativeQuery("select sql_mode_function()");
        Map<String, Object> params = new HashMap();
        params.put("inventoryId", inventoryId);
        params.put("branchId", branchId);
        params.put("itemId", itemId);
        params.put("date", date);
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT sum(inv.qty) FROM QuantityItemsStoreByDate inv WHERE inv.inventoryId = :inventoryId AND inv.branchId = :branchId AND inv.itemId = :itemId AND inv.date <= :date");
        if (sellBuy) {
            sql.append(" and inv.screenCode NOT IN (1 , 2)");
        } else {
            sql.append(" and inv.screenCode NOT IN (3 , 4)");
        }

        sql.append(" group by inv.itemId ");

        List<BigDecimal> itemsStores = dao.findListByQuery(sql.toString(), params);

        return (itemsStores != null && itemsStores.size() > 0) ? itemsStores.get(0) : BigDecimal.ZERO;
    }

    @Override
    public synchronized BigDecimal findInventoryItemByDate(Integer inventoryId, Integer branchId, Integer itemId, Date date) {
        dao.executeNativeQuery("select sql_mode_function()");
        Map<String, Object> params = new HashMap();
        params.put("inventoryId", inventoryId);
        params.put("branchId", branchId);
        params.put("itemId", itemId);
        params.put("date", date);
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT sum(inv.qty) FROM QuantityItemsStoreByDate inv WHERE inv.inventoryId = :inventoryId AND inv.branchId = :branchId AND inv.itemId = :itemId AND inv.date < :date");
        sql.append(" and inv.screenCode NOT IN (1 , 2)");

        sql.append(" group by inv.itemId ");

        List<BigDecimal> itemsStores = dao.findListByQuery(sql.toString(), params);

        return (itemsStores != null && itemsStores.size() > 0) ? itemsStores.get(0) : null;
    }

    @Override
    public List<QuantityItemsStoreByDate> findItemsForBranchList(Integer itemId, Integer branchId, Boolean sellBuy) {
        Map<String, Object> params = new HashMap();
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT inv FROM QuantityItemsStoreByDate inv WHERE inv.itemId = :itemId AND inv.branchId = :branchId AND inv.inventoryId != null");
        params.put("itemId", itemId);
        params.put("branchId", branchId);
        if (sellBuy) {
            sql.append(" and inv.screenCode NOT IN (1 , 2)");
        } else {
            sql.append(" and inv.screenCode NOT IN (3 , 4)");
        }
        return dao.findListByQuery(sql.toString(), params);

    }

    @Override
    public List<QuantityItemsStoreByDate> findAllQuantityItemsListStoreByBranchId(Integer branchId, Boolean sellBuy) {
        Map<String, Object> params = new HashMap();
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT inv FROM QuantityItemsStoreByDate inv WHERE inv.branchId = :branchId AND inv.inventoryId != null");
        params.put("branchId", branchId);
        if (sellBuy) {
            sql.append(" and inv.screenCode NOT IN (1 , 2)");
        } else {
            sql.append(" and inv.screenCode NOT IN (3 , 4)");
        }
        return dao.findListByQuery(sql.toString(), params);
    }

    @Override
    public BigDecimal getQuantatyItemByinventory(Integer invInventoryId, String invItemId, Boolean sellBuy, Date date) {

        StringBuilder query = new StringBuilder();
        String dateStr = null;
        if (date != null) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            dateStr = dateFormat.format(date);

        }
        query.append("SELECT (SUM((IFNULL(`i`.`qtyin`, 0) * IFNULL(`i`.`screwing`, 1))) - SUM((IFNULL(`i`.`qtyout`, 0) * IFNULL(`i`.`screwing`, 1)))) as qty\n"
                + "   FROM\n"
                + "   ( ");

        createSql(sellBuy, query, invItemId, dateStr, invInventoryId);
        query.append(") as i");

        List<BigDecimal> quantity = dao.executeNativeQuery(query.toString());
        return (quantity != null && !quantity.isEmpty()) ? (quantity.get(0) != null ? quantity.get(0) : BigDecimal.ZERO) : BigDecimal.ZERO;

    }

    @Override
    public StringBuilder createSql(Boolean sellBuy, StringBuilder query, String invItemId, String dateStr, Integer invInventoryId) {
        if (query == null) {
            query = new StringBuilder();
        }
        
        query.append(" SELECT \n"
                + "        `isd`.`difference` AS `qtyin`,\n"
                + "        0 AS `qtyout`,\n"
                + "        IFNULL(`isd`.`screwing`, 1) AS `screwing` , `isd`.inv_item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                + "        'ضبط  المخزون'  AS `ScreenName`  , IFNULL(`ii`.`cost_average`, 0) AS `cost_average`  \n"
                + "    FROM\n"
                + "        `inv_update` `is`\n"
                + "        LEFT JOIN `inv_update_detail` `isd` ON `is`.`id` = `isd`.`inv_update_id` LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `isd`.`inv_item_id`))        \n"
                + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`)) \n"
                + "    WHERE\n"
                + "        (`is`.`date` IS NOT NULL) AND `isd`.`inv_item_id`  in ( " + invItemId + "  ) ");
        if (dateStr != null) {
            query.append(" AND IF ( '").append(dateStr).append("' IS NOT NULL , `is`.`date` <= '").append(dateStr).append("' ,true)");
        }
        if (invInventoryId != null) {
            query.append("  AND `is`.`inventory_id` = \n").append(invInventoryId);
        }
        
        if (!sellBuy) {
            query.append("  UNION ALL  SELECT \n"
                    + "        IFNULL(`ipid`.`quantity`, 0) AS `qtyin`,\n"
                    + "        0 AS `qtyout`,\n"
                    + "        IFNULL(`ipid`.`screwing`, 1) AS `screwing` , `ipid`.item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                    + "        'فاتورة مشتريات' AS `ScreenName` , IFNULL(`ii`.`cost_average`, 0) AS `cost_average` \n"
                    + "    FROM\n"
                    + "        `inv_purchase_invoice` `ipi`\n"
                    + "        LEFT JOIN `inv_purchase_invoice_detail` `ipid` ON `ipi`.`id` = `ipid`.`inv_purchase_invoice_id` "
                    + "        LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `ipid`.`item_id`))\n"
                    + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`))\n"
                    + "    WHERE\n"
                    + "        ((`ipi`.`type` = 0) AND (`ipi`.`date` IS NOT NULL)) AND `ipid`.`item_id`  in ( " + invItemId + "  ) ");
            if (dateStr != null) {
                query.append(" AND IF ( '").append(dateStr).append("' IS NOT NULL , `ipi`.`date` <= '").append(dateStr).append("' ,true)");
            }
            if (invInventoryId != null) {
                query.append("  AND `ipi`.`inv_inventory_id` = \n").append(invInventoryId);
            }
            query.append("  UNION ALL SELECT \n"
                    + "        0 AS `qtyin`,\n"
                    + "        IFNULL(`ipid`.`quantity`, 0) AS `qtyout`,\n"
                    + "        IFNULL(`ipid`.`screwing`, 1) AS `screwing` , `ipid`.item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                    + "              'فاتورة مبيعات' AS `ScreenName`  , IFNULL(`ii`.`cost_average`, 0) AS `cost_average`  \n"
                    + "    FROM\n"
                    + "        `inv_purchase_invoice` `ipi`\n"
                    + "        LEFT JOIN `inv_purchase_invoice_detail` `ipid` ON `ipi`.`id` = `ipid`.`inv_purchase_invoice_id` "
                    + "     LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `ipid`.`item_id`))        \n"
                    + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`)) \n"
                    + "    WHERE\n"
                    + "        ((`ipi`.`type` = 1) AND (`ipi`.`date` IS NOT NULL)) AND `ipid`.`item_id`  in ( " + invItemId + " )  ");
            if (dateStr != null) {
                query.append("AND IF ( '").append(dateStr).append("' IS NOT NULL , `ipi`.`date` <= '").append(dateStr).append("' ,true) ");
            }
            if (invInventoryId != null) {
                query.append("  AND `ipi`.`inv_inventory_id` = \n").append(invInventoryId);
            }
        } else {
            query.append("  UNION ALL  SELECT \n"
                    + "        0 AS `qtyin`,\n"
                    + "        IFNULL(`iaod`.`quantity`, 0) AS `qtyout`,\n"
                    + "        IFNULL(`iaod`.`screwing`, 1) AS `screwing` , `iaod`.item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                    + "        'اذن اضافة' AS `ScreenName`  , IFNULL(`ii`.`cost_average`, 0) AS `cost_average`  \n"
                    + "    FROM\n"
                    + "        `inv_addingorder` `iao`\n"
                    + "        LEFT JOIN `inv_addingorder_detail` `iaod` ON `iao`.`id` = `iaod`.`addingorder_id` LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `iaod`.`item_id`))        \n"
                    + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`)) \n"
                    + "    WHERE\n"
                    + "         `iao`.`type` = 1  AND `iao`.`date` IS NOT NULL  AND `iaod`.`item_id`  in ( " + invItemId + "  ) ");
            if (dateStr != null) {
                query.append("AND IF ( '").append(dateStr).append("' IS NOT NULL , `iao`.`date` <= '").append(dateStr).append("' ,true)");
            }
            if (invInventoryId != null) {
                query.append("  AND `iao`.`inv_inventory_id` = \n").append(invInventoryId);
            }
            query.append(" UNION ALL SELECT \n"
                    + "		IFNULL(`iaod`.`quantity`, 0) AS `qtyin`,\n"
                    + "        0 AS `qtyout`,\n"
                    + "        IFNULL(`iaod`.`screwing`, 1) AS `screwing` , `iaod`.item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                    + "       'اذن صرف'  AS `ScreenName`  , IFNULL(`ii`.`cost_average`, 0) AS `cost_average`  \n"
                    + "    FROM\n"
                    + "        `inv_addingorder` `iao`\n"
                    + "        LEFT JOIN `inv_addingorder_detail` `iaod` ON `iao`.`id` = `iaod`.`addingorder_id` LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `iaod`.`item_id`))       \n"
                    + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`)) \n"
                    + "    WHERE\n"
                    + "    `iao`.`type` = 0  AND `iao`.`date` IS NOT NULL  AND `iaod`.`item_id`  in ( " + invItemId + "  ) ");
            if (dateStr != null) {
                query.append("AND IF ( '").append(dateStr).append("' IS NOT NULL , `iao`.`date` <= '").append(dateStr).append("' ,true)");
            }
            if (invInventoryId != null) {
                query.append("  AND `iao`.`inv_inventory_id` = \n").append(invInventoryId);
            }
        }

        query.append(" UNION ALL SELECT \n"
                + "        0 AS `qtyin`,\n"
                + "        IFNULL(`ird`.`amount`, 0) AS `qtyout`,\n"
                + "        IFNULL(`ird`.`screwing`, 1) AS `screwing` , `ird`.item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                + "        'حجز بضاعة' AS `ScreenName`  , IFNULL(`ii`.`cost_average`, 0) AS `cost_average`  \n"
                + "    FROM\n"
                + "        `inv_reservation` `ir`\n"
                + "        LEFT JOIN `inv_reservation_detail` `ird` ON `ir`.`id` = `ird`.`reservation_id` LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `ird`.`item_id`))        \n"
                + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`)) \n"
                + "    WHERE\n"
                + "        `ir`.`reservation_date` IS NOT NULL\n"
                + "            AND `ir`.`end_date` >= (NOW() - INTERVAL 1 DAY) AND `ird`.`item_id`  in ( " + invItemId + " ) ");
        if (dateStr != null) {
            query.append(" AND IF ( '").append(dateStr).append("' IS NOT NULL , `ir`.`end_date` <= '").append(dateStr).append("' ,true)");
        }
        if (invInventoryId != null) {
            query.append("  AND `ir`.`inv_id` = \n").append(invInventoryId);
        }

        query.append(" UNION ALL SELECT \n"
                + "        IFNULL(`pwod`.`screwing`, 1) * IFNULL(`pwod`.`quantity`, 0) AS `qtyin`,\n"
                + "        0 AS `qtyout`,\n"
                + "        IFNULL(`pwod`.`screwing`, 1) AS `screwing` , `pwod`.item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                + "        'امر شغل دخول' AS `ScreenName`  , IFNULL(`ii`.`cost_average`, 0) AS `cost_average`  \n"
                + "    FROM\n"
                + "        `pro_work_order_head` `pwo`\n"
                + "        LEFT JOIN `pro_work_order_detail` `pwod` ON `pwo`.`id` = `pwod`.`pro_work_order_id` LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `pwod`.`item_id`))        \n"
                + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`))\n"
                + "    WHERE\n"
                + "        ((`pwo`.`date` IS NOT NULL)) AND `pwod`.`item_id`  in ( " + invItemId + " ) ");
        if (dateStr != null) {
            query.append(" AND IF ( '").append(dateStr).append("' IS NOT NULL , `pwo`.`date` <= '").append(dateStr).append("' ,true)");
        }
        if (invInventoryId != null) {
            query.append("  AND `pwo`.`inventory_id` = \n").append(invInventoryId);
        }

        query.append(" UNION ALL SELECT \n"
                + "        0 AS `qtyin`,\n"
                + "       IFNULL(`pwodr`.`screwing`, 1) * IFNULL(`pwodr`.`quantity`, 0) AS `qtyout`,\n"
                + "        IFNULL(`pwodr`.`screwing`, 1) AS `screwing` , `pwodr`.item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                + "       'امر شغل خروج'  AS `ScreenName`  , IFNULL(`ii`.`cost_average`, 0) AS `cost_average`  \n"
                + "    FROM\n"
                + "        `pro_work_order_head` `pwo`\n"
                + "        LEFT JOIN `pro_work_order_detail` `pwod` ON `pwo`.`id` = `pwod`.`pro_work_order_id`\n"
                + "        LEFT JOIN `pro_work_order_detail_recipe` `pwodr` ON `pwod`.`id` = `pwodr`.`pro_work_order_detail_id` LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `pwodr`.`item_id`))        \n"
                + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`)) \n"
                + "    WHERE\n"
                + "        ((`pwo`.`date` IS NOT NULL)) AND `pwodr`.`item_id`  in ( " + invItemId + " ) ");
        if (dateStr != null) {
            query.append(" AND IF ( '").append(dateStr).append("' IS NOT NULL , `pwo`.`date` <= '").append(dateStr).append("' ,true)");
        }
        if (invInventoryId != null) {
            query.append("  AND `pwo`.`inventory_id` = \n").append(invInventoryId);
        }

        query.append(" UNION ALL SELECT \n"
                + "        0 AS `qtyin`,\n"
                + "        IFNULL(`ipid`.`quantity`, 0) AS `qtyout`,\n"
                + "        IFNULL(`ipid`.`screwing`, 1) AS `screwing` , `ipid`.item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                + "          'مردودات المشتريات'  AS `ScreenName`  , IFNULL(`ii`.`cost_average`, 0) AS `cost_average`  \n"
                + "    FROM\n"
                + "        `inv_purchase_invoice` `ipi`\n"
                + "        LEFT JOIN `inv_purchase_invoice_detail` `ipid` ON `ipi`.`id` = `ipid`.`inv_purchase_invoice_id` LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `ipid`.`item_id`))        \n"
                + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`)) \n"
                + "    WHERE\n"
                + "        ((`ipi`.`type` = 2) AND (`ipi`.`date` IS NOT NULL)) AND `ipid`.`item_id`  in ( " + invItemId + " ) ");
        if (dateStr != null) {
            query.append(" AND IF ( '").append(dateStr).append("' IS NOT NULL , `ipi`.`date` <= '").append(dateStr).append("' ,true)");
        }
        if (invInventoryId != null) {
            query.append("  AND `ipi`.`inv_inventory_id` = \n").append(invInventoryId);
        }
        query.append(" UNION ALL SELECT \n"
                + "        IFNULL(`ipid`.`quantity`, 0) AS `qtyin`,\n"
                + "        0 AS `qtyout`,\n"
                + "        IFNULL(`ipid`.`screwing`, 1) AS `screwing` , `ipid`.item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                + "        'مردودات المبيعات'  AS `ScreenName` , IFNULL(`ii`.`cost_average`, 0) AS `cost_average`  \n"
                + "    FROM\n"
                + "        `inv_purchase_invoice` `ipi`\n"
                + "        LEFT JOIN `inv_purchase_invoice_detail` `ipid` ON `ipi`.`id` = `ipid`.`inv_purchase_invoice_id` LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `ipid`.`item_id`))        \n"
                + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`)) \n"
                + "    WHERE\n"
                + "        ((`ipi`.`type` = 3) AND (`ipi`.`date` IS NOT NULL)) AND `ipid`.`item_id`  in ( " + invItemId + "  ) ");
        if (dateStr != null) {
            query.append(" AND IF ( '").append(dateStr).append("' IS NOT NULL , `ipi`.`date` <= '").append(dateStr).append("' ,true)");
        }
        if (invInventoryId != null) {
            query.append("  AND `ipi`.`inv_inventory_id` = \n").append(invInventoryId);
        }
        query.append(" UNION ALL SELECT \n"
                + "        0 AS `qtyin`,\n"
                + "        IFNULL(`itd`.`amount`, 0) AS `qtyout`,\n"
                + "        IFNULL(`itd`.`screwing`, 1) AS `screwing` , `itd`.inv_item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                + "         'تحويل بين المخازن من ' AS `ScreenName`  , IFNULL(`ii`.`cost_average`, 0) AS `cost_average`  \n"
                + "    FROM\n"
                + "        `inv_transfer` `it`\n"
                + "        LEFT JOIN `inv_transfer_detail` `itd` ON `it`.`id` = `itd`.`inv_transfer_id` LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `itd`.`inv_item_id`))        \n"
                + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`)) \n"
                + "    WHERE\n"
                + "        ((`it`.`transfer_date` IS NOT NULL)\n"
                + "            AND (`it`.`transfer_type` = 0))  AND `itd`.`inv_item_id`  in ( " + invItemId + "  ) ");
        if (dateStr != null) {
            query.append(" AND IF ( '").append(dateStr).append("' IS NOT NULL , `it`.`transfer_date` <= '").append(dateStr).append("' ,true)");
        }
        if (invInventoryId != null) {
            query.append("  AND `it`.`inv_from` = \n").append(invInventoryId);
        }
        query.append(" UNION ALL SELECT \n"
                + "        IFNULL(`itd`.`amount`, 0) AS `qtyin`,\n"
                + "        0 AS `qtyout`,\n"
                + "        IFNULL(`itd`.`screwing`, 1) AS `screwing` , `itd`.inv_item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                + "          'تحويل بين المخازن الى'   AS `ScreenName`  , IFNULL(`ii`.`cost_average`, 0) AS `cost_average`  \n"
                + "    FROM\n"
                + "        `inv_transfer` `it`\n"
                + "        LEFT JOIN `inv_transfer_detail` `itd` ON `it`.`id` = `itd`.`inv_transfer_id` LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `itd`.`inv_item_id`))        \n"
                + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`)) \n"
                + "    WHERE\n"
                + "        ((`it`.`transfer_date` IS NOT NULL)\n"
                + "          AND (`it`.`transfer_type` = 0))  AND `itd`.`inv_item_id` in ( " + invItemId + "  ) ");
        if (dateStr != null) {
            query.append(" AND IF ( '").append(dateStr).append("' IS NOT NULL , `it`.`transfer_date` <= '").append(dateStr).append("' ,true)");
        }
        if (invInventoryId != null) {
            query.append("  AND `it`.`inv_to` = \n").append(invInventoryId);
        }
        
        query.append(" UNION ALL SELECT \n"
                + "        `iobid`.`quantity` AS `qtyin`,\n"
                + "        0 AS `qtyout`,\n"
                + "        IFNULL(`iobid`.`screwing`, 1) AS `screwing` , `iobid`.item_id AS item_id ,ii.code,ii.name as itemName ,ios.name as supplierName,\n"
                + "         'رصيد افتتاحي للاصناف' AS `ScreenName`  , IFNULL(`ii`.`cost_average`, 0) AS `cost_average`  \n"
                + "    FROM\n"
                + "        `inv_openning_balance_item` `iobi`\n"
                + "        LEFT JOIN `inv_openning_balance_item_detail` `iobid` ON `iobi`.`id` = `iobid`.`inv_openning_balance_item_id` LEFT JOIN `inv_item` `ii` ON ((`ii`.`id` = `iobid`.`item_id`))        \n"
                + "         LEFT JOIN `inv_organization_site` `ios` ON ((`ios`.`id` = `ii`.`site_id`)) \n"
                + "    WHERE\n"
                + "        (`iobi`.`date` IS NOT NULL) AND `iobid`.`item_id`  in ( " + invItemId + " )  ");
        if (dateStr != null) {
            query.append(" AND IF ( '").append(dateStr).append("' IS NOT NULL , `iobi`.`date` <= '").append(dateStr).append("' ,true)");
        }
        if (invInventoryId != null) {
            query.append("  AND `iobi`.`inv_inventory_id` = \n").append(invInventoryId);
        }

        return query;
    }

//    @Override
//    public BigDecimal getQuantatyItemByinventoryRecalcCostAvarage(Integer invInventoryId, Integer invItemId, Boolean sellBuy, Date date) {
//
//        StringBuilder query = new StringBuilder();
//        String dateStr = null;
//        if (date != null) {
//            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
//            dateStr = dateFormat.format(date);
//
//        }
//        query.append("SELECT (SUM((IFNULL(`i`.`qtyin`, 0) * IFNULL(`i`.`screwing`, 1))) - SUM((IFNULL(`i`.`qtyout`, 0) * IFNULL(`i`.`screwing`, 1)))) as qty\n"
//                + "   FROM\n"
//                + "   ( ");
//
//        if (!sellBuy) {
//            query.append(" SELECT \n"
//                    + "        IFNULL(`ipid`.`quantity`, 0) AS `qtyin`,\n"
//                    + "        0 AS `qtyout`,\n"
//                    + "        IFNULL(`ipid`.`screwing`, 1) AS `screwing`\n"
//                    + "    FROM\n"
//                    + "        `inv_purchase_invoice` `ipi`\n"
//                    + "        LEFT JOIN `inv_purchase_invoice_detail` `ipid` ON `ipi`.`id` = `ipid`.`inv_purchase_invoice_id`\n"
//                    + "    WHERE\n"
//                    + "        ((`ipi`.`type` = 0) AND (`ipi`.`date` IS NOT NULL)) AND `ipid`.`item_id` = " + invItemId + " ");
//            if (date != null) {
//                query.append(" AND IF ( '").append(dateStr).append("' IS NOT NULL , `ipi`.`date` <= '").append(dateStr).append("' ,true)");
//            }
//            if (invInventoryId != null) {
//                query.append("  AND `ipi`.`inv_inventory_id` = \n").append(invInventoryId);
//            }
//        } else {
//            query.append(" SELECT \n"
//                    + "        0 AS `qtyin`,\n"
//                    + "        IFNULL(`iaod`.`quantity`, 0) AS `qtyout`,\n"
//                    + "        IFNULL(`iaod`.`screwing`, 1) AS `screwing`\n"
//                    + "    FROM\n"
//                    + "        `inv_addingorder` `iao`\n"
//                    + "        LEFT JOIN `inv_addingorder_detail` `iaod` ON `iao`.`id` = `iaod`.`addingorder_id`\n"
//                    + "    WHERE\n"
//                    + "         `iao`.`type` = 1  AND `iao`.`date` IS NOT NULL  AND `iaod`.`item_id` = " + invItemId + " ");
//            if (date != null) {
//                query.append("AND IF ( '").append(dateStr).append("' IS NOT NULL , `iao`.`date` <= '").append(dateStr).append("' ,true)");
//            }
//            if (invInventoryId != null) {
//                query.append("  AND `ipi`.`inv_inventory_id` = \n").append(invInventoryId);
//            }
//            query.append(" UNION ALL SELECT \n"
//                    + "		IFNULL(`iaod`.`quantity`, 0) AS `qtyin`,\n"
//                    + "        0 AS `qtyout`,\n"
//                    + "        IFNULL(`iaod`.`screwing`, 1) AS `screwing`\n"
//                    + "    FROM\n"
//                    + "        `inv_addingorder` `iao`\n"
//                    + "        LEFT JOIN `inv_addingorder_detail` `iaod` ON `iao`.`id` = `iaod`.`addingorder_id`\n"
//                    + "    WHERE\n"
//                    + "    `iao`.`type` = 0  AND `iao`.`date` IS NOT NULL  AND `iaod`.`item_id` = " + invItemId + " ");
//            if (date != null) {
//                query.append("AND IF ( '").append(dateStr).append("' IS NOT NULL , `iao`.`date` <= '").append(dateStr).append("' ,true)");
//            }
//            if (invInventoryId != null) {
//                query.append("  AND `ipi`.`inv_inventory_id` = \n").append(invInventoryId);
//            }
//        }
//
//        query.append(" UNION ALL SELECT \n"
//                + "        IFNULL(`pwod`.`screwing`, 1) * IFNULL(`pwod`.`quantity`, 0) AS `qtyin`,\n"
//                + "        0 AS `qtyout`,\n"
//                + "        IFNULL(`pwod`.`screwing`, 1) AS `screwing`\n"
//                + "    FROM\n"
//                + "        `pro_work_order_head` `pwo`\n"
//                + "        LEFT JOIN `pro_work_order_detail` `pwod` ON `pwo`.`id` = `pwod`.`pro_work_order_id`\n"
//                + "    WHERE\n"
//                + "        ((`pwo`.`date` IS NOT NULL)) AND  `pwod`.`item_id` = " + invItemId + " ");
//        if (date != null) {
//            query.append("AND IF ( '").append(dateStr).append("' IS NOT NULL , `pwo`.`date` <= '").append(dateStr).append("' ,true)");
//        }
//        if (invInventoryId != null) {
//            query.append("  AND `pwo`.`inv_inventory_id` = \n").append(invInventoryId);
//        }
//
//        query.append(" UNION ALL SELECT \n"
//                + "        0 AS `qtyin`,\n"
//                + "       IFNULL(`pwodr`.`screwing`, 1) * IFNULL(`pwodr`.`quantity`, 0) AS `qtyout`,\n"
//                + "        IFNULL(`pwodr`.`screwing`, 1) AS `screwing`\n"
//                + "    FROM\n"
//                + "        `pro_work_order_head` `pwo`\n"
//                + "        LEFT JOIN `pro_work_order_detail` `pwod` ON `pwo`.`id` = `pwod`.`pro_work_order_id`\n"
//                + "        LEFT JOIN `pro_work_order_detail_recipe` `pwodr` ON `pwod`.`id` = `pwodr`.`pro_work_order_detail_id`\n"
//                + "    WHERE\n"
//                + "        ((`pwo`.`date` IS NOT NULL))  AND `pwodr`.`item_id` = " + invItemId + " ");
//        if (date != null) {
//            query.append("AND IF ( '").append(dateStr).append("' IS NOT NULL , `pwo`.`date` <= '").append(dateStr).append("' ,true)");
//        }
//        if (invInventoryId != null) {
//            query.append("  AND `pwo`.`inv_inventory_id` = \n").append(invInventoryId);
//        }
//
//        query.append(" UNION ALL SELECT \n"
//                + "        `iobid`.`quantity` AS `qtyin`,\n"
//                + "        0 AS `qtyout`,\n"
//                + "        IFNULL(`iobid`.`screwing`, 1) AS `screwing`\n"
//                + "    FROM\n"
//                + "        `inv_openning_balance_item` `iobi`\n"
//                + "        LEFT JOIN `inv_openning_balance_item_detail` `iobid` ON `iobi`.`id` = `iobid`.`inv_openning_balance_item_id`\n"
//                + "    WHERE\n"
//                + "        (`iobi`.`date` IS NOT NULL) AND `iobid`.`item_id` = " + invItemId + " ");
//        if (date != null) {
//            query.append(" AND IF ( '").append(dateStr).append("' IS NOT NULL , `iobi`.`date` <= '").append(dateStr).append("' ,true)");
//        }
//        if (invInventoryId != null) {
//            query.append("  AND `ipi`.`inv_inventory_id` = \n").append(invInventoryId);
//        }
//        query.append(") as i");
//
//        List<BigDecimal> quantity = dao.executeNativeQuery(query.toString());
//        return (quantity != null && !quantity.isEmpty()) ? (quantity.get(0) != null ? quantity.get(0) : BigDecimal.ZERO) : BigDecimal.ZERO;
//
//    }
//    
    @Override
    public Map<Integer, BigDecimal> getAllQuantatyItemByinventory(Integer invInventoryId, String invItemId, Boolean sellBuy, Date date) {
        Map<Integer, BigDecimal> map = new HashMap<>();
        StringBuilder query = new StringBuilder();
        String dateStr = null;
        if (date != null) {
            dateStr = Utility.formateDateFrom(date);
        }
        query.append("SELECT item_id , (SUM((IFNULL(`i`.`qtyin`, 0) * IFNULL(`i`.`screwing`, 1))) - SUM((IFNULL(`i`.`qtyout`, 0) * IFNULL(`i`.`screwing`, 1)))) as qty\n"
                + "   FROM\n"
                + "   ( ");
        createSql(sellBuy, query, invItemId, dateStr, invInventoryId);
        query.append(") as i group by item_id");

        List<Object[]> res = dao.executeNativeQuery(query.toString());
        Iterator it = res.iterator();
        while (it.hasNext()) {
            Object[] line = (Object[]) it.next();
            map.put((Integer) line[0], (BigDecimal) line[1]);
        }
        return map;

    }

}
