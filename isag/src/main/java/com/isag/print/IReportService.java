/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.print;

import com.igma.reports.RscContractRegisterBean;
import com.igma.reports.RscExtractRegisteringBean;
import com.igma.reports.RscPriceTenderBean;
import com.igma.reports.RscQuotationPriceTenderBean;
import com.igma.reports.RscRestrictionQuantitiesBean;
import com.igma.reports.RscTenderBean;
import com.igma.reports.completionRateReportEntity;
import com.igma.reports.rscExtractJournalReportPrintEntity;
import com.igma.reports.searchBean.RscContractExtractionWorkunitSearchBean;
import com.isag.api.dto.EntertainmentEventsDTOAPI;
import com.isag.dto.GmSubscriptionsDTO;
import com.isag.dto.InvInvoiceDTO;
import com.isag.dto.RscContractRegisterDTO;
import com.isag.dto.RscExtractRegisterDTO;
import com.isag.dto.RscPriceTenderDTO;
import com.isag.dto.RscQotationPriceTenderDTO;
import com.isag.dto.RscRestrictionQuantitiesDTO;
import com.isag.dto.RscTenderDTO;
import com.isag.isag.UserData;
import java.util.List;

/**
 *
 * @author hq004
 */
public interface IReportService {
    
    public void printReportEntertainmentEvents( EntertainmentEventsDTOAPI entertainmentEventsDTOAPI, UserData userData);
    
    public void printReportEntertainmentEventsTax(EntertainmentEventsDTOAPI entertainmentEventsDTOAPI, UserData userData);
    
    public void printReportGmInvoice(GmSubscriptionsDTO gmSubscriptionsDTO, UserData userData);

    public void printReportInvoice(InvInvoiceDTO invPurchaseInvoiceDTO, UserData userData);

    public void printRscTender(RscTenderDTO rscTenderDTO, List<RscTenderBean> rscTenderBeanList, UserData userData);

    public void printRscPriceTender(RscPriceTenderDTO rscPriceTenderDTO, List<RscPriceTenderBean> rscPriceTenderBeanList, UserData userData);

    public void printRscContractRegister(RscContractRegisterDTO rscContractRegisterDTO, List<RscContractRegisterBean> rscContractRegisterBeanList, UserData userData);

    public void printRscRestrictionQuantities(RscRestrictionQuantitiesDTO rscRestrictionQuantitiesDTO, List<RscRestrictionQuantitiesBean> rscRestrictionQuantitiesBeanList, UserData userData);

    public void printRscExtractRegister(RscExtractRegisterDTO rscExtractRegisterDTO, List<RscExtractRegisteringBean> rscExtractionDTOBeanList, UserData userData, String url);

    public void printRscQuotationPriceTender(RscQotationPriceTenderDTO rscQuotationPriceTenderDTO, List<RscQuotationPriceTenderBean> RscQuotationPriceTenderBeanList, UserData userData);

    public void printRscExtractJournalReport(RscContractExtractionWorkunitSearchBean contractExtractionWorkunitSearchBean, List<rscExtractJournalReportPrintEntity> printEntityList, UserData userData);

    public void printCompletionRateReportMB(RscContractExtractionWorkunitSearchBean contractExtractionWorkunitSearchBean, completionRateReportEntity entity, List<completionRateReportEntity> printEntityList, UserData userData);
}
