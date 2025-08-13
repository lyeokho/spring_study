package com.example.board.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;



//로그인을 해야 메인으로 가면서 다음 작업을 할수있다, 로그인 틀리면 계속 페이지에 머물러있게된다


@Configuration
public class WebConfig implements WebMvcConfigurer{

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
	
		registry.addInterceptor(new AuthIntercepter())
				.addPathPatterns("/");
		
	}  

	
	
}
