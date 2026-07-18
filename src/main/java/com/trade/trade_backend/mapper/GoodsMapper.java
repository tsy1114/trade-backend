package com.trade.trade_backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.trade.trade_backend.entity.Goods;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;

@Mapper
public interface GoodsMapper extends BaseMapper<Goods> {

    // 获取热门商品（按浏览量排序）
    @Select("SELECT * FROM goods WHERE status = 0 AND is_deleted = 0 " +
            "ORDER BY view_count DESC, created_at DESC LIMIT 10")
    List<Goods> selectHotList();

    // 搜索商品（按关键词搜索标题和描述）
    @Select("SELECT * FROM goods WHERE status = 0 AND is_deleted = 0 " +
            "AND (title LIKE CONCAT('%', #{keyword}, '%') " +
            "OR description LIKE CONCAT('%', #{keyword}, '%'))")
    List<Goods> searchGoods(@Param("keyword") String keyword);

    // 增加浏览量
    @Update("UPDATE goods SET view_count = view_count + 1 WHERE id = #{id}")
    void incrementViewCount(@Param("id") Long id);
}