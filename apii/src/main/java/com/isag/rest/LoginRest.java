/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.api.dto.CreateNewUserABIDTO;
import com.isag.businessservice.IsagUserService;
import com.isag.config.Secured;
import com.isag.dto.APIloginDTO;
import com.isag.entity.IsagUser;
import com.isag.general.GeneralService;
import com.isag.root.LoginRoot;
import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 *
 * @author AHMEDESSAM
 */
@Path("/authentication")
public class LoginRest {

    @EJB
    private GeneralService generalService;

    @EJB
    IsagUserService isagUserService;

    @Transactional
    @Path("/login")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response login(LoginRoot loginRoot) {
        try {
            // Issue a token for the user
            APIloginDTO token = generalService.authenticate(loginRoot);
            // Return the token on the response
            return Response.ok().entity(token).build();
        } catch (Exception e) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }
    }

    @Transactional
    @Secured
    @Path("/createNewAccount")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public void createNewAccount(CreateNewUserABIDTO dTO) {
        IsagUser isagUser = new IsagUser();
        if (dTO != null && dTO.getCreatedBy() != null) {
            isagUser.setId(dTO.getCreatedBy());
            isagUserService.CreateNewAccount(dTO, isagUser);
        }
    }

}
