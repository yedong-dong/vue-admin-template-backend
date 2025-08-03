package com.mystudy.helloworld01.config;

import com.mystudy.helloworld01.interceptor.LoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor()).addPathPatterns("/**");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 配置静态资源映射，使上传的图片可以通过 /upload/** 访问
        registry.addResourceHandler("/upload/**")
                .addResourceLocations("file:upload/");
        
        // 如果使用相对路径，也可以这样配置
        // registry.addResourceHandler("/upload/**")
        //         .addResourceLocations("classpath:/static/upload/");
    }
}
