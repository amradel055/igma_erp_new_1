/*
 * To change this license header, choose License Detailers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.api.dto.GeneralDataMobileAPI;
import com.isag.api.dto.ProWorkOrderDetailAPI;
import com.isag.core.GenericDAO;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvItemDTO;
import com.isag.dto.SymbolDTO;
import com.isag.entity.InvItem;
import com.isag.entity.IsagUser;
import com.isag.entity.ProWorkOrderDetail1;
import com.isag.entity.Symbol;
import com.isag.entity.ProWorkOrderDetailRecipe;
import com.isag.entity.ProWorkOrderHead;
import com.isag.views.ItemsBarcodesDetailsView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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
public class ProWorkOrderDetailServiceImpl implements ProWorkOrderDetailService {

    @EJB
    private GenericDAO dao;
    @EJB
    private ProWorkOrderDetaailRecipeService proWorkOrderDetaailRecipeService;
    @EJB
    GenericService genericService;
    @EJB
    InvPurchaseInvoiceDetailsService invPurchaseInvoiceDetailsService;
    @EJB
    QuantityItemsStoreByDateService quantityItemsStoreByDateService;

    private ProWorkOrderDetail1 mapToEntity(InvDetailDTO dTO, IsagUser isagUser) {

        ProWorkOrderDetail1 entity = new ProWorkOrderDetail1();
        entity.setId(dTO.getId());
        entity.setQuantity(dTO.getQuantity());
        entity.setSerial(dTO.getSerial());
        entity.setScrewing(dTO.getScrewing());

        if (dTO.getItemsBarcodesDetail() != null) {
            InvItem invItem = new InvItem();
            invItem.setId(dTO.getItemsBarcodesDetail().getItemId());
            entity.setItemId(invItem);

            entity.setItemCode(dTO.getItemsBarcodesDetail().getBarcode());
        }

        if (dTO.getUnitId().getId() != null) {
            Symbol symbol = new Symbol();
            symbol.setId(dTO.getUnitId().getId());
            entity.setSymbolId(symbol);

        }

        if (dTO.getInvInvoiceId() != null) {
            ProWorkOrderHead proWorkOrderHead = new ProWorkOrderHead();
            proWorkOrderHead.setId(dTO.getInvInvoiceId());
            entity.setProWorkOrderHeadId(proWorkOrderHead);
        }

        if (dTO.getId() == null) {
            entity.setCreatedBy(isagUser);
            entity.setCreationDate(new Date());
        } else {
            IsagUser isagUser1 = new IsagUser();
            isagUser1.setId(dTO.getCreatedBy());
            entity.setCreatedBy(isagUser1);
            entity.setDeletedBy(dTO.getDeletedBy() != null ? isagUser1 : null);
            entity.setCreationDate(dTO.getCreatedDate());
            entity.setId(dTO.getId());
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser1);
            entity.setDeletionDate(dTO.getDeletedDate() != null ? new Date() : null);
        }
        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());
        return entity;
    }
    
    
        private ProWorkOrderDetail1 mapToEntityABi(ProWorkOrderDetailAPI dTO, Integer headId , IsagUser isagUser) {

        ProWorkOrderDetail1 entity = new ProWorkOrderDetail1();
        entity.setId(dTO.getId());
        entity.setQuantity(dTO.getQyantity());
//        entity.setSerial(dTO.getSerial());
        entity.setScrewing(dTO.getScrewing());

        if (dTO.getItemId()!= null) {
            InvItem invItem = new InvItem();
            invItem.setId(dTO.getItemId());
            entity.setItemId(invItem);

            entity.setItemCode(dTO.getCode());

        }

        if (dTO.getUnitId() != null) {
            Symbol symbol = new Symbol();
            symbol.setId(dTO.getUnitId());
            entity.setSymbolId(symbol);

        }

        if (headId != null) {
            ProWorkOrderHead proWorkOrderHead = new ProWorkOrderHead();
            proWorkOrderHead.setId(headId);
            entity.setProWorkOrderHeadId(proWorkOrderHead);
        }

        if (dTO.getId() == null) {
            entity.setCreatedBy(isagUser);
            entity.setCreationDate(new Date());
        } else {
            IsagUser isagUser1 = new IsagUser();
            entity.setCreatedBy(isagUser1);
            entity.setId(dTO.getId());
            entity.setModificationDate(new Date());
            entity.setModifiedBy(isagUser1);
        }
        entity.setBranchId(isagUser.getBranchId());
        entity.setCompanyId(isagUser.getCompanyId());
        return entity;
    }

    private InvDetailDTO mapToDTO(ProWorkOrderDetail1 entity, Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap) {
        InvDetailDTO dto = new InvDetailDTO();
//        dto.setId(entity.getId());
//        dto.setIndex(entity.getId());

//        InvItemDTO invItemDTO = new InvItemDTO();
//        invItemDTO.setId(entity.getItemId().getId());
//        dto.setItemId(invItemDTO);
//        SymbolDTO symbolDTO = new SymbolDTO();
//        symbolDTO.setId(entity.getSymbolId().getId());
//        dto.setUnitId(symbolDTO);
        if (entity.getProWorkOrderHeadId() != null) {
            dto.setInvInvoiceId(entity.getProWorkOrderHeadId().getId());
        }

        dto.setId(entity.getId());
        dto.setIndex(entity.getId());
        dto.setQuantity(entity.getQuantity());
        dto.setScrewing(entity.getScrewing());
        dto.setQuantityOfUnit(entity.getQuantity());
        dto.setSerial(entity.getSerial());
        InvItemDTO invItemDTO = new InvItemDTO();
        invItemDTO.setId(entity.getItemId().getId());
        dto.setItemId(invItemDTO);
        dto.setItemCode(entity.getItemCode());
        SymbolDTO symbolDTO = new SymbolDTO();
        symbolDTO.setId(entity.getSymbolId().getId());
        dto.setUnitId(symbolDTO);

        if (entity.getItemId() != null && entity.getItemCode() != null && !entity.getItemCode().isEmpty()) {
            ItemsBarcodesDetailsView barcodesDetailsView = itemsBarcodeMap.get(entity.getItemCode());
            dto.setItemsBarcodesDetail(barcodesDetailsView);
            dto.setItemsBarcodesDetailTrans(dto.getItemsBarcodesDetail());
            dto.setItemName(dto.getItemsBarcodesDetail() != null ? dto.getItemsBarcodesDetail().getName() : "");
            dto.setItemCode(dto.getItemsBarcodesDetail() != null ? dto.getItemsBarcodesDetail().getBarcode() : null);
            dto.setScrewing(entity.getScrewing());
        }

        if (entity.getSymbolId() != null) {
            SymbolDTO unitDTO = new SymbolDTO();
            unitDTO.setId(entity.getSymbolId().getId());
            unitDTO.setName(entity.getSymbolId().getName());
            unitDTO.setSerial(entity.getSymbolId().getSerial());
            dto.setUnitName(entity.getSymbolId().getName());
            dto.setUnitId(unitDTO);
        }

        dto.setDeletedDate(entity.getDeletionDate());
        dto.setDeletedBy(entity.getDeletedBy() != null ? entity.getDeletedBy().getId() : null);
        dto.setBranchId(entity.getBranchId() != null ? entity.getBranchId().getId() : null);
        dto.setCreatedBy(entity.getCreatedBy() != null ? entity.getCreatedBy().getId() : null);
        dto.setCreatedDate(entity.getCreationDate());
        dto.setCompanyId(entity.getCompanyId().getId() != null ? entity.getCompanyId().getId() : null);
        dto.setCreatedByName(entity.getCreatedBy() != null ? entity.getCreatedBy().getName() : null);
        dto.setSerial(entity.getSerial());

        return dto;
    }

    private List<InvDetailDTO> returnListDTO(List<ProWorkOrderDetail1> list, Integer branchId) {
        List<InvDetailDTO> invDetailDTOs = new ArrayList<>();
        Map<String, ItemsBarcodesDetailsView> itemsBarcodeMap = new HashMap<>();
        List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewList = invPurchaseInvoiceDetailsService.findItemBarcodeDetails(list, branchId);

        for (ItemsBarcodesDetailsView itemsBarcodesDetailsView : itemsBarcodesDetailsViewList) {
            itemsBarcodeMap.put(itemsBarcodesDetailsView.getBarcode(), itemsBarcodesDetailsView);
        }
        for (ProWorkOrderDetail1 entity : list) {
            invDetailDTOs.add(mapToDTO(entity, itemsBarcodeMap));
        }
        return invDetailDTOs;
    }

    @Override
    public void SaveDetaiL(List<InvDetailDTO> invDetailDTOs, IsagUser isagUser) {
        for (InvDetailDTO invDetailDTO : invDetailDTOs) {
            ProWorkOrderDetail1 workOrderDetail = mapToEntity(invDetailDTO, isagUser);
            dao.updateEntity(workOrderDetail);
            proWorkOrderDetaailRecipeService.Save(invDetailDTO.getInvDetailRecipeDTOList(), isagUser);
        }

    }

    private String checkValidate(List<InvDetailDTO> invDetailDetailListDTO, Integer inventoryId, Boolean sellBuy) {
        StringBuilder error = new StringBuilder();
        for (InvDetailDTO detailDTOResipe : invDetailDetailListDTO) {
            BigDecimal quantity = new BigDecimal((quantityItemsStoreByDateService.getQuantatyItemByinventory(inventoryId, detailDTOResipe.getItemsBarcodesDetail().getItemId().toString(), sellBuy, null)).setScale(3, BigDecimal.ROUND_UP).stripTrailingZeros().toPlainString());
            if (quantity.compareTo(detailDTOResipe.getQuantity().multiply(detailDTOResipe.getScrewing())) == -1) {
                error.append(" \n ").append("كميه الصنف").append(detailDTOResipe.getItemsBarcodesDetail().getBarcode()).append(" > ").append(detailDTOResipe.getItemsBarcodesDetail().getName()).append(" > ").append(" غير متاحه بالمخزن");
            }
        }
        return error.toString();
    }

    public void saveai() {
        InvDetailDTO invDetailDTO = new InvDetailDTO();
    }

    @Override
    public InvDetailDTO SaveDetaiL(InvDetailDTO invDetailDTO, List<InvDetailDTO> invDetailDetailListDTO, Date date, Integer inventoryId, Boolean sellBuy, IsagUser isagUser) {
        List<InvDetailDTO> invDetailDetailListDTONew = new ArrayList<>();
        String error = checkValidate(invDetailDetailListDTO, inventoryId, sellBuy);
        if (error != null && !error.isEmpty()) {
            invDetailDTO.setMsg(error.toString());
            return invDetailDTO;
        } else {
            ProWorkOrderDetail1 workOrderDetail = mapToEntity(invDetailDTO, isagUser);
            Integer serial = genericService.getMaxGenericSerialForDetail(ProWorkOrderDetail1.class, "proWorkOrderHeadId", invDetailDTO.getInvInvoiceId());
            workOrderDetail.setSerial(serial);
            workOrderDetail = dao.updateEntity(workOrderDetail);
            invDetailDTO.setId(workOrderDetail.getId());
            invDetailDTO.setSerial(workOrderDetail.getSerial());
            BigDecimal value = BigDecimal.ZERO;
            for (InvDetailDTO detailDTOResipe : invDetailDetailListDTO) {
                detailDTOResipe.setInvInvoiceId(workOrderDetail.getId());
                detailDTOResipe = proWorkOrderDetaailRecipeService.saveDetaiLDetail(detailDTOResipe, date, inventoryId, sellBuy, true, isagUser);
//                if (detailDTOResipe.getMsg() != null && !detailDTOResipe.getMsg().isEmpty()) {
//                    invDetailDTO.setMsg(detailDTOResipe.getMsg());
//                    dao.rollbackQuery();
//                    return invDetailDTO;
//                }
                value = value.add(detailDTOResipe.getCostAvarage().multiply(detailDTOResipe.getScrewing().multiply(detailDTOResipe.getQuantity().multiply(invDetailDTO.getScrewing().setScale(5, RoundingMode.FLOOR))).setScale(5, RoundingMode.FLOOR)).setScale(2, RoundingMode.FLOOR));
                invDetailDetailListDTONew.add(detailDTOResipe);
            }
            BigDecimal net = value;
            value = value.divide(invDetailDTO.getQuantity(), 3, RoundingMode.FLOOR);
            invDetailDTO.setInvDetailRecipeDTOList(invDetailDetailListDTONew);
            invDetailDTO.setCost(value);
            invDetailDTO.setNet(net);
            workOrderDetail.setCost(value);
            BigDecimal quantityItemsStoreByDate = quantityItemsStoreByDateService.getQuantatyItemByinventory(null,
                    workOrderDetail.getItemId().getId().toString(), sellBuy, date);
            invDetailDTO.setCostAvarage(invPurchaseInvoiceDetailsService.updateCostAvarage(invDetailDTO, quantityItemsStoreByDate));
            workOrderDetail.setCostAvarage(invDetailDTO.getCostAvarage());
            dao.updateEntity(workOrderDetail);
        }
        return invDetailDTO;
    }

//    @Override
//    public void deleteNew(Integer id, IsagUser isagUser) {
//        ProWorkOrderDetail1 workOrderDetail = new ProWorkOrderDetail1();
//        workOrderDetail.setId(id);
//        proWorkOrderDetaailRecipeService.delete(id, isagUser);
//        ProWorkOrderDetail1 proWorkOrderDetail = dao.findEntityById(ProWorkOrderDetail1.class, id);
//        proWorkOrderDetail.setDeletedBy(isagUser);
//        proWorkOrderDetail.setDeletionDate(new Date());
//        dao.updateEntity(proWorkOrderDetail);
////        dao.deleteEntity(id);
////        dao.deleteEntity(workOrderDetail);
//    }
    @Override
    public void delete(Integer id, IsagUser isagUser) {
        ProWorkOrderDetail1 proWorkOrderDetail = new ProWorkOrderDetail1();
        proWorkOrderDetail.setId(id);
//        proWorkOrderDetail.setDeletedBy(isagUser);
//        proWorkOrderDetail.setDeletionDate(new Date());
//        dao.updateEntity(proWorkOrderDetail);

        Map<String, Object> params = new HashMap<>();
        params.put("proWorkOrderDetailId", id);
        List<ProWorkOrderDetailRecipe> details = dao.findListByQuery("SELECT e FROM ProWorkOrderDetailRecipe e WHERE e.proWorkOrderDetailId.id = :proWorkOrderDetailId AND e.deletedBy IS NULL", params);
        for (ProWorkOrderDetailRecipe detailRecipe : details) {
            proWorkOrderDetaailRecipeService.delete(detailRecipe.getId(), isagUser);
        }
        dao.deleteEntity(proWorkOrderDetail);
    }

    @Override
    public void deleteByHeaderId(Integer id) {
        Map<String, Object> params = new HashMap();
        params.put("id", id);
        dao.executeDeleteQuery("delete from ProWorkOrderDetail1 d WHERE d.proWorkOrderHeadId.id=" + id);

    }

    @Override
    public List<InvDetailDTO> getproWorkOrderDetailDTOList(Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<ProWorkOrderDetail1> details = dao.findListByQuery("SELECT e FROM ProWorkOrderDetail1 e WHERE e.branchId.id = :branchId  AND e.deletedBy IS NULL ", params);
        List<InvDetailDTO> detailsdto = returnListDTO(details, branchId);
        return detailsdto;
    }

    @Override
    public List<InvDetailDTO> getproWorkOrderDetailDTOListByHeadId(Integer headId, Integer branchId) {
        Map<String, Object> params = new HashMap<>();
        params.put("headId", headId);
        List<ProWorkOrderDetail1> details = dao.findListByQuery("SELECT e FROM ProWorkOrderDetail1 e WHERE e.proWorkOrderHeadId.id = :headId ", params);
        List<InvDetailDTO> detailsdto = returnListDTO(details, branchId);
        return detailsdto;
    }

    @Override
    public List<GeneralDataMobileAPI> FindProWorkOrderDetailDTOListByCost(Integer branchId, Date dateFrom, Date dateTo) {
        List<GeneralDataMobileAPI> generalDataMobileAPIList = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("select sum(ifnull(cost * quantity,0)) from pro_work_order_detail pwod \n"
                + "left join  pro_work_order_head pwo on pwo.id = pwod.pro_work_order_id\n"
                + "where pwo.branch_id = " + branchId);
        if (dateFrom != null) {
            String dateFrom1 = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(dateFrom);
            sql.append(" and pwo.date >= '").append(dateFrom1).append("' ");
        }
        if (dateTo != null) {
            String dateTo1 = new SimpleDateFormat("yyyy-MM-dd  23:59:59").format(dateTo);
            sql.append(" and pwo.date <= '").append(dateTo1).append("'");
        }

        List<BigDecimal> res = dao.executeNativeQuery(sql.toString());
        GeneralDataMobileAPI generalDataMobileAPI = new GeneralDataMobileAPI();
        generalDataMobileAPI.setCost(res.get(0));
        generalDataMobileAPIList.add(generalDataMobileAPI);
        return generalDataMobileAPIList;
    }

    @Override
    public List<GeneralDataMobileAPI> FindProWorkOrderDetailDTOListByCostGroupInventory(Integer branchId, Date dateFrom,
            Date dateTo
    ) {
        List<GeneralDataMobileAPI> generalDataMobileAPIList = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("select sum(ifnull(cost,0)) , ii.name  from pro_work_order_detail pwod \n"
                + "left join  pro_work_order_head pwo on pwo.id = pwod.pro_work_order_id\n"
                + "left join inv_inventory ii on ii.id = pwo.inventory_id\n"
                + "where pwo.branch_id =" + branchId);
        if (dateFrom != null) {
            String dateFrom1 = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(dateFrom);
            sql.append(" and pwo.date >= '").append(dateFrom1).append("' ");
        }
        if (dateTo != null) {
            String dateTo1 = new SimpleDateFormat("yyyy-MM-dd  23:59:59").format(dateTo);
            sql.append(" and pwo.date <= '").append(dateTo1).append("'");
        }
        sql.append(" group by pwo.inventory_id");

        List<Object[]> res = dao.executeNativeQuery(sql.toString());
        Iterator it = res.iterator();
        while (it.hasNext()) {
            Object[] line = (Object[]) it.next();
            GeneralDataMobileAPI generalDataMobileAPI = new GeneralDataMobileAPI();
            generalDataMobileAPI.setCost((BigDecimal) line[0]);
            generalDataMobileAPI.setName((String) line[1]);
            generalDataMobileAPIList.add(generalDataMobileAPI);
        }
        return generalDataMobileAPIList;
    }

    @Override
    public List<GeneralDataMobileAPI> FindProWorkOrderDetailDTOListByCostAndInventoryId(Integer branchId, Date dateFrom, Date dateTo, Integer inventoryId) {
        List<GeneralDataMobileAPI> generalDataMobileAPIList = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("select sum(ifnull(cost,0)) , pwo.date , pwo.id from pro_work_order_detail pwod \n"
                + "left join  pro_work_order_head pwo on pwo.id = pwod.pro_work_order_id\n"
                + "where pwo.branch_id = " + branchId + " and pwo.inventory_id = " + inventoryId);
        if (dateFrom != null) {
            String dateFrom1 = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(dateFrom);
            sql.append(" and pwo.date >= '").append(dateFrom1).append("' ");
        }
        if (dateTo != null) {
            String dateTo1 = new SimpleDateFormat("yyyy-MM-dd  23:59:59").format(dateTo);
            sql.append(" and pwo.date <= '").append(dateTo1).append("'");
        }
        sql.append(" group by pwo.id");

        List<Object[]> res = dao.executeNativeQuery(sql.toString());
        Iterator it = res.iterator();
        while (it.hasNext()) {
            Object[] line = (Object[]) it.next();
            GeneralDataMobileAPI generalDataMobileAPI = new GeneralDataMobileAPI();
            generalDataMobileAPI.setCost((BigDecimal) line[0]);
            generalDataMobileAPI.setDate((Date) line[1]);
            generalDataMobileAPI.setId((Integer) line[2]);
            generalDataMobileAPIList.add(generalDataMobileAPI);
        }
        return generalDataMobileAPIList;
    }

    @Override
    public List<ProWorkOrderDetail1> findAllProWorkOrderDetail1(Integer branchId) {
        Map<String, Object> paramse = new HashMap<>();
        paramse.put("branchId", branchId);
        String builder_Zero = "UPDATE  ProWorkOrderDetailRecipe p set p.costAvarage = (select i.costAverage from InvItem i where i.id = p.itemId.id) WHERE p.id > 0 and p.branchId.id = :branchId";
        dao.executeUpdateQuery(builder_Zero, paramse);

        Map<String, Object> params = new HashMap<>();
        params.put("branchId", branchId);
        List<ProWorkOrderDetail1> details = dao.findListByQuery(" SELECT e FROM ProWorkOrderDetail1 e WHERE e.branchId.id = :branchId ", params);
        return details;
    }

    @Override
    public void recalcCostAvarage(ProWorkOrderDetail1 proWorkOrderDetail1) {
        Map<String, Object> params2 = new HashMap<>();
        params2.put("proWorkOrderDetailId", proWorkOrderDetail1.getId());
        List<ProWorkOrderDetailRecipe> proWorkOrderDetailRecipes = dao.findListByQuery("SELECT e FROM ProWorkOrderDetailRecipe e WHERE e.proWorkOrderDetailId.id = :proWorkOrderDetailId AND e.deletedBy IS NULL", params2);
        BigDecimal value = BigDecimal.ZERO;
        for (ProWorkOrderDetailRecipe detailRecipe : proWorkOrderDetailRecipes) {
            if (detailRecipe.getItemId().getCostAverage() == null || detailRecipe.getItemId().getCostAverage().compareTo(BigDecimal.ZERO) == 0) {
                System.out.println("ItemId -> " + detailRecipe.getItemId().getId());
            }
            value = value.add(detailRecipe.getCostAvarage().multiply(detailRecipe.getQuantity().multiply(detailRecipe.getScrewing())));
//            detailRecipe.setCostAvarage(detailRecipe.getItemId().getCostAverage());
//            dao.updateEntity(detailRecipe);
        }
        proWorkOrderDetail1.setCostAvarage(value);
        proWorkOrderDetail1.setCost(value);
        dao.updateEntity(proWorkOrderDetail1);
    }
    
       @Override
    public void SaveDetaiLABI(ProWorkOrderDetailAPI proWorkOrderDetailAPI, Integer headId , IsagUser isagUser) {
//        for (InvDetailDTO invDetailDTO : invDetailDTOs) {
        if (proWorkOrderDetailAPI != null && headId != null ) {
            ProWorkOrderDetail1 workOrderDetail = mapToEntityABi(proWorkOrderDetailAPI,headId , isagUser);
              workOrderDetail =   dao.updateEntity(workOrderDetail);
            proWorkOrderDetaailRecipeService.SaveRecipeApi(proWorkOrderDetailAPI.getProWorkOrderDetailRecipeAPIList(), workOrderDetail.getId(), isagUser);
//        }

        }

    }

}
