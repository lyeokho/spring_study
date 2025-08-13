package com.example.board.config;

import org.springframework.web.servlet.HandlerInterceptor;

import com.example.board.domain.User;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;



// 로그인
public class AuthIntercepter implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
	
		HttpSession session = request.getSession();
		
		User principal = (User)session.getAttribute("principal");
	
		if(principal == null) {  //로그안하면 다시 로그인페이지
			response.sendRedirect("/auth/login");
		}
		return true; // 로그인되면 다음 작동될수있게
	}
	
	
}
