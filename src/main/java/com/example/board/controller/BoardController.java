package com.example.board.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class BoardController {

	@GetMapping("/")
	public String index() {
		return "index";  //템플릿에 있는 인덱스파일 불러오기
	}
	
}
