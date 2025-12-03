package com.chen.springboot.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.chen.springboot.entity.Address;

/**
 * @Author Chen
 * @Date 2024/12/18 20:41
 */
public interface AddressService {
    /**
     * 通过 userid 来查询所有地址
     */
    Page<Address> getPage(Integer pageNum,Integer pageSize,Integer userId);

    /**
     * 新增地址
     */
    void add(Address address);

    /**
     * 删除单个地址
     */
    void deleteByPath(Integer id);

    /**
     * 删除所有地址
     */
    void deleteAll();

    /**
     * 更新地址
     */
    void update(Address address);

    /**
     * 更新地址状态
     */
    void updateById(Integer id,Integer userId);

    /**
     * 查询选择的地址
     */
    String getOne(Integer userId);
}
