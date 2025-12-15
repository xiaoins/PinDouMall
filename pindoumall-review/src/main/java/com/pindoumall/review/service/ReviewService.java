package com.pindoumall.review.service;

import com.pindoumall.review.dto.ReviewCreateDTO;
import com.pindoumall.review.vo.ReviewVO;
import java.util.List;

public interface ReviewService {
    Long create(ReviewCreateDTO dto);
    ReviewVO getById(Long id);
    List<ReviewVO> listByProductId(Long productId);
    List<ReviewVO> listByUserId(Long userId);
    boolean reply(Long id, String replyContent);
    Double getAverageRating(Long productId);
}
