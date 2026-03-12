package com.aloha.board_test_khsoo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aloha.board_test_khsoo.dto.Post;
import com.aloha.board_test_khsoo.mapper.PostMapper;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostMapper postMapper;

    @Override
    public void insert(Post post) {
        postMapper.insertBoard(post);
    }

    @Override
    public List<Post> list(int page) {

        int offset = (page - 1) * 10;

        return postMapper.selectBoardList(offset);
    }

    @Override
    public Post read(int id) {
        return postMapper.selectBoard(id);
    }

    @Override
    public void update(Post post) {
        postMapper.updateBoard(post);
    }

    @Override
    public void delete(int id) {
        postMapper.deleteBoard(id);
    }
}
