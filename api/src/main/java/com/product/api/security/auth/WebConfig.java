package com.product.api.security.auth;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@Slf4j
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private  UserInterceptor userInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry)
    {
        log.info("NATALIE control entered the addInterceptors");
        registry.addInterceptor(userInterceptor);
    }

   /* @Override
    public void addInterceptors(InterceptorRegistry registry)
    {
        registry.addInterceptor(interceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/public/**");
    }*/
}
