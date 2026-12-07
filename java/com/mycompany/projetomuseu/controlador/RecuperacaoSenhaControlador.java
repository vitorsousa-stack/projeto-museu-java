package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.RecuperacaoSenhaDao;
import com.mycompany.projetomuseu.modelo.dao.UsuarioDao;
import com.mycompany.projetomuseu.modelo.entidade.RecuperacaoSenha;
import com.mycompany.projetomuseu.modelo.entidade.Usuario;
import com.mycompany.projetomuseu.servico.EmailServico;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.mail.MessagingException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.UUID;

@WebServlet(WebConstante.BASE_PATH + "/RecuperacaoSenhaControlador")
public class RecuperacaoSenhaControlador extends HttpServlet {

    private UsuarioDao usuarioDao;
    private RecuperacaoSenhaDao recuperacaoDao;

    @Override
    public void init() throws ServletException {
        usuarioDao = new UsuarioDao();
        recuperacaoDao = new RecuperacaoSenhaDao();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String opcao = request.getParameter("opcao");
        if (opcao == null) {
            opcao = "";
        }
        switch (opcao) {
            case "solicitar":
                solicitarRecuperacao(request, response);
                break;
            case "redefinir":
                redefinirSenha(request, response);
                break;
            default:
                response.getWriter().println("Opção inválida: " + opcao);
                break;
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String opcao = request.getParameter("opcao");
        if ("validarToken".equals(opcao)) {
            validarToken(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
        }
    }

    protected void solicitarRecuperacao(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        Usuario usuario = usuarioDao.buscarUsuarioPorEmail(email);
        if (usuario == null) {
            request.setAttribute("mensagem", "E-mail não encontrado.");
            request.getRequestDispatcher("/RecuperarSenha.jsp").forward(request, response);
            return;
        }
        
        // Invalida tokens anteriores desse mesmo usuário
        recuperacaoDao.invalidarTokensAnteriores(usuario.getId());
        
        // UUID cria um token aleatório
        String token = UUID.randomUUID().toString();
        
        // Token válido por 30 minutos
        LocalDateTime validade = LocalDateTime.now().plusMinutes(30);
        
        boolean salvou = recuperacaoDao.salvarToken(usuario.getId(), token, validade);
        if (!salvou) {
            request.setAttribute("mensagem", "Não foi possível gerar o token de recuperação.");
            request.getRequestDispatcher("/RecuperarSenha.jsp").forward(request, response);
            return;
        }
        
        String tokenCodificado = URLEncoder.encode(token, StandardCharsets.UTF_8);
        String scheme = request.getHeader("X-Forwarded-Proto") != null ? request.getHeader("X-Forwarded-Proto") : request.getScheme();
        String link = scheme + "://" + request.getServerName() + request.getContextPath() + WebConstante.BASE_PATH + "/RecuperacaoSenhaControlador?opcao=validarToken&token=" + tokenCodificado;
        
        try {
            EmailServico.enviarEmailRecuperacao(usuario.getEmail(), link);
            request.setAttribute("mensagem", "O link de recuperação foi enviado para seu e-mail.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } catch (MessagingException e) {
            e.printStackTrace();
            request.setAttribute("token", token);
            request.setAttribute("mensagem", "Token validado! Defina sua nova senha abaixo.");
            request.getRequestDispatcher("/RedefinirSenha.jsp").forward(request, response);
        }
    }

    protected void validarToken(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String token = request.getParameter("token");
        RecuperacaoSenha recuperacao = recuperacaoDao.buscarTokenValido(token);
        if (recuperacao == null) {
            request.setAttribute("mensagem", "O link de recuperação é inválido, expirou ou já foi utilizado.");
            request.getRequestDispatcher("/RecuperarSenha.jsp").forward(request, response);
            return;
        }
        request.setAttribute("token", token);
        request.getRequestDispatcher("/RedefinirSenha.jsp").forward(request, response);
    }

    protected void redefinirSenha(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String token = request.getParameter("token");
        String novaSenha = request.getParameter("novaSenha");
        String confirmarSenha = request.getParameter("confirmarSenha");
        
        if (novaSenha == null || novaSenha.trim().isEmpty()) {
            request.setAttribute("mensagem", "Informe a nova senha.");
            request.setAttribute("token", token);
            request.getRequestDispatcher("/RedefinirSenha.jsp").forward(request, response);
            return;
        }
        
        if (!novaSenha.equals(confirmarSenha)) {
            request.setAttribute("mensagem", "As senhas informadas não são iguais.");
            request.setAttribute("token", token);
            request.getRequestDispatcher("/RedefinirSenha.jsp").forward(request, response);
            return;
        }
        
        RecuperacaoSenha recuperacao = recuperacaoDao.buscarTokenValido(token);
        if (recuperacao == null) {
            request.setAttribute("mensagem", "Token inválido, expirado ou já utilizado.");
            request.getRequestDispatcher("/RecuperarSenha.jsp").forward(request, response);
            return;
        }
        
        boolean atualizou = usuarioDao.atualizarSenha(recuperacao.getUsuarioId(), novaSenha);
        if (atualizou) {
            recuperacaoDao.invalidarToken(token);
            request.setAttribute("mensagem", "Senha alterada com sucesso! Faça o login com a nova senha.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } else {
            request.setAttribute("mensagem", "Não foi possível alterar a senha.");
            request.setAttribute("token", token);
            request.getRequestDispatcher("/RedefinirSenha.jsp").forward(request, response);
        }
    }
}
