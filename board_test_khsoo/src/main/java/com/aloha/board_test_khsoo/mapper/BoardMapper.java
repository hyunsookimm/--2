package com.aloha.board_test_khsoo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.aloha.board_test_khsoo.dto.Board; 

@Mapper
public interface BoardMapper {

    void insertBoard(Board board);

    List<Board> selectBoardList(int offset);

    Board selectBoard(int id);

    void updateBoard(Board board);

    void deleteBoard(int id);
}