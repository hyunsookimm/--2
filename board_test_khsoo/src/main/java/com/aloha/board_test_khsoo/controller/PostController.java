package com.aloha.board_test_khsoo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.aloha.board_test_khsoo.dto.Post;
import com.aloha.board_test_khsoo.service.PostService;

@Controller
@RequestMapping("/post")
public class PostController {

    @Autowired
    private PostService postService;

    // 게시글 목록
    @GetMapping("/index")
    public String list(@RequestParam(defaultValue = "1") int page, Model model) {

        model.addAttribute("list", postService.list(page));
        model.addAttribute("page", page);

        return "post/index";
    }

    // 글 작성 페이지
    @GetMapping("/insert")
    public String insertPage() {
        return "post/insert";
    }

    // 글 작성 처리
    @PostMapping("/insert")
    public String insert(Post post) {

        postService.insert(post);

        return "redirect:/post/index";
    }

    // 게시글 상세보기
    @GetMapping("/read/{id}")
    public String read(@PathVariable int id, Model model) {

        model.addAttribute("post", postService.read(id));

        return "post/read";
    }

    // 수정 페이지
    @GetMapping("/update/{id}")
    public String updatePage(@PathVariable int id, Model model) {

        model.addAttribute("post", postService.read(id));

        return "post/update";
    }

    // 수정 처리
    @PostMapping("/update")
    public String update(Post post) {

        postService.update(post);

        return "redirect:/post/read/" + post.getId();
    }

    // 삭제
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {

        postService.delete(id);

        return "redirect:/post/index";
    }
}