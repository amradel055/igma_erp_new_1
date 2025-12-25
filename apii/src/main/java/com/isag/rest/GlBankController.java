/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.businessservice.GlBankService;
import com.isag.businessservice.reports.BankBalanceViewService;
import com.isag.dto.BankBalanceReportBeanNew;
import com.isag.dto.BankBalanceReportSearchBean;
import com.isag.dto.GlBankDTO;
import java.util.List;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/bank")

public class GlBankController {

    @EJB
    private BankBalanceViewService balanceViewService;
    @EJB
    private GlBankService bankService;


    @Transactional
    @Path("findbankbalance")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public List<BankBalanceReportBeanNew> findBankBalance(BankBalanceReportSearchBean bankBalanceReportSearchBean) {
        if((bankBalanceReportSearchBean.getGlBankList() == null || bankBalanceReportSearchBean.getGlBankList().isEmpty()) && bankBalanceReportSearchBean.getBranchId() != null) {
            List<GlBankDTO> bankList = bankService.getAllGlBankDTOByBranchId(bankBalanceReportSearchBean.getBranchId());
            if(bankList != null && !bankList.isEmpty()){
                for(GlBankDTO bank : bankList){
                    bankBalanceReportSearchBean.getGlBankList().add(bank);
                }
            }
        }
        return this.balanceViewService.searchNative(bankBalanceReportSearchBean);
    }

}
