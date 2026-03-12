package com.aloha.board_test_khsoo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.aloha.board_test_khsoo.dto.Post; 

@Mapper
public interface PostMapper {

    void insertBoard(Post post);

    List<Post> selectBoardList(int offset);

    Post selectBoard(int id);

    void updateBoard(Post post);

    void deleteBoard(int id);
}