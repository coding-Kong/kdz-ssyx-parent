package com.kdz.ssyx.sys.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kdz.ssyx.model.product.SkuImage;

import java.util.List;

/**
 * <p>
 * 商品图片 服务类
 * </p>
 *
 * @author kdz
 * @since 2025-12-15
 */
public interface SkuImageService extends IService<SkuImage> {

    List<SkuImage> findBySkuId(Long skuId);
}
