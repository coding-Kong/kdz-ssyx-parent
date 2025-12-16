package com.kdz.ssyx.sys.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kdz.ssyx.model.product.SkuAttrValue;

import java.util.List;

/**
 * <p>
 * spu属性值 服务类
 * </p>
 *
 * @author kdz
 * @since 2025-12-15
 */
public interface SkuAttrValueService extends IService<SkuAttrValue> {

    List<SkuAttrValue> findBySkuId(Long skuId);
}
