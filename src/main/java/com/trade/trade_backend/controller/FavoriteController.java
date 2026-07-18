package com.trade.trade_backend.controller;

import com.trade.trade_backend.common.Result;
import com.trade.trade_backend.entity.Favorite;
import com.trade.trade_backend.service.FavoriteService;
import com.trade.trade_backend.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/favorite")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @Autowired
    private JwtUtil jwtUtil;

    // 添加收藏
    @PostMapping("/add")
    public Result<String> addFavorite(@RequestBody Map<String, Long> params,
                                      @RequestHeader("Authorization") String token) {
        try {
            // 从 token 获取用户 ID
            Long userId = jwtUtil.getUserId(token.substring(7));
            Long goodsId = params.get("goodsId");

            boolean success = favoriteService.addFavorite(userId, goodsId);
            if (success) {
                return Result.success("收藏成功");
            } else {
                return Result.error("已收藏该商品");
            }
        } catch (Exception e) {
            return Result.error("收藏失败：" + e.getMessage());
        }
    }

    // 取消收藏
    @DeleteMapping("/cancel")
    public Result<String> cancelFavorite(@RequestBody Map<String, Long> params,
                                         @RequestHeader("Authorization") String token) {
        try {
            Long userId = jwtUtil.getUserId(token.substring(7));
            Long goodsId = params.get("goodsId");

            boolean success = favoriteService.cancelFavorite(userId, goodsId);
            if (success) {
                return Result.success("取消收藏成功");
            } else {
                return Result.error("取消收藏失败");
            }
        } catch (Exception e) {
            return Result.error("取消收藏失败：" + e.getMessage());
        }
    }

    // 获取我的收藏
    @GetMapping("/my")
    public Result<Object> getMyFavorites(@RequestHeader("Authorization") String token) {
        try {
            Long userId = jwtUtil.getUserId(token.substring(7));
            return Result.success(favoriteService.getMyFavorites(userId));
        } catch (Exception e) {
            return Result.error("获取收藏列表失败");
        }
    }
}