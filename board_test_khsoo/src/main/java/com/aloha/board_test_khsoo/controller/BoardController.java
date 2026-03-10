package com.aloha.board_test_khsoo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.aloha.board_test_khsoo.dto.Board;
import com.aloha.board_test_khsoo.service.BoardService;

@Controller
@RequestMapping("/board")
public class BoardController {

    @Autowired
    private BoardService boardService;

    // 게시글 목록
    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int page, Model model) {

        model.addAttribute("list", boardService.list(page));
        model.addAttribute("page", page);

        return "board/list";
    }

    // 글 작성 페이지
    @GetMapping("/write")
    public String writePage() {
        return "board/write";
    }

    // 글 작성 처리
    @PostMapping("/write")
    public String write(Board board) {

        boardService.write(board);

        return "redirect:/board/list";
    }

    // 게시글 상세보기
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable int id, Model model) {

        model.addAttribute("board", boardService.detail(id));

        return "board/detail";
    }

    // 수정 페이지
    @GetMapping("/update/{id}")
    public String updatePage(@PathVariable int id, Model model) {

        model.addAttribute("board", boardService.detail(id));

        return "board/update";
    }

    // 수정 처리
    @PostMapping("/update")
    public String update(Board board) {

        boardService.update(board);

        return "redirect:/board/detail/" + board.getId();
    }

    // 삭제
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {

        boardService.delete(id);

        return "redirect:/board/list";
    }
}