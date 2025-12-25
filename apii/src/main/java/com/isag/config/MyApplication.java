/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.config;

import com.isag.rest.CollectingController;
import com.isag.rest.DistributionController;
import com.isag.rest.AuthController;
import com.isag.rest.CartController;
import com.isag.rest.CashAccountItemsRest;
import com.isag.rest.CustomersController;
import com.isag.rest.DeliveryController;
import com.isag.rest.GlBankController;
import com.isag.rest.IgmaRest;
import com.isag.rest.InvInventoryRest;
import com.isag.rest.InvPurchaseInvoiceDetailRest;
import com.isag.rest.clientAccountBalanceRest;
import com.isag.rest.InvTransferDetailRest;
import com.isag.rest.LoginRest;
import com.isag.rest.MonitorRest;
import com.isag.rest.OrdersController;
import com.isag.rest.ProWorkOrderDetailRest;
import com.isag.rest.RestaurantCategoryScreenController;
import com.isag.rest.RestaurantItemController;
import com.isag.rest.RestaurantMainScreenController;
import com.isag.rest.clientAccountRest;
import com.isag.rest.contractorAccountBalanceRest;
import com.isag.rest.contractorAccountRest;
import com.isag.rest.supplierAccountBalanceRest;
import com.isag.rest.supplierAccountRest;
import java.util.HashSet;
import java.util.Set;
import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

/**
 *
 * @author AHMEDESSAM
 */
@ApplicationPath("/rest/*")
public class MyApplication extends Application {

    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new HashSet<>();
        resources.add(LoginRest.class);
        resources.add(MonitorRest.class);
//        resources.add(InvPurchaseInvoiceRest.class);
        resources.add(AuthenticationFilter.class);
        resources.add(clientAccountRest.class);
        resources.add(supplierAccountRest.class);
        resources.add(contractorAccountRest.class);
        resources.add(clientAccountBalanceRest.class);
        resources.add(supplierAccountBalanceRest.class);
        resources.add(contractorAccountBalanceRest.class);
        resources.add(IgmaRest.class);
        resources.add(OrdersController.class);
//        resources.add(AdditionsController.class);
        resources.add(DeliveryController.class);
        resources.add(RestaurantCategoryScreenController.class);
//        resources.add(RestaurantItemController.class);
        resources.add(RestaurantMainScreenController.class);
        resources.add(CollectingController.class);
        resources.add(DistributionController.class);
        resources.add(CartController.class);
        resources.add(AuthController.class);
        resources.add(InvPurchaseInvoiceDetailRest.class);
        resources.add(InvTransferDetailRest.class);
        resources.add(ProWorkOrderDetailRest.class);
        resources.add(CustomersController.class);
        resources.add(InvInventoryRest.class);
        resources.add(GlBankController.class);
        resources.add(CashAccountItemsRest.class);
        return resources;
    }

}
