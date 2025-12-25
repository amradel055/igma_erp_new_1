/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.dto.IgmaUserDTO;
import com.isag.general.GeneralService;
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
 * @author mac
 */
@Path("/auth")
public class AuthController {
    
    @EJB
    private GeneralService generalService;
    
    @Transactional
    @Path("/loginUser")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response login(IgmaUserDTO user) {
        try {
            // Issue a token for the user
            IgmaUserDTO token = generalService.authenticateUserForApi(user.getUserCode() , user.getPassword());
            // Return the token on the response
            return Response.ok().entity(token).build();
        } catch (Exception e) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }
    }
    
}
