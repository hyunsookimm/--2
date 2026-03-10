package com.aloha.board_test_khsoo.service;

import java.util.List;

import com.aloha.board_test_khsoo.dto.Board;

  public interface BoardService {

    void write(Board board);

    List<Board> list(int page);

    Board detail(int id);

    void update(Board board);

    void delete(int id);
}
