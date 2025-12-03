package com.chen.springboot.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
@ApiModel(description = "商品的详情")
@TableName("item_detail")
@Data
public class ItemDetail {
    @TableId()
    private Long itemId;

    @ApiModelProperty("商品详情")
    private String itemDetail;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("更新时间")
    private Date updateTime;
}
