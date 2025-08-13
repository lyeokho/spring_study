package com.example.board.domain;

import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //기본적으로 사용하는 메서드들을 자동으로 만들어준다.
@NoArgsConstructor //기본생성자
@AllArgsConstructor //멤버변수 전부 매개변수로 받는 생성자
@Entity //테이블 자동생성
@Table(name="users")

public class User {

	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private int id; //회원번호
	
	@Column(nullable=false, length=50, unique=true) 
	private String username; //아이디
	
	@Column(length=100)
	private String password; //비밀번호
	
	@Column(nullable=false, length=100)
	private String email;	//이메일
	
	@Enumerated(EnumType.STRING)
	private RoleType role;
	
	@CreationTimestamp
	private Timestamp creatDate;
	
	
	
}
