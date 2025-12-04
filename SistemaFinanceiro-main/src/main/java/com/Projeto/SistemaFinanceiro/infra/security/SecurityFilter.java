package com.Projeto.SistemaFinanceiro.infra.security;

import com.Projeto.SistemaFinanceiro.domain.usuario.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    // 1. Injetar o TokenService e o Repository
    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository repository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException{

        var tokenJWT = recuperarToken(request);

        if (tokenJWT != null) {
            // 2. Valida o token e recupera o login (subject)
            var subject = tokenService.getSubject(tokenJWT);

            // 3. Busca o usuário no banco
            var usuario = repository.findByLogin(subject);

            // 4. Autentica o usuário no Spring Security
            var authentication = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }

        // Permite que a requisição siga para o próximo filtro/controller
        filterChain.doFilter(request, response);
    }

    private String recuperarToken(HttpServletRequest request) {
        var authorizationHeader = request.getHeader("Authorization");

        if (authorizationHeader != null) {
            // Remove o prefixo "Bearer "
            return authorizationHeader.replace("Bearer ", "");
        }
        return null;
    }
}