/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import com.isag.dto.ReviewDTO;
import com.isag.dto.ReviewData;
import com.isag.entity.IsagUser;
import java.math.BigDecimal;
import java.util.List;
import javax.ejb.Remote;

/**
 *
 * @author hq002
 */
@Remote
public interface ReviewService {

    public ReviewDTO save(ReviewDTO reviewDTO, IsagUser isagUser);

    public List<ReviewDTO> getReviewDtoByitem(Integer ItemId);

    public BigDecimal getReviewAverageByItem(Integer itemId);

    public ReviewData getReviewDtoAndAverage(Integer ItemId);

}
