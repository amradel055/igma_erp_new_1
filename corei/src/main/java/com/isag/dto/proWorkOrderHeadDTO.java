/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import com.isag.api.dto.ProWorkOrderDetailAPI;
import com.isag.define.CompanyActivityClassEnum;
import com.isag.define.ScreenNameClassEnum;
import java.util.Date;

/**
 *
 * @author IT Shop
 */
public class proWorkOrderHeadDTO extends BaseEntityDTO {

    private Integer serial;
    private boolean active;
    private String activeName;
    private Date date;
    private Integer inventoryId;
    private CompanyActivityClassEnum companyActivity;
    private ScreenNameClassEnum ScreenName;
    private Boolean sellBuy;
    private InventorySetupDTO inventorySetupDTO;
    private Integer loadedSerial;
    private InvDetailDTO invDetailDTO;
    private ProWorkOrderDetailAPI proWorkOrderDetailAPI;

    public proWorkOrderHeadDTO() {
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof proWorkOrderHeadDTO)) {
            return false;
        }
        proWorkOrderHeadDTO other = (proWorkOrderHeadDTO) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.entity.Recibe[ id=" + id + " ]";
    }

    /**
     * @return the serial
     */
    public Integer getSerial() {
        return serial;
    }

    /**
     * @param serial the serial to set
     */
    public void setSerial(Integer serial) {
        this.serial = serial;
    }

    /**
     * @return the date
     */
    public Date getDate() {
        return date;
    }

    /**
     * @param date the date to set
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * @return the inventoryId
     */
    public Integer getInventoryId() {
        return inventoryId;
    }

    /**
     * @param inventoryId the inventoryId to set
     */
    public void setInventoryId(Integer inventoryId) {
        this.inventoryId = inventoryId;
    }

    /**
     * @return the companyActivity
     */
    public CompanyActivityClassEnum getCompanyActivity() {
        return companyActivity;
    }

    /**
     * @param companyActivity the companyActivity to set
     */
    public void setCompanyActivity(CompanyActivityClassEnum companyActivity) {
        this.companyActivity = companyActivity;
    }

    /**
     * @return the ScreenName
     */
    public ScreenNameClassEnum getScreenName() {
        return ScreenName;
    }

    /**
     * @param ScreenName the ScreenName to set
     */
    public void setScreenName(ScreenNameClassEnum ScreenName) {
        this.ScreenName = ScreenName;
    }

    /**
     * @return the sellBuy
     */
    public Boolean getSellBuy() {
        return sellBuy;
    }

    /**
     * @param sellBuy the sellBuy to set
     */
    public void setSellBuy(Boolean sellBuy) {
        this.sellBuy = sellBuy;
    }

    /**
     * @return the inventorySetupDTO
     */
    public InventorySetupDTO getInventorySetupDTO() {
        return inventorySetupDTO;
    }

    /**
     * @param inventorySetupDTO the inventorySetupDTO to set
     */
    public void setInventorySetupDTO(InventorySetupDTO inventorySetupDTO) {
        this.inventorySetupDTO = inventorySetupDTO;
    }

    /**
     * @return the loadedSerial
     */
    public Integer getLoadedSerial() {
        return loadedSerial;
    }

    /**
     * @param loadedSerial the loadedSerial to set
     */
    public void setLoadedSerial(Integer loadedSerial) {
        this.loadedSerial = loadedSerial;
    }

    /**
     * @return the active
     */
    public boolean getActive() {
        return active;
    }

    /**
     * @param active the active to set
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * @return the activeName
     */
    public String getActiveName() {
        return activeName;
    }

    /**
     * @param activeName the activeName to set
     */
    public void setActiveName(String activeName) {
        this.activeName = activeName;
    }

    /**
     * @return the invDetailDTO
     */
    public InvDetailDTO getInvDetailDTO() {
        if (invDetailDTO == null) {
            setInvDetailDTO(new InvDetailDTO());
        }
        return invDetailDTO;
    }

    /**
     * @param invDetailDTO the invDetailDTO to set
     */
    public void setInvDetailDTO(InvDetailDTO invDetailDTO) {
        this.invDetailDTO = invDetailDTO;
    }

    /**
     * @return the proWorkOrderDetailAPI
     */
    public ProWorkOrderDetailAPI getProWorkOrderDetailAPI() {
        if(proWorkOrderDetailAPI == null){
            setProWorkOrderDetailAPI(new ProWorkOrderDetailAPI());
        }
        return proWorkOrderDetailAPI;
    }

    /**
     * @param proWorkOrderDetailAPI the proWorkOrderDetailAPI to set
     */
    public void setProWorkOrderDetailAPI(ProWorkOrderDetailAPI proWorkOrderDetailAPI) {
        this.proWorkOrderDetailAPI = proWorkOrderDetailAPI;
    }

}
