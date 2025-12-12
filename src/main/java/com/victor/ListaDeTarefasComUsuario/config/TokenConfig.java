package com.victor.ListaDeTarefasComUsuario.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class TokenConfig implements WebMvcConfigurer {
    private Token token;
    public TokenConfig(Token token){
        this.token = token;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(token).addPathPatterns("/tarefas/privado/**");
        registry.addInterceptor(token).addPathPatterns("/usuario/privado/**");
    }
}
