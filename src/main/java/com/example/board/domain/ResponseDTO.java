package com.example.board.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// 회원가입 응답 받는 페이지

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseDTO<T> {

	private int status; //상태코드
	private T data; //응답데이터
	
}
