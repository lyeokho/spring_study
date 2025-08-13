package com.example.board.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.example.board.domain.ResponseDTO;
import com.example.board.domain.User;
import com.example.board.service.MemberService;

import jakarta.servlet.http.HttpSession;



@Controller
public class MemberController {
	
	@Autowired
	private MemberService memberService;
	
	// 요청받으면 회원가입 페이지로 이동 기능
	@GetMapping("/auth/joinpage")
	public String join() {
		
		return "user/joinpage";
	}

	// 요청받으면 회원가입 완료 기능 구현
	@PostMapping("/auth/joinpage")
	@ResponseBody
	public ResponseDTO<?> insertUser(@RequestBody User user) {
		User findUser = memberService.getUser(user.getUsername());
		
		if(findUser.getUsername()==null) {
			
		memberService.insertUser(user);

		return new ResponseDTO<>(HttpStatus.OK.value(), user.getUsername()+ "님 회원가입 완료");
		}else{
			return new ResponseDTO<>(HttpStatus.BAD_REQUEST.value(), user.getUsername()+"님은 이미 가입한 회원입니다.");
		}
	}
	
	
	@PostMapping("/auth/joinpage2")
		public String insertUser2(User user) {
		memberService.insertUser(user);
		
		return "index";
	}
	
	
	@GetMapping("/auth/login")   
		public String login() {
		return "user/login";
	}
	
	
	@PostMapping("/auth/login")
	@ResponseBody //응답객체를 받을때 필요
	public ResponseDTO<?> login(@RequestBody User user, HttpSession session){
		User findUser =memberService.getUser(user.getUsername()); //아이디 있나없나 유무 확인구간
		
		if(findUser.getUsername()==null) {
			return new ResponseDTO<>(HttpStatus.BAD_REQUEST.value(), "잘못된 아이디입니다.");
			
		}else {
			if(user.getPassword().equals(findUser.getPassword())) {
				session.setAttribute("principal", findUser);  //로그인한 사람의 값이 세션에 로그인 정보가 유지된다-보안상 위험하니까 사용자제..
					return new ResponseDTO<>(HttpStatus.OK.value(), findUser.getUsername()+ "님 어서오세요");
					
			}else {
			return new ResponseDTO<>(HttpStatus.BAD_REQUEST.value(), "잘못된 비밀번호입니다.");
		}
	}
}	
	
	@GetMapping("/auth/logout")  //로그아웃 return을 리디렉션으로 하면 주소까지 원래대로 변경됨
	public String logout(HttpSession session) {
		session.invalidate();
		
		return "redirect:/";
	}
	
	@GetMapping("/auth/info")
	public String info(HttpSession session, Model model) {
		
		User principal = (User)session.getAttribute("principal"); //나중에 session에 담긴 정보는 제한적이라고 가정하고 작업
		
		User userInfo = memberService.getUser(principal.getUsername()); //회원정보 페이지에 있을 내용을 가지고 있다
		
		model.addAttribute("info", userInfo);
		
		return "user/info";
	}
	
	@PostMapping("/auth/info")
	@ResponseBody
	public ResponseDTO<?> info(@RequestBody User user, HttpSession session) {
	
		User findUser = memberService.updateUser(user); //유저 매개변수 가지고옴
		
		session.setAttribute("principal", findUser);
		
		return new ResponseDTO<>(HttpStatus.OK.value(), "회원정보 수정 완료");
		
	}

	
	@DeleteMapping("/auth/user")
	@ResponseBody
	public ResponseDTO<?> delete(@RequestParam int id, HttpSession session){
		memberService.deleteUser(id);
		session.invalidate();
		
		return new ResponseDTO<>(HttpStatus.OK.value(), "회원 탈퇴 완료");
		
	}
	

	
}
