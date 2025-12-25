/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.rest;

import com.isag.businessservice.PathService;
import com.isag.businessservice.ResItemService;
import com.isag.businessservice.ReviewService;
import com.isag.config.Secured;
import com.isag.dto.ResItemDTO;
import com.isag.dto.ReviewDTO;
import com.isag.dto.ReviewData;
import java.io.File;
import java.nio.file.Files;
import javax.ejb.EJB;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.transaction.Transactional;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/restaurantItem")
public class RestaurantItemController {

    @EJB
    private ResItemService resItemService;
    @EJB
    private PathService pathService;
    @EJB
    private ServletContext context;
    @EJB
    ReviewService reviewService;

//    @Transactional
//    @Path("/serial")
//    @POST
//    @Produces(MediaType.APPLICATION_JSON)
//    @Consumes(MediaType.APPLICATION_JSON)
//    public ResItemDTO getResItemById(Integer serial, Integer id) {
//        ResItemDTO resItemDTO = resItemService.getResItemDTOById(id, serial);
//        if (resItemDTO != null && resItemDTO.getImage() != null && !resItemDTO.getImage().isEmpty()) {
////            resItemDTO.setImgUrl(context.getContextPath().concat("/restaurantItem/itemImage/").concat(resItemDTO.getImage()));
//        }
//        return resItemDTO;
//    }


    @Transactional
    @Path("/itemImage/{imageName}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public void getResItemImage(@PathParam("imageName") String imageName, HttpServletRequest request, HttpServletResponse response) {
        try {
            String OS = System.getProperty("os.name").toLowerCase();
            String path = "";
            if ((OS.indexOf("nix") >= 0 || OS.indexOf("nux") >= 0 || OS.indexOf("aix") > 0)) {
                path = pathService.findPathbyTypeId(1, 1);
            } else if ((OS.indexOf("win") >= 0)) {
                path = pathService.findPathbyTypeId(1, 0);
            } else if ((OS.indexOf("mac") >= 0)) {
                path = pathService.findPathbyTypeId(1, 2);
            }
            File file = new File(path, imageName);
            response.setHeader("Content-Type", request.getServletContext().getMimeType(imageName));
            response.setHeader("Content-Length", String.valueOf(file.length()));
            response.setHeader("Content-Disposition", "inline; filename=\"" + imageName + "\"");
            Files.copy(file.toPath(), response.getOutputStream());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Transactional
    @Secured
    @Path("/getAverageAndReviewByItemId")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public ReviewData getAverageAndReviewByItemId(ReviewDTO dTO) {
        return this.reviewService.getReviewDtoAndAverage(dTO.getItemId());
    }

    @Transactional
    @Secured
    @Path("/testImage")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public ResItemDTO testImage(ResItemDTO dTO) {
        ResItemDTO resItemDTO = resItemService.getResItemDTOById(dTO.getId(), dTO.getIndex());
         if (resItemDTO != null && resItemDTO.getImage() != null && !resItemDTO.getImage().isEmpty()) {
            resItemDTO.setImgUrl(("/restaurantItem/itemImage/").concat(resItemDTO.getImage()));
        }
        return resItemDTO;
    }

}
