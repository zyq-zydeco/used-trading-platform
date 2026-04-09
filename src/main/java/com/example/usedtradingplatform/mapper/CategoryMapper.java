package com.example.usedtradingplatform.mapper;

import com.example.usedtradingplatform.entity.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CategoryMapper {

    @Select("SELECT * FROM category WHERE id = #{id}")
    Category findById(Long id);

    @Select("SELECT * FROM category WHERE status = 1 ORDER BY sort ASC")
    List<Category> findAll();

    @Select("SELECT * FROM category WHERE parentId = #{parentId} AND status = 1 ORDER BY sort ASC")
    List<Category> findByParentId(Long parentId);

    @Insert("INSERT INTO category(name, parentId, sort, icon) VALUES(#{name}, #{parentId}, #{sort}, #{icon})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Category category);

    @Update("UPDATE category SET name=#{name}, sort=#{sort}, icon=#{icon}, status=#{status} WHERE id=#{id}")
    int update(Category category);
}