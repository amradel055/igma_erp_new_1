package com.isag.businessservice;

import com.isag.dto.CompanyCreationRequest;
import com.isag.dto.CompanyCreationResponse;

import java.util.HashMap;
import java.util.Map;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.Transactional;
import java.math.BigInteger;

/**
 * Service for creating a complete company setup with all required data
 */
@Stateless
public class CompanyCreationService {

    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Creates a new company with complete setup including:
     * - Company and Branch
     * - Admin User and Role with Privileges
     * - GL Year, Accounts, Bank
     * - Main Inventory
     * - Currency and Symbols
     * - Default Items, Delegators, Organization Sites
     *
     * @param request Company creation request parameters
     * @return CompanyCreationResponse with all created entity IDs
     */
    @Transactional
    public CompanyCreationResponse createCompany(CompanyCreationRequest request) {
        try {
            Map<String, Integer> ids = new HashMap<>();

            // 1. Create Company
            Integer companyId = createCompanyRecord(request);
            ids.put("companyId", companyId);

            // 2. Create Accounts System Settings
            createAccountsSystemSettings(companyId, request.getCreatedBy());

            // 3. Create Company Languages
            createCompanyLanguages(companyId, request.getCreatedBy());

            // 4. Copy Data Dictionary
            copyDataDictionary(companyId, request.getCreatedBy());

            // 5. Create Branch
            Integer branchId = createBranch(companyId, request.getBranchName(), request.getCreatedBy());
            ids.put("branchId", branchId);

            // 6. Create Inventory Setup
            createInventorySetup(companyId, branchId, request.getCreatedBy());

            // 7. Create Symbols (Units of Measure)
            createSymbols(companyId, request.getCreatedBy());

            // 8. Create Main Currency
            Integer currencyId = createCurrency(companyId, request.getCreatedBy());
            ids.put("currencyId", currencyId);

            // 9. Create GL Year
            Integer glYearId = createGlYear(companyId, branchId, request.getCreatedBy());
            ids.put("glYearId", glYearId);

            // 10. Create Main Inventory
            Integer inventoryId = createMainInventory(companyId, branchId, request.getCreatedBy());
            ids.put("inventoryId", inventoryId);

            // 11. Create Main Bank
            Integer bankId = createMainBank(branchId, request.getCreatedBy());
            ids.put("bankId", bankId);

            // 12. Create GL Account Structure
            createGlAccountStructure(companyId, branchId, request.getCreatedBy());

            // 13. Create Admin Role
            Integer roleId = createAdminRole(companyId, request.getCreatedBy());
            ids.put("roleId", roleId);

            // 14. Assign Screens to Admin Role
            assignScreensToRole(roleId, request.getCreatedBy());

            // 15. Create Admin User
            Integer userId = createAdminUser(companyId, branchId, request, roleId);
            ids.put("userId", userId);

            // 16. Link User with Role
            linkUserWithRole(companyId, userId, roleId, request.getCreatedBy());

            // 17-19. Link User with Year, Inventory, Bank
            linkUserWithYear(userId, glYearId, request.getCreatedBy());
            linkUserWithInventory(userId, inventoryId, request.getCreatedBy());
            linkUserWithBank(userId, bankId, request.getCreatedBy());

            // 20. Create Global Item
            Integer globalItemId = createGlobalItem(companyId, branchId, inventoryId, request.getCreatedBy());
            ids.put("globalItemId", globalItemId);

            // 21-22. Create Delegators
            Integer purchaseDelegatorId = createDelegator(companyId, branchId, "مندوب المشتريات العام", "DEL-PUR-001", 1, request.getCreatedBy());
            Integer salesDelegatorId = createDelegator(companyId, branchId, "مندوب المبيعات العام", "DEL-SAL-001", 2, request.getCreatedBy());
            ids.put("purchaseDelegatorId", purchaseDelegatorId);
            ids.put("salesDelegatorId", salesDelegatorId);

            // 23-24. Create Organization Sites
            Integer cashClientId = createOrganizationSite(companyId, branchId, "عميل نقدي", "CLI-CASH-001", 1, request.getCreatedBy());
            Integer cashSupplierId = createOrganizationSite(companyId, branchId, "مورد نقدي", "SUP-CASH-001", 2, request.getCreatedBy());
            ids.put("cashClientId", cashClientId);
            ids.put("cashSupplierId", cashSupplierId);

            // Build response
            CompanyCreationResponse response = new CompanyCreationResponse();
            response.setSuccess(true);
            response.setMessage("Company created successfully");
            response.setCompanyId(ids.get("companyId"));
            response.setBranchId(ids.get("branchId"));
            response.setGlYearId(ids.get("glYearId"));
            response.setInventoryId(ids.get("inventoryId"));
            response.setBankId(ids.get("bankId"));
            response.setCurrencyId(ids.get("currencyId"));
            response.setRoleId(ids.get("roleId"));
            response.setUserId(ids.get("userId"));
            response.setGlobalItemId(ids.get("globalItemId"));
            response.setPurchaseDelegatorId(ids.get("purchaseDelegatorId"));
            response.setSalesDelegatorId(ids.get("salesDelegatorId"));
            response.setCashClientId(ids.get("cashClientId"));
            response.setCashSupplierId(ids.get("cashSupplierId"));
            response.setUsername(request.getAdminUsername());

            return response;

        } catch (Exception e) {
            CompanyCreationResponse errorResponse = new CompanyCreationResponse();
            errorResponse.setSuccess(false);
            errorResponse.setMessage("Failed to create company: " + e.getMessage());
            throw new RuntimeException("Failed to create company", e);
        }
    }

    private Integer createCompanyRecord(CompanyCreationRequest request) {
        String sql = "INSERT INTO isag.isag_company (name, created_by, creation_date, modified_by, modification_date, " +
                "code, core_business, responsible, phone, fax, address, image, name_en, address_en) " +
                "VALUES (?1, ?2, NOW(), ?3, NOW(), ?4, ?5, '', '', '', '', '', ?6, '')";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, request.getCompanyName());
        query.setParameter(2, request.getCreatedBy());
        query.setParameter(3, request.getCreatedBy());
        query.setParameter(4, request.getCompanyCode());
        query.setParameter(5, request.getCompanyName());
        query.setParameter(6, request.getCompanyNameEn());
        query.executeUpdate();

        return getLastInsertId();
    }

    private void createAccountsSystemSettings(Integer companyId, Integer createdBy) {
        String sql = "INSERT INTO isag.accounts_system_settings (journals_serial, journals_daily_balanced, journals_edit, " +
                "account_statement_appearance, company_id, created_by, creation_date, Allow_subsequent_cache_administration, " +
                "work_with_accounts, note_sreceivables_type, account_printing, settlementdeed_printing, bank_serial) " +
                "VALUES ('SEQUENCE_GENERAL', 'CHECK_WEIGHT_JOURNAL', 'ALL_USERS', 'APPEARANCE_BEFOR_REVISION', ?1, ?2, NOW(), " +
                "'ALLOW_AFTER_DATE', 'NOT_ALLOW_ACCOUNT', 'ALLOW_DETAIL', 'HORIZONTAL', 'NOT_ALLOW_COPY', 'NOT_ALLOW_SERIAL')";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, companyId);
        query.setParameter(2, createdBy);
        query.executeUpdate();
    }

    private void createCompanyLanguages(Integer companyId, Integer createdBy) {
        String sql = "INSERT INTO isag.company_language (company_id, created_by, creation_date, symbol) VALUES (?1, ?2, NOW(), ?3)";

        Query query1 = entityManager.createNativeQuery(sql);
        query1.setParameter(1, companyId);
        query1.setParameter(2, createdBy);
        query1.setParameter(3, 26);
        query1.executeUpdate();

        Query query2 = entityManager.createNativeQuery(sql);
        query2.setParameter(1, companyId);
        query2.setParameter(2, createdBy);
        query2.setParameter(3, 27);
        query2.executeUpdate();
    }

    private void copyDataDictionary(Integer companyId, Integer createdBy) {
        String sql = "INSERT INTO isag.data_dictionary (creation_date, property_key, company_id, created_by, property_value, lang) " +
                "SELECT NOW(), property_key, ?1, ?2, property_value, lang FROM isag.data_dictionary WHERE company_id IS NULL";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, companyId);
        query.setParameter(2, createdBy);
        query.executeUpdate();
    }

    private Integer createBranch(Integer companyId, String branchName, Integer createdBy) {
        String sql = "INSERT INTO isag.branch (nameAr, nameEn, address1, address2, address3, phone, mobile, fax, email, " +
                "created_by, creation_date, modified_by, modification_date, company_id, serial, tax_code, company_activity) " +
                "VALUES (?1, ?2, '', '', '', '', '', '', '', ?3, NOW(), ?4, NOW(), ?5, 1, '', 'RetailSale')";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, branchName);
        query.setParameter(2, branchName);
        query.setParameter(3, createdBy);
        query.setParameter(4, createdBy);
        query.setParameter(5, companyId);
        query.executeUpdate();

        return getLastInsertId();
    }

    private void createInventorySetup(Integer companyId, Integer branchId, Integer createdBy) {
        String sql = "INSERT INTO isag.inventory_setup (company_id, negative_sell, sell_buy, inv_system, sell_allow, transfer, " +
                "created_by, creation_date, branch_id, item_coding, default_sales_tax, tax_value, shop_link, api_shop_user_name, " +
                "api_shop_password, profit_value, recipe_for_end) " +
                "VALUES (?1, 1, 0, 1, 0, 1, ?2, NOW(), ?3, 0, 0, 0, '', '', '', 0.000, 0)";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, companyId);
        query.setParameter(2, createdBy);
        query.setParameter(3, branchId);
        query.executeUpdate();
    }

    private void createSymbols(Integer companyId, Integer createdBy) {
        String sql = "INSERT INTO isag.symbol (company_id, name, serial, created_by, creation_date, general_symbol_id) VALUES (?1, ?2, ?3, ?4, NOW(), ?5)";

        Query query1 = entityManager.createNativeQuery(sql);
        query1.setParameter(1, companyId);
        query1.setParameter(2, "عام");
        query1.setParameter(3, 1);
        query1.setParameter(4, createdBy);
        query1.setParameter(5, 26);
        query1.executeUpdate();

        Query query2 = entityManager.createNativeQuery(sql);
        query2.setParameter(1, companyId);
        query2.setParameter(2, "قطعة");
        query2.setParameter(3, 2);
        query2.setParameter(4, createdBy);
        query2.setParameter(5, 3);
        query2.executeUpdate();

        Query query3 = entityManager.createNativeQuery(sql);
        query3.setParameter(1, companyId);
        query3.setParameter(2, "كيلو جرام");
        query3.setParameter(3, 3);
        query3.setParameter(4, createdBy);
        query3.setParameter(5, 3);
        query3.executeUpdate();
    }

    private Integer createCurrency(Integer companyId, Integer createdBy) {
        String sql = "INSERT INTO isag.currency (company_id, name, code, serial, created_by, creation_date, modified_by, modification_date) " +
                "VALUES (?1, 'ريال سعودي', 'SAR', 1, ?2, NOW(), ?3, NOW())";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, companyId);
        query.setParameter(2, createdBy);
        query.setParameter(3, createdBy);
        query.executeUpdate();

        return getLastInsertId();
    }

    private Integer createGlYear(Integer companyId, Integer branchId, Integer createdBy) {
        String sql = "INSERT INTO isag.gl_year (branch_id, name, year, date_from, date_to, openning, is_default, " +
                "created_by, creation_date, modified_by, modification_date, company_id) " +
                "VALUES (?1, CONCAT('السنة المالية ', YEAR(NOW())), YEAR(NOW()), DATE(NOW()), DATE_ADD(DATE(NOW()), INTERVAL 365 DAY), " +
                "0, 1, ?2, NOW(), ?3, NOW(), ?4)";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, branchId);
        query.setParameter(2, createdBy);
        query.setParameter(3, createdBy);
        query.setParameter(4, companyId);
        query.executeUpdate();

        return getLastInsertId();
    }

    private Integer createMainInventory(Integer companyId, Integer branchId, Integer createdBy) {
        String sql = "INSERT INTO isag.inv_inventory (company_id, branch_id, name, code, type_item, " +
                "created_by, creation_date, modified_by, modification_date) " +
                "VALUES (?1, ?2, 'المخزن الرئيسي', 'INV001', 'main', ?3, NOW(), ?4, NOW())";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, companyId);
        query.setParameter(2, branchId);
        query.setParameter(3, createdBy);
        query.setParameter(4, createdBy);
        query.executeUpdate();

        return getLastInsertId();
    }

    private Integer createMainBank(Integer branchId, Integer createdBy) {
        String sql = "INSERT INTO isag.gl_bank (branch_id, name, code, type, created_by, creation_date, modified_by, modification_date) " +
                "VALUES (?1, 'الخزينة الرئيسية', 'BNK001', 1, ?2, NOW(), ?3, NOW())";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, branchId);
        query.setParameter(2, createdBy);
        query.setParameter(3, createdBy);
        query.executeUpdate();

        return getLastInsertId();
    }

    private void createGlAccountStructure(Integer companyId, Integer branchId, Integer createdBy) {
        // Assets
        Integer assetsId = createGlAccount(companyId, branchId, 1, "الأصول", 1, 1, null, "ASSETS", createdBy);
        Integer currentAssetsId = createGlAccount(companyId, branchId, 11, "الأصول المتداولة", 2, 1, assetsId, "ASSETS", createdBy);
        createGlAccount(companyId, branchId, 111, "النقدية والبنوك", 3, 1, currentAssetsId, "ASSETS", createdBy);
        createGlAccount(companyId, branchId, 112, "العملاء", 3, 1, currentAssetsId, "ASSETS", createdBy);
        createGlAccount(companyId, branchId, 113, "المخزون", 3, 1, currentAssetsId, "ASSETS", createdBy);

        // Liabilities
        Integer liabilitiesId = createGlAccount(companyId, branchId, 2, "الخصوم", 1, 2, null, "LIABILITIES", createdBy);
        Integer currentLiabilitiesId = createGlAccount(companyId, branchId, 21, "الخصوم المتداولة", 2, 2, liabilitiesId, "LIABILITIES", createdBy);
        createGlAccount(companyId, branchId, 211, "الموردون", 3, 2, currentLiabilitiesId, "LIABILITIES", createdBy);

        // Equity
        Integer equityId = createGlAccount(companyId, branchId, 3, "حقوق الملكية", 1, 3, null, "EQUITY", createdBy);
        createGlAccount(companyId, branchId, 31, "رأس المال", 2, 3, equityId, "EQUITY", createdBy);

        // Revenue
        Integer revenueId = createGlAccount(companyId, branchId, 4, "الإيرادات", 1, 4, null, "REVENUE", createdBy);
        createGlAccount(companyId, branchId, 41, "إيرادات المبيعات", 2, 4, revenueId, "REVENUE", createdBy);

        // Expenses
        Integer expensesId = createGlAccount(companyId, branchId, 5, "المصروفات", 1, 5, null, "EXPENSES", createdBy);
        createGlAccount(companyId, branchId, 51, "تكلفة البضاعة المباعة", 2, 5, expensesId, "EXPENSES", createdBy);
        createGlAccount(companyId, branchId, 52, "المصروفات الإدارية", 2, 5, expensesId, "EXPENSES", createdBy);
    }

    private Integer createGlAccount(Integer companyId, Integer branchId, Integer accNumber, String name,
                                      Integer levelAcc, Integer type, Integer parentAcc, String accGroup, Integer createdBy) {
        String sql = "INSERT INTO isag.gl_account (company_id, branch_id, acc_number, name, level_acc, type, parent_acc, acc_group, status, created_by, creation_date) " +
                "VALUES (?1, ?2, ?3, ?4, ?5, ?6, ?7, ?8, 1, ?9, NOW())";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, companyId);
        query.setParameter(2, branchId);
        query.setParameter(3, accNumber);
        query.setParameter(4, name);
        query.setParameter(5, levelAcc);
        query.setParameter(6, type);
        query.setParameter(7, parentAcc);
        query.setParameter(8, accGroup);
        query.setParameter(9, createdBy);
        query.executeUpdate();

        return getLastInsertId();
    }

    private Integer createAdminRole(Integer companyId, Integer createdBy) {
        String sql = "INSERT INTO isag.isag_role (company_id, name, created_by, creation_date, modified_by, modification_date) " +
                "VALUES (?1, 'مدير النظام', ?2, NOW(), ?3, NOW())";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, companyId);
        query.setParameter(2, createdBy);
        query.setParameter(3, createdBy);
        query.executeUpdate();

        return getLastInsertId();
    }

    private void assignScreensToRole(Integer roleId, Integer createdBy) {
        String sql = "INSERT INTO isag.isag_privilege (role_id, screen_id, view_priv, add_priv, edit_priv, delete_priv, created_by, creation_date) " +
                "SELECT ?1, id, 1, 1, 1, 1, ?2, NOW() FROM isag.isag_screen WHERE name != 'company' OR name IS NULL";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, roleId);
        query.setParameter(2, createdBy);
        query.executeUpdate();
    }

    private Integer createAdminUser(Integer companyId, Integer branchId, CompanyCreationRequest request, Integer roleId) {
        String sql = "INSERT INTO isag.isag_user (company_id, branch_id, user_code, password, name, active, master, " +
                "created_by, creation_date, modified_by, modification_date) " +
                "VALUES (?1, ?2, ?3, ?4, ?5, 1, 1, ?6, NOW(), ?7, NOW())";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, companyId);
        query.setParameter(2, branchId);
        query.setParameter(3, request.getAdminUsername());
        query.setParameter(4, request.getAdminPassword());
        query.setParameter(5, request.getAdminName());
        query.setParameter(6, request.getCreatedBy());
        query.setParameter(7, request.getCreatedBy());
        query.executeUpdate();

        return getLastInsertId();
    }

    private void linkUserWithRole(Integer companyId, Integer userId, Integer roleId, Integer createdBy) {
        String sql = "INSERT INTO isag.isag_user_role (user_id, role_id, created_by, creation_date, company_id) VALUES (?1, ?2, ?3, NOW(), ?4)";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, userId);
        query.setParameter(2, roleId);
        query.setParameter(3, createdBy);
        query.setParameter(4, companyId);
        query.executeUpdate();
    }

    private void linkUserWithYear(Integer userId, Integer glYearId, Integer createdBy) {
        String sql = "INSERT INTO isag.isag_user_year (user_id, year_id, created_by, creation_date) VALUES (?1, ?2, ?3, NOW())";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, userId);
        query.setParameter(2, glYearId);
        query.setParameter(3, createdBy);
        query.executeUpdate();
    }

    private void linkUserWithInventory(Integer userId, Integer inventoryId, Integer createdBy) {
        String sql = "INSERT INTO isag.isag_user_inventory (user_id, inv_inventory_id, created_by, creation_date) VALUES (?1, ?2, ?3, NOW())";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, userId);
        query.setParameter(2, inventoryId);
        query.setParameter(3, createdBy);
        query.executeUpdate();
    }

    private void linkUserWithBank(Integer userId, Integer bankId, Integer createdBy) {
        String sql = "INSERT INTO isag.isag_user_bank (user_id, bank_id, created_by, creation_date) VALUES (?1, ?2, ?3, NOW())";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, userId);
        query.setParameter(2, bankId);
        query.setParameter(3, createdBy);
        query.executeUpdate();
    }

    private Integer createGlobalItem(Integer companyId, Integer branchId, Integer inventoryId, Integer createdBy) {
        // Get default symbol ID
        Query symbolQuery = entityManager.createNativeQuery(
                "SELECT id FROM isag.symbol WHERE company_id = ?1 AND general_symbol_id = 3 LIMIT 1");
        symbolQuery.setParameter(1, companyId);
        Integer symbolId = ((BigInteger) symbolQuery.getSingleResult()).intValue();

        String sql = "INSERT INTO isag.inv_item (company_id, branch_id, inv_inventory_id, name, nameen, code, unit_id, " +
                "sell_price, minimum, maximum, active, created_by, creation_date, modified_by, modification_date) " +
                "VALUES (?1, ?2, ?3, 'صنف عام', 'Global Item', 'ITEM001', ?4, 0.00, 0, 999999, 1, ?5, NOW(), ?6, NOW())";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, companyId);
        query.setParameter(2, branchId);
        query.setParameter(3, inventoryId);
        query.setParameter(4, symbolId);
        query.setParameter(5, createdBy);
        query.setParameter(6, createdBy);
        query.executeUpdate();

        return getLastInsertId();
    }

    private Integer createDelegator(Integer companyId, Integer branchId, String name, String code, Integer type, Integer createdBy) {
        String sql = "INSERT INTO isag.inv_delegator (company_id, branch_id, name, code, mobile, type, " +
                "created_by, creation_date, modified_by, modification_date) " +
                "VALUES (?1, ?2, ?3, ?4, '', ?5, ?6, NOW(), ?7, NOW())";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, companyId);
        query.setParameter(2, branchId);
        query.setParameter(3, name);
        query.setParameter(4, code);
        query.setParameter(5, type);
        query.setParameter(6, createdBy);
        query.setParameter(7, createdBy);
        query.executeUpdate();

        return getLastInsertId();
    }

    private Integer createOrganizationSite(Integer companyId, Integer branchId, String name, String code, Integer type, Integer createdBy) {
        String sql = "INSERT INTO isag.inv_organization_site (company_id, branch_id, name, code, type, tax_number, " +
                "phone, mobile, fax, email, address, active, created_by, creation_date, modified_by, modification_date) " +
                "VALUES (?1, ?2, ?3, ?4, ?5, '', '', '', '', '', '', 1, ?6, NOW(), ?7, NOW())";

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter(1, companyId);
        query.setParameter(2, branchId);
        query.setParameter(3, name);
        query.setParameter(4, code);
        query.setParameter(5, type);
        query.setParameter(6, createdBy);
        query.setParameter(7, createdBy);
        query.executeUpdate();

        return getLastInsertId();
    }

    private Integer getLastInsertId() {
        Query query = entityManager.createNativeQuery("SELECT LAST_INSERT_ID()");
        return ((BigInteger) query.getSingleResult()).intValue();
    }

    /**
     * Deletes a company and all related data
     * WARNING: This permanently deletes ALL data for the specified company
     * This action CANNOT be undone!
     *
     * @param companyId The ID of the company to delete
     * @return Map containing deletion status and counts
     */
    @Transactional
    public Map<String, Object> deleteCompany(Integer companyId) {
        Map<String, Object> result = new HashMap<>();

        try {
            // Store original foreign key check setting
            Query getFkCheckQuery = entityManager.createNativeQuery("SELECT @@FOREIGN_KEY_CHECKS");
            Object originalFkCheck = getFkCheckQuery.getSingleResult();

            // Disable foreign key checks
            entityManager.createNativeQuery("SET FOREIGN_KEY_CHECKS = 0").executeUpdate();

            // 1. Delete User-Related Links
            int userRoles = entityManager.createNativeQuery(
                "DELETE FROM isag_user_role WHERE user_id IN (SELECT id FROM isag_user WHERE company_id = ?1)")
                .setParameter(1, companyId).executeUpdate();

            int userYears = entityManager.createNativeQuery(
                "DELETE FROM isag_user_year WHERE user_id IN (SELECT id FROM isag_user WHERE company_id = ?1)")
                .setParameter(1, companyId).executeUpdate();

            int userInventories = entityManager.createNativeQuery(
                "DELETE FROM isag_user_inventory WHERE user_id IN (SELECT id FROM isag_user WHERE company_id = ?1)")
                .setParameter(1, companyId).executeUpdate();

            int userBanks = entityManager.createNativeQuery(
                "DELETE FROM isag_user_bank WHERE user_id IN (SELECT id FROM isag_user WHERE company_id = ?1)")
                .setParameter(1, companyId).executeUpdate();

            // 2. Delete Users
            int users = entityManager.createNativeQuery(
                "DELETE FROM isag_user WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 3. Delete Role Permissions
            int privileges = entityManager.createNativeQuery(
                "DELETE FROM isag_privilege WHERE role_id IN (SELECT id FROM isag_role WHERE company_id = ?1)")
                .setParameter(1, companyId).executeUpdate();

            // 4. Delete Roles
            int roles = entityManager.createNativeQuery(
                "DELETE FROM isag_role WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 5. Delete Transaction Data
            entityManager.createNativeQuery("DELETE FROM inv_purchase_invoice_detail WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_purchase_invoice WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_transfer_detail WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_transfer WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_reservation_detail WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_reservation WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_return_purchase_detail WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_return_purchase WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_purchase_order_detail WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_purchase_order WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_qotation_detail WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_qotation WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_addingorder_detail WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_addingorder WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_strip_detail WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_strip WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_update_detail WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_update WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM general_journal_details WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM general_journal WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM gl_bank_transaction_detail WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM gl_bank_transaction WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 6. Delete Inventory Items and Barcodes
            int barcodes = entityManager.createNativeQuery("DELETE FROM inv_barcode WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            int items = entityManager.createNativeQuery("DELETE FROM inv_item WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 7. Delete Opening Balance Items
            entityManager.createNativeQuery("DELETE FROM inv_openning_balance_item_detail WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();
            entityManager.createNativeQuery("DELETE FROM inv_openning_balance_item WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 8. Delete Organization Sites
            int orgSites = entityManager.createNativeQuery("DELETE FROM inv_organization_site WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 9. Delete Delegators
            int delegators = entityManager.createNativeQuery("DELETE FROM inv_delegator WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 10. Delete Inventory Groups
            int invGroups = entityManager.createNativeQuery("DELETE FROM inv_group WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 11. Delete Inventories
            int inventories = entityManager.createNativeQuery("DELETE FROM inv_inventory WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 12. Delete Banks
            int banks = entityManager.createNativeQuery(
                "DELETE FROM gl_bank WHERE branch_id IN (SELECT id FROM branch WHERE company_id = ?1)")
                .setParameter(1, companyId).executeUpdate();

            // 13. Delete GL Accounts
            int glAccounts = entityManager.createNativeQuery("DELETE FROM gl_account WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 14. Delete GL Years
            int glYears = entityManager.createNativeQuery(
                "DELETE FROM gl_year WHERE branch_id IN (SELECT id FROM branch WHERE company_id = ?1)")
                .setParameter(1, companyId).executeUpdate();

            // 15. Delete Currencies
            int currencies = entityManager.createNativeQuery("DELETE FROM currency WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 16. Delete Symbols
            int symbols = entityManager.createNativeQuery("DELETE FROM symbol WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 17. Delete Inventory Setup
            entityManager.createNativeQuery("DELETE FROM inventory_setup WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 18. Delete Branches
            int branches = entityManager.createNativeQuery("DELETE FROM branch WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 19. Delete Data Dictionary
            entityManager.createNativeQuery("DELETE FROM data_dictionary WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 20. Delete Company Languages
            entityManager.createNativeQuery("DELETE FROM company_language WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 21. Delete Accounts System Settings
            entityManager.createNativeQuery("DELETE FROM accounts_system_settings WHERE company_id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // 22. Finally, Delete the Company
            int company = entityManager.createNativeQuery("DELETE FROM isag_company WHERE id = ?1")
                .setParameter(1, companyId).executeUpdate();

            // Re-enable foreign key checks
            entityManager.createNativeQuery("SET FOREIGN_KEY_CHECKS = " + originalFkCheck).executeUpdate();

            // Build result
            result.put("success", true);
            result.put("message", "Company deleted successfully");
            result.put("companyId", companyId);

            // Build deletedCounts map
            Map<String, Integer> deletedCounts = new HashMap<>();
            deletedCounts.put("company", company);
            deletedCounts.put("branches", branches);
            deletedCounts.put("users", users);
            deletedCounts.put("roles", roles);
            deletedCounts.put("glAccounts", glAccounts);
            deletedCounts.put("banks", banks);
            deletedCounts.put("inventories", inventories);
            deletedCounts.put("items", items);
            deletedCounts.put("orgSites", orgSites);
            deletedCounts.put("delegators", delegators);
            result.put("deletedCounts", deletedCounts);

        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "Failed to delete company: " + e.getMessage());
            result.put("companyId", companyId);
            throw new RuntimeException("Failed to delete company: " + e.getMessage(), e);
        }

        return result;
    }
}
