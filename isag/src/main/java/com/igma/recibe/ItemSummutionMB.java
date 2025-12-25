/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.igma.recibe;

import com.isag.businessservice.InvItemService;
import com.isag.businessservice.ItemSumitionService;
import com.isag.businessservice.SymbolService;
import com.isag.dto.InvItemDTO;
import com.isag.dto.SymbolDTO;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import org.primefaces.event.SelectEvent;
import com.isag.bussinessservice.global.AutoCompleteService;
import com.isag.converter.ItemsBarcodesDetailsViewConverter;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvInventoryDTO;
import com.isag.isag.BaseFormBean;
import com.isag.views.ItemsBarcodesDetailsView;
import org.primefaces.context.RequestContext;

/**
 *
 * @author hq004
 */
@Named(value = "itemSummutionMB")
@ViewScoped
public class ItemSummutionMB extends BaseFormBean {

    @EJB
    InvItemService invItemService;
    @EJB
    SymbolService symbolService;
    @EJB
    ItemSumitionService itemSumitionService;
    @EJB
    AutoCompleteService autoCompleteService;
    private List<SymbolDTO> symbolDTOList;
    private List<InvItemDTO> invItemDTOList;
    private InvItemDTO invItemDTOSelected;
    private List<InvItemDTO> invItemDTOList2;
    private InvItemDTO invItemDTO;
    private List<InvDetailDTO> invDetailDTOList;
    private InvDetailDTO invDetailDTOSelected;
    private boolean exitBoolean = Boolean.FALSE;
    private ItemsBarcodesDetailsViewConverter itemsBarcodesDetailsViewConverter;
    private ItemsBarcodesDetailsView itemsBarcodesDetail;
    private List<InvInventoryDTO> invInventoryDTOList;

    public void addRecibeDetail() {
        try {
            if (getInvItemDTOSelected() != null && getInvItemDTOSelected().getId() != null) {
                setExitBoolean((boolean) Boolean.TRUE);
                InvDetailDTO recibeDTO = new InvDetailDTO();
                for (InvDetailDTO dto : getInvDetailDTOList()) {
                    dto.setMarkEdit(Boolean.FALSE);
                }
                recibeDTO.setMarkEdit(Boolean.TRUE);
                recibeDTO.setItemMasterId(getInvItemDTOSelected());
                recibeDTO.setItemCodeMaster(getInvItemDTOSelected().getCode());
                recibeDTO.setIndex(getIndex());
                getInvDetailDTOList().add(recibeDTO);
            }
        } catch (Exception e) {
            saveError(e, "CurrencyBean", "add");
        }
    }

    public List<ItemsBarcodesDetailsView> completeItemsBarcodesDetailsView(String query) {
        List<ItemsBarcodesDetailsView> autoCompleteInvItem = null;
        if (query != null && query.trim().isEmpty()) {
            RequestContext context = RequestContext.getCurrentInstance();
            context.execute("PF('dlg4').show();");
        } else {
            autoCompleteInvItem = autoCompleteService.autoCompleteItemsBarcodesDetailsViewBranchId(getUserData().getUserBranch().getId(), query, null);

            setItemsBarcodesDetailsViewConverter(new ItemsBarcodesDetailsViewConverter(autoCompleteInvItem));
        }
        return autoCompleteInvItem;
    }

    public void onRowSelect(SelectEvent e) {
        try {
            invItemDTOSelected = (InvItemDTO) e.getObject();
            if (invItemDTOSelected != null) {
                setInvDetailDTOList(itemSumitionService.getRecibeDtoListByItem(getUserData().getUserBranch().getId(), getInvItemDTOSelected().getId()));
                completeItemsBarcodesDetailsView(null);
            }
        } catch (Exception ex) {
            saveError(ex, "recibeMB", "onRowSelect");
        }
    }

    @Override
    public String save() {
        if (invItemDTOSelected != null && invDetailDTOSelected != null) {
            getInvDetailDTOSelected().setItemId(getInvItemDTOSelected());
            getInvDetailDTOSelected().setItemCode(getInvItemDTOSelected().getCode());
//        getInvDetailDTOSelected().setItemCode(invItemService.getCodeByItemId(getInvDetailDTOSelected().getItemId().getId()));
            setInvDetailDTOSelected(itemSumitionService.Save(getInvDetailDTOSelected(), getUserData().getUser()));
            getInvDetailDTOSelected().setSerial(itemSumitionService.findSerial(getInvDetailDTOSelected().getId()));
        }
        return "";
    }

    @Override
    public void init() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void delete() {
        if (getInvDetailDTOSelected() != null && getInvDetailDTOSelected().getId() != null) {
            itemSumitionService.delete(getInvDetailDTOSelected(), getUserData().getUser());
        }
        getInvDetailDTOList().remove(getInvDetailDTOSelected());
    }

    @Override
    public void load() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public String getScreenName() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * @return the invItemDTOList
     */
    public List<InvItemDTO> getInvItemDTOList() {
        if (invItemDTOList == null) {

            setInvItemDTOList(invItemService.getInvItemByBranchIdDTOAndTypeCat(getUserData().getUserBranch().getId()));
        }
        return invItemDTOList;
    }

    /**
     * @param invItemDTOList the invItemDTOList to set
     */
    public void setInvItemDTOList(List<InvItemDTO> invItemDTOList) {
        this.invItemDTOList = invItemDTOList;
    }

    /**
     * @return the invItemDTOList2
     */
    public List<InvItemDTO> getInvItemDTOList2() {
        if (invItemDTOList2 == null) {
            setInvItemDTOList2(invItemService.getInvItemByBranchIdDTO(getUserData().getUserBranch().getId()));
        }
        return invItemDTOList2;
    }

    /**
     * @param invItemDTOList2 the invItemDTOList2 to set
     */
    public void setInvItemDTOList2(List<InvItemDTO> invItemDTOList2) {
        this.invItemDTOList2 = invItemDTOList2;
    }

    /**
     * @return the invItemDTOSelected
     */
    public InvItemDTO getInvItemDTOSelected() {
        return invItemDTOSelected;
    }

    /**
     * @param invItemDTOSelected the invItemDTOSelected to set
     */
    public void setInvItemDTOSelected(InvItemDTO invItemDTOSelected) {
        this.invItemDTOSelected = invItemDTOSelected;
    }

    /**
     * @return the exitBoolean
     */
    public boolean isExitBoolean() {
        return exitBoolean;
    }

    /**
     * @param exitBoolean the exitBoolean to set
     */
    public void setExitBoolean(boolean exitBoolean) {
        this.exitBoolean = exitBoolean;
    }

    /**
     * @return the invItemDTO
     */
    public InvItemDTO getInvItemDTO() {
        return invItemDTO;
    }

    /**
     * @param invItemDTO the invItemDTO to set
     */
    public void setInvItemDTO(InvItemDTO invItemDTO) {
        this.invItemDTO = invItemDTO;
    }

    /**
     * @return the symbolDTOList
     */
    public List<SymbolDTO> getSymbolDTOList() {
        if (symbolDTOList == null) {
            setSymbolDTOList(symbolService.getALLSymbolsByCompanyIdDTO(getUserData().getCompany().getId()));
        }
        return symbolDTOList;
    }

    /**
     * @param symbolDTOList the symbolDTOList to set
     */
    public void setSymbolDTOList(List<SymbolDTO> symbolDTOList) {
        this.symbolDTOList = symbolDTOList;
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
     * @return the itemsBarcodesDetail
     */
    public ItemsBarcodesDetailsView getItemsBarcodesDetail() {
        return itemsBarcodesDetail;
    }

    /**
     * @param itemsBarcodesDetail the itemsBarcodesDetail to set
     */
    public void setItemsBarcodesDetail(ItemsBarcodesDetailsView itemsBarcodesDetail) {
        this.itemsBarcodesDetail = itemsBarcodesDetail;
    }

    /**
     * @return the invDetailDTOList
     */
    public List<InvDetailDTO> getInvDetailDTOList() {
        return invDetailDTOList;
    }

    /**
     * @param invDetailDTOList the invDetailDTOList to set
     */
    public void setInvDetailDTOList(List<InvDetailDTO> invDetailDTOList) {
        if (invDetailDTOList == null) {
            invDetailDTOList = new ArrayList<>();
        }
        this.invDetailDTOList = invDetailDTOList;
    }

    /**
     * @return the invDetailDTOSelected
     */
    public InvDetailDTO getInvDetailDTOSelected() {
        if (invDetailDTOSelected == null) {
            setInvDetailDTOSelected(new InvDetailDTO());
        }
        return invDetailDTOSelected;
    }

    /**
     * @param invDetailDTOSelected the invDetailDTOSelected to set
     */
    public void setInvDetailDTOSelected(InvDetailDTO invDetailDTOSelected) {
        this.invDetailDTOSelected = invDetailDTOSelected;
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

}
