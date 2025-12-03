package com.chen.springboot.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.chen.springboot.entity.UserAdvice;

/**
 * @Author Chen
 * @Date 2024/12/19 13:39
 */
public interface CustomerService {

    /**
     *
     * @param userAdvice 用户建议收集
     */
    void addAdvice(UserAdvice userAdvice);

    /**
     *获取建议
     */
    Page<UserAdvice> getAdvice(Integer pageNum, Integer pageSize,String search);

    /**
     *
     * @param id 删除建议
     */
    void deleteAdvice(Integer id);
}
