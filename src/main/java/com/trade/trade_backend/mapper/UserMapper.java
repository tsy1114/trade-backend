package com.trade.trade_backend.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.trade.trade_backend.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    @Select("SELECT * FROM user WHERE username = #{username} AND is_deleted = 0")
    User findByUsername(String username);
}