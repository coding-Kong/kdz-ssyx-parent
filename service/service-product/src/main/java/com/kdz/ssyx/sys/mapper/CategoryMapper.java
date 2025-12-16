package com.kdz.ssyx.sys.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kdz.ssyx.model.product.Category;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 商品三级分类 Mapper 接口
 * </p>
 *
 * @author kdz
 * @since 2025-12-15
 */

@Mapper
public interface CategoryMapper extends BaseMapper<Category> {

}
