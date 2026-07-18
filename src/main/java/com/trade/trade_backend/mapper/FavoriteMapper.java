package com.trade.trade_backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.trade.trade_backend.entity.Favorite;
import com.trade.trade_backend.entity.Goods;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface FavoriteMapper extends BaseMapper<Favorite> {

    @Select("SELECT g.* FROM goods g " +
            "INNER JOIN favorite f ON g.id = f.goods_id " +
            "WHERE f.user_id = #{userId} AND g.is_deleted = 0")
    List<Goods> findFavoritesByUserId(Long userId);

    @Select("SELECT COUNT(*) FROM favorite WHERE user_id = #{userId} AND goods_id = #{goodsId}")
    int checkFavorite(Long userId, Long goodsId);
}