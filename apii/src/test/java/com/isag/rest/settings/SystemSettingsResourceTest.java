///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
// */
//package com.isag.rest.settings;
//
//import javax.ws.rs.core.Response;
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.AfterAll;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//
///**
// *
// * @author hr
// */
//public class SystemSettingsResourceTest {
//    
//    public SystemSettingsResourceTest() {
//    }
//
//    @org.junit.jupiter.api.BeforeAll
//    public static void setUpClass() throws Exception {
//    }
//
//    @org.junit.jupiter.api.AfterAll
//    public static void tearDownClass() throws Exception {
//    }
//
//    @org.junit.jupiter.api.BeforeEach
//    public void setUp() throws Exception {
//    }
//
//    @org.junit.jupiter.api.AfterEach
//    public void tearDown() throws Exception {
//    }
//    
//    @BeforeAll
//    public static void setUpClass() {
//    }
//    
//    @AfterAll
//    public static void tearDownClass() {
//    }
//    
//    @BeforeEach
//    public void setUp() {
//    }
//    
//    @AfterEach
//    public void tearDown() {
//    }
//
//    /**
//     * Test of getAccountsSettings method, of class SystemSettingsResource.
//     */
//    @org.junit.jupiter.api.Test
//    public void testGetAccountsSettings() {
//        System.out.println("getAccountsSettings");
//        Integer companyId = null;
//        SystemSettingsResource instance = new SystemSettingsResource();
//        Response expResult = null;
//        Response result = instance.getAccountsSettings(companyId);
//        assertEquals(expResult, result);
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }
//
//    /**
//     * Test of updateAccountsSettings method, of class SystemSettingsResource.
//     */
//    @org.junit.jupiter.api.Test
//    public void testUpdateAccountsSettings() {
//        System.out.println("updateAccountsSettings");
//        SystemSettingsResource.AccountsSettingsRequest request = null;
//        SystemSettingsResource instance = new SystemSettingsResource();
//        Response expResult = null;
//        Response result = instance.updateAccountsSettings(request);
//        assertEquals(expResult, result);
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }
//
//    /**
//     * Test of getAdminUnits method, of class SystemSettingsResource.
//     */
//    @org.junit.jupiter.api.Test
//    public void testGetAdminUnits() {
//        System.out.println("getAdminUnits");
//        Integer companyId = null;
//        SystemSettingsResource instance = new SystemSettingsResource();
//        Response expResult = null;
//        Response result = instance.getAdminUnits(companyId);
//        assertEquals(expResult, result);
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }
//
//    /**
//     * Test of getAdminUnit method, of class SystemSettingsResource.
//     */
//    @org.junit.jupiter.api.Test
//    public void testGetAdminUnit() {
//        System.out.println("getAdminUnit");
//        Integer id = null;
//        SystemSettingsResource instance = new SystemSettingsResource();
//        Response expResult = null;
//        Response result = instance.getAdminUnit(id);
//        assertEquals(expResult, result);
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }
//
//    /**
//     * Test of saveAdminUnit method, of class SystemSettingsResource.
//     */
//    @org.junit.jupiter.api.Test
//    public void testSaveAdminUnit() {
//        System.out.println("saveAdminUnit");
//        SystemSettingsResource.AdminUnitRequest request = null;
//        SystemSettingsResource instance = new SystemSettingsResource();
//        Response expResult = null;
//        Response result = instance.saveAdminUnit(request);
//        assertEquals(expResult, result);
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }
//
//    /**
//     * Test of deleteAdminUnit method, of class SystemSettingsResource.
//     */
//    @org.junit.jupiter.api.Test
//    public void testDeleteAdminUnit() {
//        System.out.println("deleteAdminUnit");
//        Integer id = null;
//        SystemSettingsResource instance = new SystemSettingsResource();
//        Response expResult = null;
//        Response result = instance.deleteAdminUnit(id);
//        assertEquals(expResult, result);
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }
//
//    /**
//     * Test of getCostCenters method, of class SystemSettingsResource.
//     */
//    @org.junit.jupiter.api.Test
//    public void testGetCostCenters() {
//        System.out.println("getCostCenters");
//        Integer companyId = null;
//        SystemSettingsResource instance = new SystemSettingsResource();
//        Response expResult = null;
//        Response result = instance.getCostCenters(companyId);
//        assertEquals(expResult, result);
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }
//
//    /**
//     * Test of getCostCenter method, of class SystemSettingsResource.
//     */
//    @org.junit.jupiter.api.Test
//    public void testGetCostCenter() {
//        System.out.println("getCostCenter");
//        Integer id = null;
//        SystemSettingsResource instance = new SystemSettingsResource();
//        Response expResult = null;
//        Response result = instance.getCostCenter(id);
//        assertEquals(expResult, result);
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }
//
//    /**
//     * Test of saveCostCenter method, of class SystemSettingsResource.
//     */
//    @org.junit.jupiter.api.Test
//    public void testSaveCostCenter() {
//        System.out.println("saveCostCenter");
//        SystemSettingsResource.CostCenterRequest request = null;
//        SystemSettingsResource instance = new SystemSettingsResource();
//        Response expResult = null;
//        Response result = instance.saveCostCenter(request);
//        assertEquals(expResult, result);
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }
//
//    /**
//     * Test of deleteCostCenter method, of class SystemSettingsResource.
//     */
//    @org.junit.jupiter.api.Test
//    public void testDeleteCostCenter() {
//        System.out.println("deleteCostCenter");
//        Integer id = null;
//        SystemSettingsResource instance = new SystemSettingsResource();
//        Response expResult = null;
//        Response result = instance.deleteCostCenter(id);
//        assertEquals(expResult, result);
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }
//    
//}
