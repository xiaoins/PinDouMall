package com.pindoumall.review.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pindoumall.common.exception.BusinessException;
import com.pindoumall.review.dto.ReviewCreateDTO;
import com.pindoumall.review.entity.Review;
import com.pindoumall.review.mapper.ReviewMapper;
import com.pindoumall.review.service.ReviewService;
import com.pindoumall.review.vo.ReviewVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewMapper reviewMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(ReviewCreateDTO dto) {
        Review review = new Review();
        BeanUtils.copyProperties(dto, review);
        reviewMapper.insert(review);
        log.info("创建评价成功, productId: {}", dto.getProductId());
        return review.getId();
    }

    @Override
    public ReviewVO getById(Long id) {
        Review review = reviewMapper.selectById(id);
        return convertToVO(review);
    }

    @Override
    public List<ReviewVO> listByProductId(Long productId) {
        List<Review> reviews = reviewMapper.selectList(
                new LambdaQueryWrapper<Review>()
                        .eq(Review::getProductId, productId)
                        .orderByDesc(Review::getCreateTime)
        );
        return reviews.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public List<ReviewVO> listByUserId(Long userId) {
        List<Review> reviews = reviewMapper.selectList(
                new LambdaQueryWrapper<Review>()
                        .eq(Review::getUserId, userId)
                        .orderByDesc(Review::getCreateTime)
        );
        return reviews.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean reply(Long id, String replyContent) {
        Review review = reviewMapper.selectById(id);
        if (review == null) {
            throw new BusinessException("评价不存在");
        }
        review.setReplyContent(replyContent);
        review.setReplyTime(LocalDateTime.now());
        return reviewMapper.updateById(review) > 0;
    }

    @Override
    public Double getAverageRating(Long productId) {
        List<Review> reviews = reviewMapper.selectList(
                new LambdaQueryWrapper<Review>().eq(Review::getProductId, productId)
        );
        if (reviews.isEmpty()) return 5.0;
        return reviews.stream().mapToInt(Review::getRating).average().orElse(5.0);
    }

    private ReviewVO convertToVO(Review review) {
        if (review == null) return null;
        ReviewVO vo = new ReviewVO();
        BeanUtils.copyProperties(review, vo);
        return vo;
    }
}
