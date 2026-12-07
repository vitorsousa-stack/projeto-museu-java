package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.VisitanteDao;
import com.mycompany.projetomuseu.modelo.entidade.Visitante;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/VisitanteControlador")
public class VisitanteControlador extends HttpServlet {

    String codVisitante = "", nomeVisitante = "", cpf = "", nascimento = "", telefone = "", email = "", opcao = "";
    private Visitante objVisitante = new Visitante();
    private VisitanteDao objVisitanteDao = new VisitanteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codVisitante = request.getParameter("codVisitante");
            nomeVisitante = request.getParameter("nomeVisitante");
            cpf = request.getParameter("cpf");
            nascimento = request.getParameter("nascimento");
            telefone = request.getParameter("telefone");
            email = request.getParameter("email");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "enviarExcluir":
                    enviarExcluir(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção Inválida: " + opcao);
            }

        } catch (NumberFormatException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos. " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros ausentes. " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objVisitante.setNomeVisitante(nomeVisitante);
        objVisitante.setCpf(cpf);
        objVisitante.setNascimento(LocalDate.parse(nascimento));
        objVisitante.setTelefone(telefone);
        objVisitante.setEmail(email);
        objVisitanteDao.salvar(objVisitante);
        request.setAttribute("mensagem", "Visitante cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Visitante> listaVisitante = objVisitanteDao.buscarTodosVisitantes();
        request.setAttribute("listaVisitante", listaVisitante);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroVisitante.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codVisitante", codVisitante);
        request.setAttribute("nomeVisitante", nomeVisitante);
        request.setAttribute("cpf", cpf);
        request.setAttribute("nascimento", nascimento);
        request.setAttribute("telefone", telefone);
        request.setAttribute("email", email);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objVisitante.setCodVisitante(Integer.valueOf(codVisitante));
        objVisitante.setNomeVisitante(nomeVisitante);
        objVisitante.setCpf(cpf);
        objVisitante.setNascimento(LocalDate.parse(nascimento));
        objVisitante.setTelefone(telefone);
        objVisitante.setEmail(email);
        objVisitanteDao.alterar(objVisitante);
        request.setAttribute("mensagem", "Visitante alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codVisitante", codVisitante);
        request.setAttribute("nomeVisitante", nomeVisitante);
        request.setAttribute("cpf", cpf);
        request.setAttribute("nascimento", nascimento);
        request.setAttribute("telefone", telefone);
        request.setAttribute("email", email);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objVisitante.setCodVisitante(Integer.valueOf(codVisitante));
        objVisitanteDao.excluir(objVisitante);
        request.setAttribute("mensagem", "Visitante excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codVisitante", 0);
        request.setAttribute("nomeVisitante", "");
        request.setAttribute("cpf", "");
        request.setAttribute("nascimento", "");
        request.setAttribute("telefone", "");
        request.setAttribute("email", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}