package com.example.board.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.board.domain.RoleType;
import com.example.board.domain.User;
import com.example.board.repository.UserRepository;


@Service //다른 클래스쪽에서 의존성주입을 하게된다
public class MemberService {

    
	@Autowired
	private UserRepository userRepository;

  
	//컨트롤러에서 회원가입 정보를 받아와서 권한을 부여하고 DB에 삽입해주는 메서드
    @Transactional
	public void insertUser(User user) {
		user.setRole(RoleType.USER);
		
		userRepository.save(user);
	}
	
    //username을 이용해서 DB 조회
    public User getUser(String username) {
    	
    	// select 검색 결과가 있으면 해당 내용이 findUser에 들어가고 없으면 new User()에서 생성된 빈객체가 findUser에 담긴다
    	User findUser = userRepository.findByUsername(username).orElseGet(()->{
    		return new User();
    	});
    	
    	return findUser;
    }
    
    public User updateUser(User user) {  //리턴값이 없어서 void로 
    	User findUser = userRepository.findById(user.getId()).get(); //수정한 내용 받음
    	findUser.setUsername(user.getUsername());
    	findUser.setPassword(user.getPassword());
    	findUser.setEmail(user.getEmail());
    	
    	userRepository.save(findUser);  // 변경한 내용 다시 저장
    	
    	return findUser;
    }
    
    public void deleteUser(int id) {
    	userRepository.deleteById(id);
    }
    
    
}
