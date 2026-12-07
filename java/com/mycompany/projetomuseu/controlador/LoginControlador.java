package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.UsuarioDao;
import com.mycompany.projetomuseu.modelo.entidade.Usuario;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet(WebConstante.BASE_PATH + "/LoginControlador")
public class LoginControlador extends HttpServlet {

    private UsuarioDao usuarioDao;

    @Override
    public void init() throws ServletException {
        usuarioDao = new UsuarioDao();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String opcao = request.getParameter("opcao");
        if (opcao == null) {
            opcao = "";
        }
        switch (opcao) {
            case "login":
                login(request, response);
                break;
            case "cadastrar":
                cadastrar(request, response);
                break;
            default:
                response.getWriter().println("Opção inválida: " + opcao);
                break;
        }
    }

    protected void login(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Verifica se os campos foram preenchidos
        if (username == null || username.trim().isEmpty()) {
            request.setAttribute("mensagem", "Informe o nome de usuário.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);

            return;
        }

        if (password == null || password.trim().isEmpty()) {
            request.setAttribute("mensagem", "Informe a senha.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);

            return;
        }

        // Busca o usuário no banco
        Usuario usuario = usuarioDao.buscarUsuarioPorNomeUsuario(username);

        // Usuário não existe
        if (usuario == null) {
            request.setAttribute("mensagem", "Usuário incorreto ou não cadastrado.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);

            return;
        }

        // Usuário existe, agora verifica a senha
        if (!BCrypt.checkpw(password, usuario.getSenhaHash())) {
            request.setAttribute("mensagem", "Senha incorreta.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);

            return;
        }

        // Usuário e senha estão corretos
        HttpSession session = request.getSession();
        session.setAttribute("user", usuario.getUsuario());
        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty() || email == null || email.trim().isEmpty()) {
            request.setAttribute("mensagem", "Preencha todos os campos.");
            request.getRequestDispatcher("/CadastroUsuario.jsp").forward(request, response);

            return;
        }

        if (usuarioDao.nomeUsuarioExiste(username)) {
            request.setAttribute("mensagem", "Esse nome de usuário já está cadastrado.");
            request.getRequestDispatcher("/CadastroUsuario.jsp").forward(request, response);

            return;
        }

        if (usuarioDao.emailExiste(email)) {
            request.setAttribute("mensagem", "Esse e-mail já está cadastrado.");
            request.getRequestDispatcher("/CadastroUsuario.jsp").forward(request, response);

            return;
        }

        boolean cadastrou = usuarioDao.registrarUsuario(username, password, email);
        if (cadastrou) {
            request.setAttribute("mensagem", "Usuário cadastrado com sucesso! Agora faça o login.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } else {
            request.setAttribute("mensagem", "Não foi possível cadastrar o usuário.");
            request.getRequestDispatcher("/CadastroUsuario.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        logout(request, response);
    }

    protected void logout(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        request.setAttribute("mensagem", "Sessão encerrada com sucesso.");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
        dispatcher.forward(request, response);
    }
}
