package com.mycompany.projetomuseu.servico;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {"/*"})
public class AuthFilter implements Filter {

    public AuthFilter() {
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        String path = httpRequest.getRequestURI().substring(httpRequest.getContextPath().length());

        /*Páginas que podem ser acessadas sem login.*/
        boolean recursoPublico = path.equals("/")
                || path.isEmpty()
                || path.equalsIgnoreCase("/index.jsp")
                || path.equalsIgnoreCase("/login.jsp")
                || path.equalsIgnoreCase("/CadastroUsuario.jsp")
                || path.equalsIgnoreCase("/RecuperarSenha.jsp")
                || path.equalsIgnoreCase("/RedefinirSenha.jsp")
                || path.equalsIgnoreCase("/Menu.jsp")
                || path.equalsIgnoreCase(WebConstante.BASE_PATH + "/LoginControlador")
                || path.equalsIgnoreCase(WebConstante.BASE_PATH + "/RecuperacaoSenhaControlador")
                || path.startsWith("/css/")
                || path.startsWith("/imagens/");

        if (recursoPublico) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = httpRequest.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
