package com.chen.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.chen.springboot.entity.Order;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

public interface OrderMapper extends BaseMapper<Order> {

    @Update("update t_order set state = #{state},payment_time=#{payTime} where order_no=#{tradeNo}")
    void updateState(@Param("tradeNo") String tradeNo,@Param("state") int state,@Param("payTime") String payTime);

    @Update("update t_order set state = 5,end_time = #{endTime} where id = #{orderId}")
    int updateReceiptState(@Param("orderId") int orderId,@Param("endTime") String endTime);
}
