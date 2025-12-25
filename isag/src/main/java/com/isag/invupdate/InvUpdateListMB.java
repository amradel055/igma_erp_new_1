package com.isag.invupdate;

import com.isag.api.dto.InvUpdateAPI;
import com.isag.businessservice.InvUpdateService;
import com.isag.entity.InvUpdate;
import com.isag.isag.BaseListBean;
import com.isag.isag.UserData;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author khaled
 */
@Named(value = "invUpdateListMB")
@ViewScoped
public class InvUpdateListMB extends BaseListBean {

    private UserData userData;
    private List<InvUpdateAPI> invUpdateList = new ArrayList<>();
    private InvUpdate invUpdate;
    private InvUpdateAPI invUpdateSelected;
    private InvUpdateAPI invUpdateEntity;
    private List<InvUpdateAPI> invUpdateEntityList = new ArrayList<>();

    @EJB
    private InvUpdateService invUpdateService;

    @Override
    @PostConstruct
    public void init() {
        try {

            invUpdate = new InvUpdate();
            invUpdateEntity = new InvUpdateAPI();
            invUpdateList = new ArrayList<>();
            this.load();
        } catch (Exception e) {
            saveError(e, "InvUpdateListMB", "init()");
        }
    }

    @Override
    public void delete() {
        try {

            Map<String, String> userDDs = userData.getUserDDs();
            if (getInvUpdateSelected() != null) {
                Integer invUpdateIdToPass = getInvUpdateSelected().getId();
                invUpdate.setId(getInvUpdateSelected().getId());
                try {
                    invUpdateService.deleteInvUpdate(invUpdate, invUpdateIdToPass);
                    getInvUpdateEntityList().remove(invUpdateEntity);
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, userDDs.get("INFO"), userDDs.get("DELETED")));
                } catch (Exception e) {
                    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, userDDs.get("ERROR"), userDDs.get("UNIQE_KEY_ERROR")));
                }
            }
        } catch (Exception e) {
            saveError(e, "InvUpdateListMB", "delete()");
        }
    }

    @Override
    public void filter() {

    }

    @Override
    public String goToAdd() {
        try {
            ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
            context.getSessionMap().put("ScreenMode", "AddInvUpdate");
            exit("../invupdate/invUpdateForm.xhtml");
        } catch (Exception e) {
            saveError(e, "InvUpdateListMB", "goToAdd()");
        }
        return "";
    }
    

    public String goToAddUploaded() {
        try {
            ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
            context.getSessionMap().put("ScreenMode", "AddInvUpdate");
            exit("../invupdate/invUpdateFormAutoSaveLoading.xhtml");
        } catch (Exception e) {
            saveError(e, "InvUpdateListMB", "goToAdd()");
        }
        return "";
    }

    public String goToAddCeramic() {
        try {
            ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
            context.getSessionMap().put("ScreenMode", "AddInvUpdate");
            exit("../invupdate/invUpdateFormCeramic.xhtml");
            return "";
        } catch (Exception e) {
            saveError(e, "InvPurchaseInvoiceListMB", "goToAdd");
            return null;
        }
    }

    @Override
    public String goToEdit() {
        try {
            if (getInvUpdateSelected() != null && getInvUpdateSelected().getId() != null) {
                ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
                context.getSessionMap().put("invUpdateSelected", getInvUpdateSelected().getId());
                context.getSessionMap().put("ScreenMode", "EditInvUpdate");
                if (getInvUpdateSelected().getTypeActivity() != null && getInvUpdateSelected().getTypeActivity() == 1) {
                    exit("../invupdate/invUpdateFormCeramic.xhtml");
                } else {
                    exit("../invupdate/invUpdateForm.xhtml");
                }
                return "";
            } else {
                return "";
            }
        } catch (Exception e) {
            saveError(e, "InvUpdateListMB", "goToEdit()");
            return "";
        }
    }
    

    public String goToEditUploaded() {
        try {
            if (getInvUpdateSelected() != null && getInvUpdateSelected().getId() != null) {
                ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
                context.getSessionMap().put("invUpdateSelected", getInvUpdateSelected().getId());
                context.getSessionMap().put("ScreenMode", "EditInvUpdate");
                if (getInvUpdateSelected().getTypeActivity() != null && getInvUpdateSelected().getTypeActivity() == 1) {
                    exit("../invupdate/invUpdateFormCeramic.xhtml");
                } else {
                    exit("../invupdate/invUpdateFormAutoSaveLoading.xhtml");
                }
                return "";
            } else {
                return "";
            }
        } catch (Exception e) {
            saveError(e, "InvUpdateListMB", "goToEdit()");
            return "";
        }
    }

    public void goToEditCeramic() {
        try {
            if (getInvUpdateSelected() != null && getInvUpdateSelected().getId() != null) {
                ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
                context.getSessionMap().put("invUpdateSelected", getInvUpdateSelected().getId());
                context.getSessionMap().put("ScreenMode", "EditInvUpdate");
                exit("../invupdate/invUpdateFormCeramic.xhtml");

            } 
        } catch (Exception e) {
            saveError(e, "InvUpdateListMB", "goToEdit()");
        }
    }

    @Override
    public void load() {
        try {

            ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
            userData = (UserData) context.getSessionMap().get("userLogInData");
            invUpdateEntityList = invUpdateService.getALLInvUpdateByBranchIdAPI(userData.getUserBranch().getId());
//            for (InvUpdateAPI updateMapper : invUpdateList) {
//                invUpdateEntity = new InvUpdateAPI();
//                invUpdateEntity.setId(updateMapper.getId());
//                invUpdateEntity.setSerial(updateMapper.getSerial());
//                invUpdateEntity.setDate(updateMapper.getDate());
//                invUpdateEntity.setRemarks(updateMapper.getRemarks());
//                invUpdateEntity.setDocument(updateMapper.getDocument());
//                invUpdateEntity.setTypeActivity(updateMapper.getTypeActivity());
//
//                invUpdateEntityList.add(invUpdateEntity);
//            }
        } catch (Exception e) {
            saveError(e, "InvUpdateListMB", "load()");
        }
    }

    @Override
    public String getScreenName() {
        return null;
    }

    public List<InvUpdateAPI> getInvUpdateList() {
        return invUpdateList;
    }

    public void setInvUpdateList(List<InvUpdateAPI> invUpdateList) {
        this.invUpdateList = invUpdateList;
    }

    public InvUpdate getInvUpdate() {
        return invUpdate;
    }

    public void setInvUpdate(InvUpdate invUpdate) {
        this.invUpdate = invUpdate;
    }

    public InvUpdateAPI getInvUpdateEntity() {
        return invUpdateEntity;
    }

    public void setInvUpdateEntity(InvUpdateAPI invUpdateEntity) {
        this.invUpdateEntity = invUpdateEntity;
    }

    public List<InvUpdateAPI> getInvUpdateEntityList() {
        return invUpdateEntityList;
    }

    public void setInvUpdateEntityList(List<InvUpdateAPI> invUpdateEntityList) {
        this.invUpdateEntityList = invUpdateEntityList;
    }

    /**
     * @return the invUpdateSelected
     */
    public InvUpdateAPI getInvUpdateSelected() {
        return invUpdateSelected;
    }

    /**
     * @param invUpdateSelected the invUpdateSelected to set
     */
    public void setInvUpdateSelected(InvUpdateAPI invUpdateSelected) {
        this.invUpdateSelected = invUpdateSelected;
    }
}
