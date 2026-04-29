package com.zhihui.elderly.mapper;

import com.zhihui.elderly.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 管理员Mapper接口
 */
@Mapper
public interface AdminMapper {

    /**
     * 根据用户名查询管理员（用于登录）
     */
    Admin selectByUsername(@Param("username") String username);

    /**
     * 根据ID查询管理员
     */
    Admin selectById(@Param("id") Integer id);

    /**
     * 查询最大ID（用于生成admin_no）
     */
    Integer selectMaxId();

    /**
     * 插入新管理员（用于注册）
     */
    int insert(Admin admin);

    /**
     * 更新管理员信息
     */
    int update(Admin admin);

    /**
     * 根据ID删除管理员
     */
    int deleteById(@Param("id") Integer id);

    /**
     * 更新登录信息
     */
    int updateLoginInfo(@Param("id") Integer id, @Param("ip") String ip);

    /**
     * 查询所有管理员
     */
    List<Admin> selectAll();

    /**
     * 检查用户名是否存在
     */
    int checkUsernameExist(@Param("username") String username);
}