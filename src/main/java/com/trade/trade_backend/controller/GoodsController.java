package com.trade.trade_backend.controller;

import com.trade.trade_backend.common.Result;
import com.trade.trade_backend.entity.Goods;
import com.trade.trade_backend.service.GoodsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/goods")
public class GoodsController {

    @Autowired
    private GoodsService goodsService;


    @GetMapping("/hot")
    public Result<List<Goods>> getHotGoods() {
        List<Goods> list = goodsService.getHotGoods();
        return Result.success(list);
    }
    // 获取商品详情
    @GetMapping("/{id}")
    public Result<Goods> getGoodsDetail(@PathVariable Long id) {
        Goods goods = goodsService.getById(id);
        if (goods == null) {
            return Result.error("商品不存在");
        }
        // 增加浏览量
        goodsService.incrementViewCount(id);
        return Result.success(goods);
    }

    // 搜索商品
    @GetMapping("/search")
    public Result<List<Goods>> searchGoods(@RequestParam(required = false) String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return Result.success(goodsService.getHotGoods());
        }
        List<Goods> list = goodsService.searchGoods(keyword.trim());
        return Result.success(list);
    }

    // 商品列表（别名）
    @GetMapping("/list")
    public Result<List<Goods>> getGoodsList() {
        List<Goods> list = goodsService.getHotGoods();
        return Result.success(list);
    }
}
