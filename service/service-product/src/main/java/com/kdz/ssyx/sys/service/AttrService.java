package com.kdz.ssyx.sys.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kdz.ssyx.model.product.Attr;

import java.util.List;

/**
 * <p>
 * 商品属性 服务类
 * </p>
 *
 * @author kdz
 * @since 2025-12-15
 */
public interface AttrService extends IService<Attr> {

    //根据属性分组id 获取属性列表
    List<Attr> findByAttrGroupId(Long attrGroupId);
}
