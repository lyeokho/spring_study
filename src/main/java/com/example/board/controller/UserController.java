package com.example.board.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.board.domain.RoleType;
import com.example.board.domain.User;
import com.example.board.exception.BoardException;
import com.example.board.repository.UserRepository;

@RestController
public class UserController {
	
	@Autowired //'의존성주입'으로 스프링에서 받을수있음
	private UserRepository userRepository; //변수생성

	// 회원가입 구현
	@PostMapping("/user")
	public String insertUser(@RequestBody User user) {
		user.setRole(RoleType.USER); 
		
		userRepository.save(user); 
		
		return user.getUsername() + "회원가입 성공";
	}
	
	// 회원조회(회원의 id를 받아서 정보를 보여주는 기능)
	@GetMapping("/user/{id}")
	public User getUser(@PathVariable int id) {
		
		       // select * from users where id=?     //검색된 결과값이 있으면 결과를 돌려주고 없으면 예외발생 처리해주는 메서드
		User findUser=userRepository.findById(id).orElseThrow(()->{
			return new BoardException(id + "번 회원은 없습니다.");
		});

		return findUser;
	}
	
	// 회원정보 수정
	// 정보를 수정할 회원번호, 아이디, 비밀번호, 이메일을 포함해서 요청하면
	// 요청받은 정보를 이용해서 update 작업이 처리되도록 구현
	
	@PutMapping("/user")
	public String updateUser(@RequestBody User user) {
			//findUser:DB에 저장되어있는 원본 데이터
		User findUser = userRepository.findById(user.getId()).orElseThrow(()->{
			return new BoardException(user.getId() + "번 회원은 없음");
		});
		
		findUser.setUsername(user.getUsername());
		findUser.setPassword(user.getPassword());
		findUser.setEmail(user.getEmail());
		
		userRepository.save(findUser);
		return "회원정보 수정완료";
	}
	
	// 회원정보 삭제
	// 회원정보를 클라이언트에게 받아서 그 번호인 레코드를 삭제
	
	// 기본키를 기준으로 검색문 처리해주는 메서드:findRyId
	// 기본기를 기준으로 검색해서 삭제처리해주는 메서드:deleteById
	@DeleteMapping("user/{id}")
	public String deleteUser(@PathVariable int id) {
		
	userRepository.deleteById(id); //id:삭제할 기본키 값
	
		
		return "삭제 완료";
	}
	
	// 레코드 전체 조회해주는 메서드: findAll (select * from)
	@GetMapping("/user/list")
	public List<User> getUserList() {
		
		List<User> users = userRepository.findAll();
		
		return users;
		
	}
	
	
	
	
	
}
