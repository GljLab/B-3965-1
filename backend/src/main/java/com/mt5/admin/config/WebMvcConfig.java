package com.mt5.admin.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Autowired
    private AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/api/**")       // 拦截所有 /api 下的请求
                .excludePathPatterns(
                        "/api/admin/login",       // 放行登录
                        "/api/admin/register",    // 放行注册
                        "/api/public/**"         // 如果有公开接口可以放行
                );
    }
}
