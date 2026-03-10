package com.aloha.board_test_khsoo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aloha.board_test_khsoo.dto.Board;
import com.aloha.board_test_khsoo.mapper.BoardMapper;

@Service
public class BoardServiceImpl implements BoardService {

    @Autowired
    private BoardMapper boardMapper;

    @Override
    public void write(Board board) {
        boardMapper.insertBoard(board);
    }

    @Override
    public List<Board> list(int page) {

        int offset = (page - 1) * 10;

        return boardMapper.selectBoardList(offset);
    }

    @Override
    public Board detail(int id) {
        return boardMapper.selectBoard(id);
    }

    @Override
    public void update(Board board) {
        boardMapper.updateBoard(board);
    }

    @Override
    public void delete(int id) {
        boardMapper.deleteBoard(id);
    }
}
