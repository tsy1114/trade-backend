package com.trade.trade_backend.service;

import com.trade.trade_backend.entity.Goods;
import com.trade.trade_backend.mapper.GoodsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.Cacheable;
import java.util.List;

@Service
public class GoodsService {

    @Autowired
    private GoodsMapper goodsMapper;

    @Cacheable(value = "hotGoods", key = "'top10'")
    public List<Goods> getHotGoods() {
        return goodsMapper.selectHotList();
    }

    // 搜索商品
    public List<Goods> searchGoods(String keyword) {
        return goodsMapper.searchGoods(keyword);
    }

    // 根据ID获取商品
    public Goods getById(Long id) {
        return goodsMapper.selectById(id);
    }

    // 增加浏览量
    public void incrementViewCount(Long id) {
        goodsMapper.incrementViewCount(id);
    }
}