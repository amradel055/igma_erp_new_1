/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author ahmed
 */
public class ReviewData implements Serializable {

    private BigDecimal starAverage;
    private List<ReviewDTO> reviewDTOList;

    /**
     * @return the starAverage
     */
    public BigDecimal getStarAverage() {
        return starAverage;
    }

    /**
     * @param starAverage the starAverage to set
     */
    public void setStarAverage(BigDecimal starAverage) {
        this.starAverage = starAverage;
    }

    /**
     * @return the reviewDTOList
     */
    public List<ReviewDTO> getReviewDTOList() {
        return reviewDTOList;
    }

    /**
     * @param reviewDTOList the reviewDTOList to set
     */
    public void setReviewDTOList(List<ReviewDTO> reviewDTOList) {
        this.reviewDTOList = reviewDTOList;
    }

}
