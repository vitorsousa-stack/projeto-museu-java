package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.CategoriaDao;
import com.mycompany.projetomuseu.modelo.entidade.Categoria;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/CategoriaControlador")
public class CategoriaControlador extends HttpServlet {

    String codCategoria = "", nomeCategoria = "", descricao = "", opcao = "";
    private Categoria objCategoria = new Categoria();
    private CategoriaDao objCategoriaDao = new CategoriaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codCategoria = request.getParameter("codCategoria");
            nomeCategoria = request.getParameter("nomeCategoria");
            descricao = request.getParameter("descricao");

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
        objCategoria.setNomeCategoria(nomeCategoria);
        objCategoria.setDescricao(descricao);
        objCategoriaDao.salvar(objCategoria);
        request.setAttribute("mensagem", "Categoria cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Categoria> listaCategoria = objCategoriaDao.buscarTodasCategorias();
        request.setAttribute("listaCategoria", listaCategoria);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCategoria.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codCategoria", codCategoria);
        request.setAttribute("nomeCategoria", nomeCategoria);
        request.setAttribute("descricao", descricao);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCategoria.setCodCategoria(Integer.valueOf(codCategoria));
        objCategoria.setNomeCategoria(nomeCategoria);
        objCategoria.setDescricao(descricao);
        objCategoriaDao.alterar(objCategoria);
        request.setAttribute("mensagem", "Categoria alterada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codCategoria", codCategoria);
        request.setAttribute("nomeCategoria", nomeCategoria);
        request.setAttribute("descricao", descricao);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCategoria.setCodCategoria(Integer.valueOf(codCategoria));
        objCategoriaDao.excluir(objCategoria);
        request.setAttribute("mensagem", "Categoria excluída com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codCategoria", 0);
        request.setAttribute("nomeCategoria", "");
        request.setAttribute("descricao", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}