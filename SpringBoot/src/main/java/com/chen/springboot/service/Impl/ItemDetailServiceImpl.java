package com.chen.springboot.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.chen.springboot.entity.ItemDetail;
import com.chen.springboot.mapper.ItemDetailMapper;
import com.chen.springboot.service.ItemDetailService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.Date;

@Service
public class ItemDetailServiceImpl implements ItemDetailService {

    @Resource
    private ItemDetailMapper itemDetailMapper;

    @Override
    public ItemDetail findById(Long id) {
        return itemDetailMapper.selectById(id);
    }

    @Override
    public Page<ItemDetail> getAll(Integer pageNum, Integer pageSize, String search) {
        //新建分页对象
        Page<ItemDetail> page = new Page<>(pageNum, pageSize);
        //新建模糊查询对象,这里有个注意事项，你模糊项查询的对应项不能为null，为null就查不出来
        //LambdaQueryWrapper<User> queryWrapper = Wrappers.<User>lambdaQuery().like(User::getUsername, search);
        LambdaQueryWrapper<ItemDetail> queryWrapper = Wrappers.lambdaQuery();
        // 根据更新日期降序排列
        queryWrapper.orderByDesc(ItemDetail::getUpdateTime);
        if (!search.isEmpty())
            queryWrapper.like(ItemDetail::getItemId,search);
        return itemDetailMapper.selectPage(page, queryWrapper);
    }

    @Override
    public void delete(Long id) {
        itemDetailMapper.deleteById(id);
    }

    @Override
    public void add(ItemDetail itemDetail) {
        Date currDate = new Date();
        itemDetail.setCreateTime(currDate);
        itemDetailMapper.insert(itemDetail);
    }

    @Override
    public void update(ItemDetail itemDetail) {
        itemDetail.setUpdateTime(new Date());
        itemDetailMapper.updateById(itemDetail);
    }

}
