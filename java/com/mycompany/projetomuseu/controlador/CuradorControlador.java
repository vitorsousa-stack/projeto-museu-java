package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.CuradorDao;
import com.mycompany.projetomuseu.modelo.entidade.Curador;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/CuradorControlador")
public class CuradorControlador extends HttpServlet {

    String codCurador = "", nomeCurador = "", cpf = "", salario = "", titulacao = "", formacao = "", telefone = "", email = "", opcao = "";
    private Curador objCurador = new Curador();
    private CuradorDao objCuradorDao = new CuradorDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codCurador = request.getParameter("codCurador");
            nomeCurador = request.getParameter("nomeCurador");
            cpf = request.getParameter("cpf");
            salario = request.getParameter("salario");
            titulacao = request.getParameter("titulacao");
            formacao = request.getParameter("formacao");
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
        objCurador.setNomeCurador(nomeCurador);
        objCurador.setCpf(cpf);
        objCurador.setSalario(Double.valueOf(salario));
        objCurador.setTitulacao(titulacao);
        objCurador.setFormacao(formacao);
        objCurador.setTelefone(telefone);
        objCurador.setEmail(email);
        objCuradorDao.salvar(objCurador);
        request.setAttribute("mensagem", "Curador cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Curador> listaCurador = objCuradorDao.buscarTodosCuradores();
        request.setAttribute("listaCurador", listaCurador);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCurador.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codCurador", codCurador);
        request.setAttribute("nomeCurador", nomeCurador);
        request.setAttribute("cpf", cpf);
        request.setAttribute("salario", salario);
        request.setAttribute("titulacao", titulacao);
        request.setAttribute("formacao", formacao);
        request.setAttribute("telefone", telefone);
        request.setAttribute("email", email);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCurador.setCodCurador(Integer.valueOf(codCurador));
        objCurador.setNomeCurador(nomeCurador);
        objCurador.setCpf(cpf);
        objCurador.setSalario(Double.valueOf(salario));
        objCurador.setTitulacao(titulacao);
        objCurador.setFormacao(formacao);
        objCurador.setTelefone(telefone);
        objCurador.setEmail(email);
        objCuradorDao.alterar(objCurador);
        request.setAttribute("mensagem", "Curador alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codCurador", codCurador);
        request.setAttribute("nomeCurador", nomeCurador);
        request.setAttribute("cpf", cpf);
        request.setAttribute("salario", salario);
        request.setAttribute("titulacao", titulacao);
        request.setAttribute("formacao", formacao);
        request.setAttribute("telefone", telefone);
        request.setAttribute("email", email);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCurador.setCodCurador(Integer.valueOf(codCurador));
        objCuradorDao.excluir(objCurador);
        request.setAttribute("mensagem", "Curador excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codCurador", 0);
        request.setAttribute("nomeCurador", "");
        request.setAttribute("cpf", "");
        request.setAttribute("salario", "");
        request.setAttribute("titulacao", "");
        request.setAttribute("formacao", "");
        request.setAttribute("telefone", "");
        request.setAttribute("email", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}