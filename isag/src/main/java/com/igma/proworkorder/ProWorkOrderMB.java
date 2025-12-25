/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.igma.proworkorder;

import com.isag.businessservice.InvGlobalService;
import com.isag.businessservice.InvInventoryService;
import com.isag.businessservice.InventorySetupService;
import com.isag.businessservice.ProWorkOrderDetaailRecipeService;
import com.isag.businessservice.ProWorkOrderDetailService;
import com.isag.businessservice.ProWorkOrderHeadService;
import com.isag.businessservice.RecipeService;
import com.isag.bussinessservice.global.AutoCompleteService;
import com.isag.converter.ItemsBarcodesDetailsViewConverter;
import com.isag.define.CompanyActivityClassEnum;
import com.isag.define.ScreenNameClassEnum;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvInventoryDTO;
import com.isag.dto.proWorkOrderHeadDTO;
import com.isag.isag.BaseFormBean;
import com.isag.views.ItemsBarcodesDetailsView;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import org.primefaces.context.RequestContext;

/**
 *
 * @author hq004
 */
@Named(value = "proWorkOrderMB")
@ViewScoped
public class ProWorkOrderMB extends BaseFormBean {

    @EJB
    ProWorkOrderHeadService proWorkOrderHeadService;
    @EJB
    ProWorkOrderDetailService proWorkOrderDetailService;
    @EJB
    ProWorkOrderDetaailRecipeService ProWorkOrderDetaailRecipeService;
    @EJB
    RecipeService recipeService;
    @EJB
    private AutoCompleteService autoCompleteService;
    @EJB
    InvGlobalService invGlobalService;
    @EJB
    InventorySetupService inventorySetupService;
    @EJB
    InvInventoryService invInventoryService;

    private ItemsBarcodesDetailsViewConverter itemsBarcodesDetailsViewConverter;

    private List<InvDetailDTO> invDetailDTOList;
    private List<InvDetailDTO> invDetailResDTOList;
    private InvDetailDTO invDetailDTOSelection;
    private InvDetailDTO invDetailDTOSelectionRecipe;
    private proWorkOrderHeadDTO workOrderHeadDTO;
    private String itemName;
    private List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewListForSearch;
    private ItemsBarcodesDetailsViewConverter itemsBarcodesDetailsViewConverterForSearch;
    private ItemsBarcodesDetailsView itemsBarcodesDetailsViewListForSearchSelected;
    private List<InvInventoryDTO> invInventoryDTOList;

    public void reset() {

        setWorkOrderHeadDTO(new proWorkOrderHeadDTO());
    }

    public void findAllItemsBarcodesDetailsViewBranchId() {
        setItemsBarcodesDetailsViewListForSearch(autoCompleteService.findAllItemsBarcodesDetailsViewBranchId(getUserData().getUserBranch().getId(), getItemName()));
        setItemsBarcodesDetailsViewConverterForSearch(getItemsBarcodesDetailsViewConverterForSearch());
    }

    public void putItemsBarcodesDetailsViewBranchId() {
        if (getItemsBarcodesDetailsViewListForSearchSelected() != null) {
            getInvDetailDTOSelection().setItemsBarcodesDetail(getItemsBarcodesDetailsViewListForSearchSelected());
//           getInvDetailDTOList();
            validateItems(getInvDetailDTOSelection());
            for (InvDetailDTO invDetailDTO : getInvDetailDTOList()) {
                if (invDetailDTO.getItemsBarcodesDetail() == null && invDetailDTO.getItemsBarcodesDetailTrans() != null) {
                    invDetailDTO.setItemsBarcodesDetail(invDetailDTO.getItemsBarcodesDetailTrans());
                } else if (invDetailDTO.getItemsBarcodesDetail() != null && invDetailDTO.getItemsBarcodesDetailTrans() == null) {
                    invDetailDTO.setItemsBarcodesDetailTrans(invDetailDTO.getItemsBarcodesDetail());
                }
            }
        }
    }

    public ProWorkOrderMB() {

    }

    @PostConstruct
    @Override
    public void init() {
        load();
        getWorkOrderHeadDTO().setScreenName(ScreenNameClassEnum.PROWORKORDER);
        getWorkOrderHeadDTO().setCompanyActivity(CompanyActivityClassEnum.RetailSale);
        getWorkOrderHeadDTO().setInventorySetupDTO(inventorySetupService.getInventoryByBranchIdDTO(getUserData().getUserBranch().getId()));
    }

    public List<ItemsBarcodesDetailsView> completeItemsBarcodesDetailsView(String query) {
        List<ItemsBarcodesDetailsView> autoCompleteInvItem = null;
        if (query.trim().isEmpty()) {
            RequestContext context = RequestContext.getCurrentInstance();
            context.execute("PF('dlg4').show();");
        } else {
            autoCompleteInvItem = autoCompleteService.autoCompleteItemsBarcodesDetailsViewBranchId(getUserData().getUserBranch().getId(), query, getWorkOrderHeadDTO().getInventoryId());

            setItemsBarcodesDetailsViewConverter(new ItemsBarcodesDetailsViewConverter(autoCompleteInvItem));
        }
        return autoCompleteInvItem;
    }

    public Boolean validateItems(InvDetailDTO invPurchaseInvoiceDetailsValidate) {
        try {
            checkDetailData();
            if (checkdetail(invPurchaseInvoiceDetailsValidate)) {
                invPurchaseInvoiceDetailsValidate.setMsg(null);
                invPurchaseInvoiceDetailsValidate = invGlobalService.validateItems(invPurchaseInvoiceDetailsValidate,
                        getWorkOrderHeadDTO().getInventoryId(),
                        getWorkOrderHeadDTO().getScreenName(), getWorkOrderHeadDTO().getInventorySetupDTO().getSellBuy(),
                        getWorkOrderHeadDTO().getInventorySetupDTO().getNegativeSell(), false, getWorkOrderHeadDTO().getCompanyActivity(),BigDecimal.ONE);

                fillDetailResipe(invPurchaseInvoiceDetailsValidate);
                afterValidation(invPurchaseInvoiceDetailsValidate);
                setInvDetailDTOSelection(invPurchaseInvoiceDetailsValidate);
//                here
                changeFocus("form:invPurchaseInvoiceDetailsTable:" + (getInvDetailDTOList().size() - 1) + ":QuantityT");

            }
        } catch (Exception e) {
            saveError(e, "InvPurchaseInvoiceFormMB", "validateItems");
            return null;
        }
        return true;
    }

    public void fillDetailResipe(InvDetailDTO invPurchaseInvoiceDetailsValidate) {
        fillResipe(invPurchaseInvoiceDetailsValidate);

    }

    public void fillDetailResipe() {
        if (getInvDetailDTOSelection() != null) {
            fillResipe(getInvDetailDTOSelection());
        }
    }

    public void fillResipe(InvDetailDTO invPurchaseInvoiceDetailsValidate) {
        if (invPurchaseInvoiceDetailsValidate != null) {
            setInvDetailResDTOList(new ArrayList<>());
            invPurchaseInvoiceDetailsValidate.setInvDetailRecipeDTOList(recipeService.getRecibeDtoListByItem(getUserData().getUserBranch().getId(), invPurchaseInvoiceDetailsValidate.getItemsBarcodesDetail().getItemId()));

            for (InvDetailDTO detailDTO : invPurchaseInvoiceDetailsValidate.getInvDetailRecipeDTOList()) {
                detailDTO.setId(null);
                detailDTO.setIndex(getIndex());
                detailDTO.setQuantity(detailDTO.getQuantityOfUnit().multiply(getInvDetailDTOSelection().getQuantity()));
                getInvDetailResDTOList().add(detailDTO);
            }
        }
    }

    public void fillResipeBySelectDetail() {
        if (getInvDetailDTOSelection() != null && getInvDetailDTOSelection().getId() != null) {
            setInvDetailResDTOList(new ArrayList<>());
            getInvDetailDTOSelection().setInvDetailRecipeDTOList(ProWorkOrderDetaailRecipeService.getProWorkOrderDetailRecipeDtoListByproWorkOrderDetailId(getInvDetailDTOSelection().getId(), getUserData().getUserBranch().getId()));

            for (InvDetailDTO detailDTO : getInvDetailDTOSelection().getInvDetailRecipeDTOList()) {
//                detailDTO.setId(null);
                detailDTO.setIndex(getIndex());
//                detailDTO.setQuantity(detailDTO.getQuantityOfUnit().multiply(getInvDetailDTOSelection().getQuantity()));
                getInvDetailResDTOList().add(detailDTO);
            }
        }
    }

    public void calcDetailResipe(InvDetailDTO invPurchaseInvoiceDetailsValidate) {
        checkDetailDataRecipe();
        for (InvDetailDTO detailDTO : getInvDetailResDTOList()) {
            detailDTO.setQuantity(detailDTO.getQuantityOfUnit().multiply(getInvDetailDTOSelection().getQuantity()));
        }

    }

    public Boolean validateItems2(InvDetailDTO invPurchaseInvoiceDetailsValidate) {
        try {
            checkDetailData();
            checkDetailDataRecipe();
            if (checkdetail(invPurchaseInvoiceDetailsValidate)) {
                invPurchaseInvoiceDetailsValidate.setMsg(null);
                invPurchaseInvoiceDetailsValidate = invGlobalService.validateItems(invPurchaseInvoiceDetailsValidate,
                        getWorkOrderHeadDTO().getInventoryId(),
                        getWorkOrderHeadDTO().getScreenName(), getWorkOrderHeadDTO().getInventorySetupDTO().getSellBuy(),
                        getWorkOrderHeadDTO().getInventorySetupDTO().getNegativeSell(), false, getWorkOrderHeadDTO().getCompanyActivity(),BigDecimal.ONE);
                afterValidation(invPurchaseInvoiceDetailsValidate);

                changeFocus("form:recibeDetail2:" + (getInvDetailDTOSelection().getInvDetailRecipeDTOList().size() - 1) + ":numberRecipe");

            }
        } catch (Exception e) {
            saveError(e, "InvPurchaseInvoiceFormMB", "validateItems");
            return null;
        }
        return true;
    }

    public void addInvDetail() {
        try {
            if (getWorkOrderHeadDTO() != null && getWorkOrderHeadDTO().getId() != null) {
                checkDetailData();
                getInvDetailDTOSelection().setMsg(null);
                addDetail();
                errorMsg(getInvDetailDTOSelection().getMsg());
            } else {
                errorMsg("يجب حفظ المستند أولا");
            }
        } catch (Exception e) {
            saveError(e, "InvPurchaseInvoiceFormMB", "addInvPurchaseInvoiceDetail");
        }
    }

    public void addInvDetailRecipe() {
        try {
            checkDetailDataRecipe();
            getInvDetailDTOSelectionRecipe().setMsg(null);
            addDetailRecipe();
            errorMsg(getInvDetailDTOSelectionRecipe().getMsg());
        } catch (Exception e) {
            saveError(e, "InvPurchaseInvoiceFormMB", "addInvPurchaseInvoiceDetail");
        }
    }

    public void deleteInvDetail(InvDetailDTO invPurchaseInvoiceDetailsValidate) {
        try {
            checkDetailData();
            if (invPurchaseInvoiceDetailsValidate.getId() != null) {
                getInvDetailDTOList().add(invPurchaseInvoiceDetailsValidate);
            }
            getInvDetailDTOList().remove(invPurchaseInvoiceDetailsValidate);
        } catch (Exception e) {
            saveError(e, "InvPurchaseInvoiceFormMB", "deleteInvPurchaseInvoiceDetail");
        }
    }

    public void deleteinvDetailDtoDetilRecipe() {
        if (invDetailDTOSelectionRecipe != null && invDetailDTOSelectionRecipe.getId() != null) {
            ProWorkOrderDetaailRecipeService.delete(getInvDetailDTOSelectionRecipe().getId(), getUserData().getUser());
        }
        invDetailDTOSelectionRecipe.getInvDetailRecipeDTOList().remove(getInvDetailDTOSelectionRecipe());

    }

    private void afterValidation(InvDetailDTO invPurchaseInvoiceDetailsValidate) {
        replacedetail(invPurchaseInvoiceDetailsValidate);
        errorMsg(invPurchaseInvoiceDetailsValidate.getMsg());
    }

    private void replacedetail(InvDetailDTO invPurchaseInvoiceDetailsValidate) {
        for (InvDetailDTO detailDTO : invDetailDTOList) {
            if (detailDTO.getIndex().equals(invPurchaseInvoiceDetailsValidate.getIndex())) {
                int itemIndex = getInvDetailDTOList().indexOf(detailDTO);
                if (itemIndex != -1) {
                    getInvDetailDTOList().set(itemIndex, invPurchaseInvoiceDetailsValidate);
                }
            }
        }

    }

    private void replacedetailDetail(InvDetailDTO invPurchaseInvoiceDetailsValidate) {
        for (InvDetailDTO detailDTO : getInvDetailResDTOList()) {
            if (detailDTO.getIndex().equals(invPurchaseInvoiceDetailsValidate.getIndex())) {
                int itemIndex = getInvDetailResDTOList().indexOf(detailDTO);
                if (itemIndex != -1) {
                    getInvDetailResDTOList().set(itemIndex, invPurchaseInvoiceDetailsValidate);
                }
            }
        }

    }

    public void checkDetailData() {
        for (InvDetailDTO detailDTO : getInvDetailDTOList()) {
            if (detailDTO.getItemsBarcodesDetail() == null && detailDTO.getItemsBarcodesDetailTrans() != null) {
                detailDTO.setItemsBarcodesDetail(detailDTO.getItemsBarcodesDetailTrans());
            }
        }
    }

    public void checkDetailDataRecipe() {
        for (InvDetailDTO detailDTO : getInvDetailResDTOList()) {
            if (detailDTO.getItemsBarcodesDetailTrans() != null && detailDTO.getItemsBarcodesDetail() == null) {
                detailDTO.setItemsBarcodesDetail(detailDTO.getItemsBarcodesDetailTrans());
            }
        }
    }

    public void hishisSelectionRecipe(InvDetailDTO invPurchaseInvoiceDetailsValidate) {
        checkDetailDataRecipe();
        setInvDetailDTOSelectionRecipe(invPurchaseInvoiceDetailsValidate);
    }

    public void hishisSelectionDetail(InvDetailDTO invPurchaseInvoiceDetailsValidate) {
        setInvDetailDTOSelection(invPurchaseInvoiceDetailsValidate);
    }

    private Boolean checkdetail(InvDetailDTO invPurchaseInvoiceDetailsValidate) {
        if (invPurchaseInvoiceDetailsValidate.getItemsBarcodesDetail() != null
                && !invPurchaseInvoiceDetailsValidate.getItemsBarcodesDetail().getBarcode().isEmpty()) {
            if (getWorkOrderHeadDTO().getScreenName() != null && !getWorkOrderHeadDTO().getScreenName().equals(ScreenNameClassEnum.PROWORKORDER)) {
                for (InvDetailDTO detailDTO : getInvDetailDTOList()) {
                    if (detailDTO.getItemsBarcodesDetail() != null && detailDTO.getItemsBarcodesDetail().getBarcode().equals(invPurchaseInvoiceDetailsValidate.getItemsBarcodesDetail().getBarcode()) && !detailDTO.getIndex().equals(invPurchaseInvoiceDetailsValidate.getIndex())) {
                        invPurchaseInvoiceDetailsValidate.setItemsBarcodesDetail(null);
                        replacedetail(invPurchaseInvoiceDetailsValidate);
                        errorMessage("تم ادخال الصنف من قبل");
                        return false;
                    }
                }
            }
            for (InvDetailDTO detailDTO : getInvDetailDTOList()) {
                if (detailDTO.getItemsBarcodesDetail() != null && detailDTO.getItemsBarcodesDetail().equals(invPurchaseInvoiceDetailsValidate.getItemsBarcodesDetail()) && !detailDTO.getIndex().equals(invPurchaseInvoiceDetailsValidate.getIndex())) {
                    invPurchaseInvoiceDetailsValidate.setItemsBarcodesDetail(null);
                    replacedetail(invPurchaseInvoiceDetailsValidate);
                    errorMessage("برجاء الحفظ أولا قبل ادخال الصنف المحذوف مرة أخري");
                    return false;
                }
            }
            return true;
        } else {
            errorMessage("برجاء اختيار الصنف أولا");
            return false;
        }
    }

    public void addDetail() {
        try {
            InvDetailDTO orderDetailDTO = new InvDetailDTO();
            if (invDetailDTOSelection != null) {
                for (InvDetailDTO dto : invDetailDTOList) {
                    dto.setMarkEdit(Boolean.FALSE);
                }
                orderDetailDTO.setMarkEdit(Boolean.TRUE);
                orderDetailDTO.setIndex(getIndex());
                orderDetailDTO.setInvInvoiceId(getWorkOrderHeadDTO().getId());
                invDetailDTOSelection = orderDetailDTO;
                setInvDetailResDTOList(new ArrayList<>());
                invDetailDTOList.add(orderDetailDTO);
            }
        } catch (Exception e) {
            saveError(e, "ProWorkOrderMB", "add");
        }
    }

    public void addDetailRecipe() {
        try {
            InvDetailDTO orderDetailDTO = new InvDetailDTO();
            if (invDetailDTOSelectionRecipe != null) {
                for (InvDetailDTO dto : invDetailDTOSelectionRecipe.getInvDetailRecipeDTOList()) {
                    dto.setMarkEdit(Boolean.FALSE);
                }
                orderDetailDTO.setMarkEdit(Boolean.TRUE);
                orderDetailDTO.setIndex(getIndex());
                orderDetailDTO.setInvInvoiceId(getInvDetailDTOSelection().getId());
                invDetailDTOSelectionRecipe = orderDetailDTO;
                getInvDetailResDTOList().add(orderDetailDTO);
            }
        } catch (Exception e) {
            saveError(e, "ProWorkOrderMB", "add");
        }
    }

    public void addProWorkOrderDetail() {
        try {
            InvDetailDTO invDetailDTO = new InvDetailDTO();
            for (InvDetailDTO dto : invDetailDTOList) {
                dto.setMarkEdit(Boolean.FALSE);
            }
            invDetailDTO.setMarkEdit(Boolean.TRUE);
            invDetailDTOList.add(0, invDetailDTO);

        } catch (Exception e) {
            saveError(e, "ProWorkOrderMB", "add");
        }
    }

    /**
     * @return the workOrderHeadDTO
     */
    public proWorkOrderHeadDTO getWorkOrderHeadDTO() {
        if (workOrderHeadDTO == null) {
            workOrderHeadDTO = new proWorkOrderHeadDTO();
            workOrderHeadDTO.setDate(new Date());
        }
        return workOrderHeadDTO;
    }

    /**
     * @param workOrderHeadDTO the workOrderHeadDTO to set
     */
    public void setWorkOrderHeadDTO(proWorkOrderHeadDTO workOrderHeadDTO) {
        this.workOrderHeadDTO = workOrderHeadDTO;
    }

    /**
     * @return the itemsBarcodesDetailsViewConverter
     */
    public ItemsBarcodesDetailsViewConverter getItemsBarcodesDetailsViewConverter() {
        return itemsBarcodesDetailsViewConverter;
    }

    /**
     * @param itemsBarcodesDetailsViewConverter the
     * itemsBarcodesDetailsViewConverter to set
     */
    public void setItemsBarcodesDetailsViewConverter(ItemsBarcodesDetailsViewConverter itemsBarcodesDetailsViewConverter) {
        this.itemsBarcodesDetailsViewConverter = itemsBarcodesDetailsViewConverter;
    }

    /**
     * @return the invDetailDTOList
     */
    public List<InvDetailDTO> getInvDetailDTOList() {
        if (invDetailDTOList == null) {
            invDetailDTOList = new ArrayList<>();
        }
        return invDetailDTOList;
    }

    /**
     * @param invDetailDTOList the invDetailDTOList to set
     */
    public void setInvDetailDTOList(List<InvDetailDTO> invDetailDTOList) {
        this.invDetailDTOList = invDetailDTOList;
    }

    /**
     * @return the invDetailDTOSelection
     */
    public InvDetailDTO getInvDetailDTOSelection() {
        if (invDetailDTOSelection == null) {
            setInvDetailDTOSelection(new InvDetailDTO());
        }

        return invDetailDTOSelection;
    }

    /**
     * @param invDetailDTOSelection the invDetailDTOSelection to set
     */
    public void setInvDetailDTOSelection(InvDetailDTO invDetailDTOSelection) {
        this.invDetailDTOSelection = invDetailDTOSelection;
    }

    @Override
    public String save() {
        if (getWorkOrderHeadDTO().getInventoryId() != null) {
            proWorkOrderHeadService.SaveHeadAndDetail(getWorkOrderHeadDTO(), getInvDetailDTOList(), getUserData().getUser());
            savedMeesage(getUserDDs().get("SAVED"));
        } else {
            savedMeesage(getUserDDs().get("ERROR"));
        }
        return "";
    }

    public String saveHead() {
        if (getWorkOrderHeadDTO() != null) {
            setWorkOrderHeadDTO(proWorkOrderHeadService.save(getWorkOrderHeadDTO(), getUserData().getUser()));
            savedMeesage(getUserDDs().get("SAVED"));
        }
        return "";
    }

    public void saveDetail() {
        checkDetailData();
        checkDetailDataRecipe();
        if (getInvDetailDTOSelection() != null && getInvDetailDTOSelection().getItemsBarcodesDetail() != null) {
            setInvDetailDTOSelection(proWorkOrderDetailService.SaveDetaiL(getInvDetailDTOSelection(), getInvDetailResDTOList(), getWorkOrderHeadDTO().getDate(), getWorkOrderHeadDTO().getInventoryId(), getWorkOrderHeadDTO().getInventorySetupDTO().getSellBuy(), getUserData().getUser()));
            if (getInvDetailDTOSelection() != null && getInvDetailDTOSelection().getMsg() != null && !getInvDetailDTOSelection().getMsg().isEmpty()) {
                errorMsg(getInvDetailDTOSelection().getMsg());
            } else {
                replacedetail(getInvDetailDTOSelection());
                setInvDetailResDTOList(getInvDetailDTOSelection().getInvDetailRecipeDTOList());
                savedMeesage(getUserDDs().get("SAVED"));
            }
        }
    }

    public void saveDetailDetail() {
        checkDetailData();
        checkDetailDataRecipe();
        if (getInvDetailDTOSelectionRecipe() != null) {
            setInvDetailDTOSelectionRecipe(ProWorkOrderDetaailRecipeService.saveDetaiLDetail(getInvDetailDTOSelectionRecipe(), getWorkOrderHeadDTO().getDate(), getWorkOrderHeadDTO().getInventoryId(), getWorkOrderHeadDTO().getInventorySetupDTO().getSellBuy(),false, getUserData().getUser()));
            if (getInvDetailDTOSelectionRecipe() != null && getInvDetailDTOSelectionRecipe().getMsg() != null && !getInvDetailDTOSelectionRecipe().getMsg().isEmpty()) {
                errorMsg(getInvDetailDTOSelection().getMsg());
            } else {
                replacedetailDetail(getInvDetailDTOSelectionRecipe());
                savedMeesage(getUserDDs().get("SAVED"));
            }
        }
    }

    public String deleteHead() {
        if (getWorkOrderHeadDTO() != null && getWorkOrderHeadDTO().getId() != null) {
            proWorkOrderHeadService.delete(getWorkOrderHeadDTO().getId(), getUserData().getUser());
            savedMeesage(getUserDDs().get("DELETED"));
        }
        return "";
    }

    public void deleteDetail() {
        checkDetailData();
        if (getInvDetailDTOSelection() != null) {
            if (getInvDetailDTOSelection().getId() != null) {
                proWorkOrderDetailService.delete(getInvDetailDTOSelection().getId(), getUserData().getUser());
            }
            getInvDetailDTOList().remove(getInvDetailDTOSelection());
            setInvDetailResDTOList(new ArrayList<>());
            savedMeesage(getUserDDs().get("DELETED"));
        } else {
            errorMsg("يجب اختيار تفصيلى بند للحذف");
        }
    }

    public void deleteDetailDetail() {
        checkDetailDataRecipe();
        if (getInvDetailDTOSelectionRecipe() != null) {
            if (getInvDetailDTOSelectionRecipe().getId() != null) {
                ProWorkOrderDetaailRecipeService.delete(getInvDetailDTOSelectionRecipe().getId(), getUserData().getUser());
            }
            getInvDetailResDTOList().remove(getInvDetailDTOSelectionRecipe());
            savedMeesage(getUserDDs().get("DELETED"));
        } else {
            errorMsg("يجب اختيار بند للحذف");
        }
    }

    @Override
    public void load() {
        if (getScreenMode() != null && getScreenMode().equalsIgnoreCase("addproworkorder")) {
            getInvInventoryDTOList();
        } else if (getScreenMode() != null && getScreenMode().equalsIgnoreCase("Editproworkorder")) {
            Integer proWorkOrderId = (Integer) getContext().getSessionMap().get("proWorkOrderSelect");
            setWorkOrderHeadDTO(proWorkOrderHeadService.findProWorkById(proWorkOrderId));
            setInvDetailDTOList(proWorkOrderDetailService.getproWorkOrderDetailDTOListByHeadId(proWorkOrderId, getUserData().getUserBranch().getId()));
        }
    }

    @Override
    public String getScreenName() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * @return the itemName
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * @param itemName the itemName to set
     */
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    /**
     * @return the itemsBarcodesDetailsViewListForSearch
     */
    public List<ItemsBarcodesDetailsView> getItemsBarcodesDetailsViewListForSearch() {
        return itemsBarcodesDetailsViewListForSearch;
    }

    /**
     * @param itemsBarcodesDetailsViewListForSearch the
     * itemsBarcodesDetailsViewListForSearch to set
     */
    public void setItemsBarcodesDetailsViewListForSearch(List<ItemsBarcodesDetailsView> itemsBarcodesDetailsViewListForSearch) {
        this.itemsBarcodesDetailsViewListForSearch = itemsBarcodesDetailsViewListForSearch;
    }

    /**
     * @return the itemsBarcodesDetailsViewConverterForSearch
     */
    public ItemsBarcodesDetailsViewConverter getItemsBarcodesDetailsViewConverterForSearch() {
        return itemsBarcodesDetailsViewConverterForSearch;
    }

    /**
     * @param itemsBarcodesDetailsViewConverterForSearch the
     * itemsBarcodesDetailsViewConverterForSearch to set
     */
    public void setItemsBarcodesDetailsViewConverterForSearch(ItemsBarcodesDetailsViewConverter itemsBarcodesDetailsViewConverterForSearch) {
        this.itemsBarcodesDetailsViewConverterForSearch = itemsBarcodesDetailsViewConverterForSearch;
    }

    /**
     * @return the itemsBarcodesDetailsViewListForSearchSelected
     */
    public ItemsBarcodesDetailsView getItemsBarcodesDetailsViewListForSearchSelected() {
        return itemsBarcodesDetailsViewListForSearchSelected;
    }

    /**
     * @param itemsBarcodesDetailsViewListForSearchSelected the
     * itemsBarcodesDetailsViewListForSearchSelected to set
     */
    public void setItemsBarcodesDetailsViewListForSearchSelected(ItemsBarcodesDetailsView itemsBarcodesDetailsViewListForSearchSelected) {
        this.itemsBarcodesDetailsViewListForSearchSelected = itemsBarcodesDetailsViewListForSearchSelected;
    }

    /**
     * @return the invDetailDTOSelectionRecipe
     */
    public InvDetailDTO getInvDetailDTOSelectionRecipe() {
        if (invDetailDTOSelectionRecipe == null) {
            setInvDetailDTOSelectionRecipe(new InvDetailDTO());
        }
        return invDetailDTOSelectionRecipe;
    }

    /**
     * @param invDetailDTOSelectionRecipe the invDetailDTOSelectionRecipe to set
     */
    public void setInvDetailDTOSelectionRecipe(InvDetailDTO invDetailDTOSelectionRecipe) {
        this.invDetailDTOSelectionRecipe = invDetailDTOSelectionRecipe;
    }

    /**
     * @return the invInventoryDTOList
     */
    public List<InvInventoryDTO> getInvInventoryDTOList() {
        if (invInventoryDTOList == null) {
            setInvInventoryDTOList(getUserData().getInventoryDTOList());
        }

        return invInventoryDTOList;
    }

    /**
     * @param invInventoryDTOList the invInventoryDTOList to set
     */
    public void setInvInventoryDTOList(List<InvInventoryDTO> invInventoryDTOList) {
        this.invInventoryDTOList = invInventoryDTOList;
    }

    /**
     * @return the invDetailResDTOList
     */
    public List<InvDetailDTO> getInvDetailResDTOList() {
        if (invDetailResDTOList == null) {
            invDetailResDTOList = new ArrayList<>();
        }
        return invDetailResDTOList;
    }

    /**
     * @param invDetailResDTOList the invDetailResDTOList to set
     */
    public void setInvDetailResDTOList(List<InvDetailDTO> invDetailResDTOList) {
        this.invDetailResDTOList = invDetailResDTOList;
    }

}
