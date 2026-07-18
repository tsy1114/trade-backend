package com.trade.trade_backend.service;

import com.trade.trade_backend.entity.Favorite;
import com.trade.trade_backend.entity.Goods;
import com.trade.trade_backend.mapper.FavoriteMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteMapper favoriteMapper;

    // 添加收藏
    public boolean addFavorite(Long userId, Long goodsId) {
        // 检查是否已收藏
        int count = favoriteMapper.checkFavorite(userId, goodsId);
        if (count > 0) {
            return false;
        }

        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setGoodsId(goodsId);
        return favoriteMapper.insert(favorite) > 0;
    }

    // 取消收藏
    public boolean cancelFavorite(Long userId, Long goodsId) {
        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setGoodsId(goodsId);
        // 使用条件删除
        return favoriteMapper.delete(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Favorite>()
                        .eq("user_id", userId)
                        .eq("goods_id", goodsId)
        ) > 0;
    }

    // 获取我的收藏
    public List<Goods> getMyFavorites(Long userId) {
        return favoriteMapper.findFavoritesByUserId(userId);
    }
}