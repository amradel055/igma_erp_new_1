/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.api.dto;

/**
 *
 * @author ahmedEssam
 */
public class ProWorkOrderHeadAPI extends BaseEntityDTOAPI {

    private Integer inventoryId;
    private ProWorkOrderDetailAPI proWorkOrderDetailAPI;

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
     * @return the proWorkOrderDetailAPI
     */
    public ProWorkOrderDetailAPI getProWorkOrderDetailAPI() {
        return proWorkOrderDetailAPI;
    }

    /**
     * @param proWorkOrderDetailAPI the proWorkOrderDetailAPI to set
     */
    public void setProWorkOrderDetailAPI(ProWorkOrderDetailAPI proWorkOrderDetailAPI) {
        this.proWorkOrderDetailAPI = proWorkOrderDetailAPI;
    }

}
