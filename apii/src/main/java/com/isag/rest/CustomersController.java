/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.businessservice.OrganizationSiteService;
import com.isag.bussinessservice.global.AutoCompleteService;
import com.isag.dto.InvOrganizationSiteDTO;
import com.isag.entity.Branch;
import com.isag.entity.IsagCompany;
import com.isag.entity.IsagUser;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/customers")

public class CustomersController {

    @EJB
    private OrganizationSiteService organizationSiteService;

    @EJB
    private AutoCompleteService autoCompleteService;

    @Transactional
    @Path("/findBy")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response findCustomersByQuery(InvOrganizationSiteDTO dto) {
        try {
            List<InvOrganizationSiteDTO> invOrganizationSiteDTOs = autoCompleteService.autoCompleteOrganizationSite(dto.getBranchId(), true, 0, dto.getPhone());
            GenericEntity<List<InvOrganizationSiteDTO>> list = new GenericEntity<List<InvOrganizationSiteDTO>>(invOrganizationSiteDTOs) {
            };
            return Response.ok(list).build();

        } catch (Exception e) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }
    }

    @Transactional
    @Path("/addNewCustomer")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addNewCustomer(InvOrganizationSiteDTO dto) {

        try {

            IsagUser user = new IsagUser();

            user.setId(dto.getCreatedBy());

            Branch branch = new Branch();
            branch.setId(dto.getBranchId());
            user.setBranchId(branch);

            IsagCompany company = new IsagCompany();
            company.setId(dto.getCompanyId());
            user.setCompanyId(company);

            dto = organizationSiteService.addNewCustomer(dto, new ArrayList<InvOrganizationSiteDTO>(), user);
            return Response.ok(dto).build();

        } catch (Exception e) {
            return Response.status(Response.Status.EXPECTATION_FAILED).build();
        }
    }

    
    
        @Transactional
    @Path("/addNewCustomerDeskTop")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public InvOrganizationSiteDTO addNewCustomerDeskTop( InvOrganizationSiteDTO dto) {
        try {

            IsagUser user = new IsagUser();

            user.setId(dto.getCreatedBy());

            Branch branch = new Branch();
            branch.setId(dto.getBranchId());
            user.setBranchId(branch);

            IsagCompany company = new IsagCompany();
            company.setId(dto.getCompanyId());
            user.setCompanyId(company);

            dto = organizationSiteService.saveCustomerDeskTop(dto, user);
            return dto;
        } catch (Exception e) {
            return dto;
        }
    }
    
    
    

}
