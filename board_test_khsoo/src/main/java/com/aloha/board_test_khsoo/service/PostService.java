package com.aloha.board_test_khsoo.service;

import java.util.List;

import com.aloha.board_test_khsoo.dto.Post;

  public interface PostService {

    void insert(Post post);

    List<Post> list(int page);

    Post read(int id);

    void update(Post post);

    void delete(int id);
}
