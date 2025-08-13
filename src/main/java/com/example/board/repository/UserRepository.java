package com.example.board.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.board.domain.User;
import java.util.Optional;



@Repository                                       //클래스이름, 기본키필드 자료형
public interface UserRepository extends JpaRepository<User, Integer> {

//추상메서드 
	   Optional<User> findByUsername(String username);

}
	