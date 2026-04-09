package com.example.usedtradingplatform.mapper;

import com.example.usedtradingplatform.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProductMapper {

    @Select("SELECT * FROM product WHERE id = #{id}")
    Product findById(Long id);

    @Select("SELECT * FROM product WHERE user_id = #{userId}")
    List<Product> findByUserId(Long userId);

    @Insert("INSERT INTO product(title, description, price, user_id, category_id, images, " +
            "`condition`, location, stock, status) " +
            "VALUES(#{title}, #{description}, #{price}, #{userId}, #{categoryId}, #{images}, " +
            "#{condition}, #{location}, #{stock}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Product product);

    @Update("UPDATE product SET title=#{title}, description=#{description}, price=#{price}, " +
            "category_id=#{categoryId}, images=#{images}, `condition`=#{condition}, location=#{location}, " +
            "stock=#{stock}, status=#{status} WHERE id=#{id}")
    int update(Product product);

    @Update("UPDATE product SET view_count = view_count + 1 WHERE id = #{id}")
    int incrementViewCount(Long id);

    @Update("UPDATE product SET favorite_count = favorite_count + 1 WHERE id = #{id}")
    int incrementFavoriteCount(Long id);

    @Select("SELECT * FROM product WHERE status = '在售'")
    List<Product> findAllAvailable();

    @Select("SELECT * FROM product WHERE status = '在售' AND title LIKE CONCAT('%', #{keyword}, '%')")
    List<Product> searchByKeyword(String keyword);

    @Select("SELECT * FROM product WHERE category_id = #{categoryId} AND status = '在售'")
    List<Product> findByCategory(Long categoryId);

    @Select("SELECT * FROM product WHERE status = '在售' LIMIT #{limit}")
    List<Product> findLatest(@Param("limit") int limit);

    @Select("SELECT COUNT(*) FROM product WHERE user_id = #{userId}")
    int countByUserId(Long userId);

    @Select("SELECT COUNT(*) FROM product WHERE user_id = #{userId} AND status = '已售出'")
    int countSoldByUserId(Long userId);
}