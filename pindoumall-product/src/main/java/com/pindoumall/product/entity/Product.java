package com.pindoumall.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商品实体类 (SPU)
 *
 * @author PinDou Mall Team
 * @since 2024-12-03
 */
@Data
@TableName("t_product")
public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 商品ID
     */
    @TableId(value = "product_id", type = IdType.AUTO)
    private Long productId;

    /**
     * SPU编码
     */
    private String spuCode;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 分类ID
     */
    private Long categoryId;

    /**
     * 品牌ID
     */
    private Long brandId;

    /**
     * 商家ID
     */
    private Long merchantId;

    /**
     * 售价
     */
    private BigDecimal price;

    /**
     * 原价
     */
    private BigDecimal originalPrice;

    /**
     * 库存数量
     */
    private Integer stock;

    /**
     * 销量
     */
    private Integer salesCount;

    /**
     * 主图URL
     */
    private String mainImage;

    /**
     * 商品图片(JSON数组)
     */
    private String images;

    /**
     * 商品描述
     */
    private String description;

    /**
     * 商品详情(富文本)
     */
    private String detail;

    /**
     * 状态: 1-上架 0-下架
     */
    private Integer status;

    /**
     * 是否支持拼团: 1-是 0-否
     */
    private Integer isGroupBuy;

    /**
     * 拼团价
     */
    private BigDecimal groupPrice;

    /**
     * 成团人数
     */
    private Integer groupNum;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
}
