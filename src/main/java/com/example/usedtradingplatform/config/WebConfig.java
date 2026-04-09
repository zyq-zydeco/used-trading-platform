package com.example.usedtradingplatform.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 可以添加登录拦截器
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/profile/**", "/publish/**", "/my-products/**", "/my-orders/**", "/order/**", "/buy/**")
                .excludePathPatterns("/login", "/register", "/", "/products/**", "/product/**", "/css/**", "/js/**");
    }
}