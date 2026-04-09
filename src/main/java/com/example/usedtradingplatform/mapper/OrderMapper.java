package com.example.usedtradingplatform.mapper;

import com.example.usedtradingplatform.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {

    @Select("SELECT * FROM orders WHERE id = #{id}")
    Order findById(Long id);

    @Select("SELECT * FROM orders WHERE orderNo = #{orderNo}")
    Order findByOrderNo(String orderNo);

    @Select("SELECT * FROM orders WHERE buyer_id = #{buyerId}")
    List<Order> findByBuyerId(Long buyerId);

    @Select("SELECT * FROM orders WHERE seller_id = #{sellerId}")
    List<Order> findBySellerId(Long sellerId);

    @Insert("INSERT INTO orders(order_no, product_id, buyer_id, seller_id, total_amount, status, " +
            "receiver_name, receiver_phone, receiver_address, buyer_remark) " +
            "VALUES(#{orderNo}, #{productId}, #{buyerId}, #{sellerId}, #{totalAmount}, #{status}, " +
            "#{receiverName}, #{receiverPhone}, #{receiverAddress}, #{buyerRemark})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);

    @Update("UPDATE orders SET status = #{status}, payTime = #{payTime} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") String status, @Param("payTime") java.time.LocalDateTime payTime);

    @Update("UPDATE orders SET status = '待收货', shipTime = #{shipTime} WHERE id = #{id}")
    int ship(@Param("id") Long id, @Param("shipTime") java.time.LocalDateTime shipTime);

    @Update("UPDATE orders SET status = '已完成', confirmTime = #{confirmTime} WHERE id = #{id}")
    int confirm(@Param("id") Long id, @Param("confirmTime") java.time.LocalDateTime confirmTime);

    @Update("UPDATE orders SET status = '已取消' WHERE id = #{id}")
    int cancel(Long id);

    @Select("SELECT COUNT(*) FROM orders WHERE seller_id = #{sellerId} AND status = '已完成'")
    int countCompletedBySellerId(Long sellerId);
}