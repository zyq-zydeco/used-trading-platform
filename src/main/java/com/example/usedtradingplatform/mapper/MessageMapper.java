package com.example.usedtradingplatform.mapper;

import com.example.usedtradingplatform.entity.Message;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MessageMapper {

    @Select("SELECT * FROM message WHERE id = #{id}")
    Message findById(Long id);

    @Select("SELECT * FROM message WHERE fromUserId = #{userId} OR toUserId = #{userId}")
    List<Message> findByUserId(Long userId);

    @Select("SELECT * FROM message WHERE toUserId = #{userId} AND isRead = 0")
    List<Message> findUnreadByUserId(Long userId);

    @Insert("INSERT INTO message(fromUserId, toUserId, productId, content) " +
            "VALUES(#{fromUserId}, #{toUserId}, #{productId}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Message message);

    @Update("UPDATE message SET isRead = 1 WHERE id = #{id}")
    int markAsRead(Long id);

    @Select("SELECT COUNT(*) FROM message WHERE toUserId = #{userId} AND isRead = 0")
    int countUnread(Long userId);
}