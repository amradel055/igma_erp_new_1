/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.core.GenericDAO;
import com.isag.dto.ReviewDTO;
import com.isag.dto.ReviewData;
import com.isag.entity.InvOrganizationSite;
import com.isag.entity.InvPurchaseInvoiceDetail;
import com.isag.entity.IsagUser;
import com.isag.entity.Review;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.ejb.Stateless;

@Stateless
public class ReviewServiceImple implements ReviewService {

    @EJB
    private GenericDAO dao;

    @Override
    public ReviewDTO save(ReviewDTO reviewDTO , IsagUser isagUser) {
        Review review = mapToEntity(reviewDTO , isagUser);
        review = dao.updateEntity(review);
        return mapTODTO(review);
    }

    private List<ReviewDTO> returnListDTO(List<Review> list) {
        List<ReviewDTO> reviewDTOList = new ArrayList<>();
        for (Review entity : list) {
            reviewDTOList.add(mapTODTO(entity));
        }
        return reviewDTOList;
    }

    public ReviewDTO mapTODTO(Review entity) {

        return initMapToDTO(entity);
    }

    private ReviewDTO initMapToDTO(Review entity) {
        ReviewDTO dTO = new ReviewDTO();
        dTO.setIndex(entity.getId());
        dTO.setId(entity.getId());
        dTO.setItemId(entity.getItemId());
        dTO.setInvOrganizationId(entity.getInvOrganizationId() != null ? entity.getInvOrganizationId().getId() : null);
        dTO.setReviewText(entity.getReviewText());
        dTO.setCustomerName(entity.getInvOrganizationId() != null ? entity.getInvOrganizationId().getName() : null);
        dTO.setReviewStars(entity.getReviewStars());
        dTO.setReviewDate(entity.getReviewDate());
        return dTO;
    }

//    public Review mapToEntity(ReviewDTO dTO) {
//
//        Review entity = new Review();
//
//        entity.setItemId(dTO.getItemId());
//        if (dTO.getInvOrganizationId() != null) {
//            InvOrganizationSite invOrganizationSite = new InvOrganizationSite();
//            invOrganizationSite.setId(dTO.getInvOrganizationId());
//            entity.setInvOrganizationId(invOrganizationSite);
//        }
//        entity.setReviewText(dTO.getReviewText());
//        entity.setReviewStars(dTO.getReviewStars());
//        entity.setReviewDate(dTO.getReviewDate());
//        entity.setBranchId(dTO.getBranchId());
//
//        return entity;
//    }
    
     public Review mapToEntity(ReviewDTO dTO, IsagUser igmaUser) {

        Review entity = new Review();

        if (dTO.getDetailId() != null) {
            InvPurchaseInvoiceDetail invPurchaseInvoiceDetail = new InvPurchaseInvoiceDetail();
            invPurchaseInvoiceDetail.setId(dTO.getDetailId());
            entity.setDetailId(invPurchaseInvoiceDetail);
        }
        
            entity.setItemId(dTO.getItemId());
        

        if (dTO.getInvOrganizationId() != null) {
            InvOrganizationSite invOrganizationSite = new InvOrganizationSite();
            invOrganizationSite.setId(dTO.getInvOrganizationId());
            entity.setInvOrganizationId(invOrganizationSite);
        }
        entity.setReviewText(dTO.getReviewText());
        entity.setReviewStars(dTO.getReviewStars());
        entity.setReviewDate(dTO.getReviewDate());

        if (dTO.getId() == null) {
            entity.setCreatedBy(igmaUser);
            entity.setCreationDate(new Date());

        } else {
            IsagUser igmaUser1 = new IsagUser();
            igmaUser1.setId(dTO.getCreatedBy());
            entity.setCreatedBy(igmaUser1);
            entity.setCreationDate(dTO.getCreatedDate());
            entity.setId(dTO.getId());
            entity.setModificationDate(new Date());
            entity.setModifiedBy(igmaUser);
        }
        entity.setBranchId(igmaUser.getBranchId().getId());
        entity.setCompanyId(igmaUser.getCompanyId());

        return entity;
    }

    @Override
    public List<ReviewDTO> getReviewDtoByitem(Integer ItemId) {
        Map<String, Object> params = new HashMap<>();
        params.put("ItemId", ItemId);
        List<Review> reviewList = dao.findListByQuery("SELECT g from Review g WHERE g.itemId =:itemId  ", params);
        return returnListDTO(reviewList);

    }

    @Override
    public BigDecimal getReviewAverageByItem(Integer itemId) {
        Map<String, Object> params = new HashMap<>();
        params.put("itemId", itemId);
        BigDecimal revieAvg = dao.findEntityByQuery("SELECT avg(g.reviewStars) from Review g WHERE g.itemId.id =:itemId");
        return revieAvg;
    }
    
    @Override
     public ReviewData getReviewDtoAndAverage(Integer ItemId) {
        ReviewData reviewData = new ReviewData();
        List<ReviewDTO> reviewList =getReviewDtoByitem(ItemId);
        BigDecimal reviewStare = getReviewAverageByItem(ItemId);
        reviewData.setStarAverage(reviewStare);
        reviewData.setReviewDTOList(reviewList);
        return reviewData;
    }
    
}
