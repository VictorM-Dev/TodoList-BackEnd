package com.victor.ListaDeTarefasComUsuario.config;

import com.victor.ListaDeTarefasComUsuario.model.Usuario;
import com.victor.ListaDeTarefasComUsuario.repository.UsuarioRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class Token implements HandlerInterceptor {
    private UsuarioRepository usuarioRepository;
    public Token(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception{
        // Mudei para permitir o CORS do navegador
        if (request.getMethod().equals("OPTIONS")) {
            response.setStatus(HttpServletResponse.SC_OK);
            return true;
        }
        // Apenas isso

        String header = request.getHeader("Authorization");

        if(header == null || !header.startsWith("Bearer ")){
            response.setStatus(401);
            return false;
        }

        String token = header.substring(7);

        try{
            Usuario usuario = usuarioRepository.findByUsuarioToken(token)
                    .orElseThrow(() -> new RuntimeException("Token inválido"));
            usuario.setTarefas(null);
            request.setAttribute("usuario", usuario);
        } catch (Exception e) {
            response.setStatus(401);
            return false;
        }

        return true;
    }
}
