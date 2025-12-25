/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.isag;

import com.isag.dto.InvDetailDTO;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

/**
 *
 * @author hq004
 */
@Named(value = "createBarcodeMB_new")
@ViewScoped
public class CreateBarcodeMB extends Basic implements Serializable {

    private String name;
    private String barcode;
    private Integer number;
    private List<InvDetailDTO> list;
    private InvDetailDTO detailDTOSelection;
    private Integer barcodeType;
    private Integer index = 1;

    public void addInvDetail() {
        try {
            InvDetailDTO detail = new InvDetailDTO();
            detail.setIndex(getIndex());
            getList().add(detail);
        } catch (Exception e) {
            saveError(e, "InvPurchaseInvoiceFormMB", "addInvPurchaseInvoiceDetail");
        }
    }

    public void printBarcode380_125_one() {
        barcodeType = 1;
        setList(new ArrayList<>());
        InvDetailDTO invDetailDTO = new InvDetailDTO();
        invDetailDTO.setItemCode(getBarcode());
        getList().add(invDetailDTO);
        printBarcodeNew_new();
    }

    public void printBarcode380_25_one() {
        barcodeType = 0;
        setList(new ArrayList<>());
        InvDetailDTO invDetailDTO = new InvDetailDTO();
        invDetailDTO.setItemCode(getBarcode());
        invDetailDTO.setQuantity(new BigDecimal(getNumber()));
        getList().add(invDetailDTO);
        printBarcodeNew_new();
    }

    public void printBarcode380_125_many() {
        barcodeType = 1;
        printBarcodeNew_new();
    }

    public void printBarcode380_25_many() {
        barcodeType = 0;
        printBarcodeNew_new();
    }

    public void printBarcodeNew_new() {
        try {
            if (getList() != null && !getList().isEmpty()) {
                List<InvDetailDTO> listNew = new ArrayList<>();
                for (InvDetailDTO dTO : list) {
                    if (dTO.getQuantity() != null && dTO.getQuantity().compareTo(BigDecimal.ZERO) == 1) {
                        for (int i = 0; i < dTO.getQuantity().intValue(); i++) {

                            InvDetailDTO invDetailDTO = new InvDetailDTO();
                            invDetailDTO = (InvDetailDTO) dTO.clone();

                            listNew.add(invDetailDTO);
                        }
                    }
                }
                if (barcodeType == 0) {
                    fillReport(prepareReport(), "/home/isag/Reports/itemBarcodeIgma2.jasper", listNew, "pdf");
                } else if (barcodeType == 1) {
                    fillReport(prepareReport(), "/home/isag/Reports/itemBarcodeIgma3.jasper", listNew, "pdf");
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public HashMap prepareReport() {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("companyName", getName());
            return hashMap;
        } catch (Exception e) {
            saveError(e, "invQuotationFormMB", "prepareReport");
            return null;
        }
    }

    /**
     * @return the list
     */
    public List<InvDetailDTO> getList() {
        if (list == null) {
            list = new ArrayList<>();
        }
        return list;
    }

    /**
     * @param list the list to set
     */
    public void setList(List<InvDetailDTO> list) {
        this.list = list;
    }

    /**
     * @return the barcode
     */
    public String getBarcode() {
        return barcode;
    }

    /**
     * @param barcode the barcode to set
     */
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * @return the number
     */
    public Integer getNumber() {
        return number;
    }

    /**
     * @param number the number to set
     */
    public void setNumber(Integer number) {
        this.number = number;
    }

    /**
     * @return the barcodeType
     */
    public Integer getBarcodeType() {
        if (barcodeType == null) {
            barcodeType = 1;
        }
        return barcodeType;
    }

    /**
     * @param barcodeType the barcodeType to set
     */
    public void setBarcodeType(Integer barcodeType) {
        this.barcodeType = barcodeType;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the detailDTOSelection
     */
    public InvDetailDTO getDetailDTOSelection() {
        if (detailDTOSelection == null) {
            detailDTOSelection = new InvDetailDTO();
        }
        return detailDTOSelection;
    }

    /**
     * @param detailDTOSelection the detailDTOSelection to set
     */
    public void setDetailDTOSelection(InvDetailDTO detailDTOSelection) {
        this.detailDTOSelection = detailDTOSelection;
    }

    /**
     * @return the index
     */
    public Integer getIndex() {
        ++index;
        return index;
    }

    /**
     * @param index the index to set
     */
    public void setIndex(Integer index) {
        this.index = index;
    }

}
