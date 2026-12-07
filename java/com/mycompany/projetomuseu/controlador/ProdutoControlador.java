package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.LojinhaDao;
import com.mycompany.projetomuseu.modelo.dao.ProdutoDao;
import com.mycompany.projetomuseu.modelo.entidade.Lojinha;
import com.mycompany.projetomuseu.modelo.entidade.Produto;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/ProdutoControlador")
public class ProdutoControlador extends HttpServlet {

    String codProduto = "", nomeProduto = "", categoria = "", preco = "", descricao = "", lojinha_codLojinha = "", opcao = "";
    private Produto objProduto = new Produto();
    private ProdutoDao objProdutoDao = new ProdutoDao();
    private LojinhaDao objLojinhaDao = new LojinhaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codProduto = request.getParameter("codProduto");
            nomeProduto = request.getParameter("nomeProduto");
            categoria = request.getParameter("categoria");
            preco = request.getParameter("preco");
            descricao = request.getParameter("descricao");
            lojinha_codLojinha = request.getParameter("lojinha_codLojinha");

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
        objProduto.setNomeProduto(nomeProduto);
        objProduto.setCategoria(categoria);
        objProduto.setPreco(preco != null && !preco.isEmpty() ? Double.valueOf(preco) : null);
        objProduto.setDescricao(descricao);
        objProduto.getLojinha().setCodLojinha(Integer.valueOf(lojinha_codLojinha));
        objProdutoDao.salvar(objProduto);
        request.setAttribute("mensagem", "Produto cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();
        request.setAttribute("listaProduto", listaProduto);
        
        List<Lojinha> listaLojinha = objLojinhaDao.buscarTodasLojinhas();
        request.setAttribute("listaLojinha", listaLojinha);
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroProduto.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codProduto", codProduto);
        request.setAttribute("nomeProduto", nomeProduto);
        request.setAttribute("categoria", categoria);
        request.setAttribute("preco", preco);
        request.setAttribute("descricao", descricao);
        request.setAttribute("lojinha_codLojinha", lojinha_codLojinha);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objProduto.setCodProduto(Integer.valueOf(codProduto));
        objProduto.setNomeProduto(nomeProduto);
        objProduto.setCategoria(categoria);
        objProduto.setPreco(preco != null && !preco.isEmpty() ? Double.valueOf(preco) : null);
        objProduto.setDescricao(descricao);
        objProduto.getLojinha().setCodLojinha(Integer.valueOf(lojinha_codLojinha));
        objProdutoDao.alterar(objProduto);
        request.setAttribute("mensagem", "Produto alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codProduto", codProduto);
        request.setAttribute("nomeProduto", nomeProduto);
        request.setAttribute("categoria", categoria);
        request.setAttribute("preco", preco);
        request.setAttribute("descricao", descricao);
        request.setAttribute("lojinha_codLojinha", lojinha_codLojinha);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objProduto.setCodProduto(Integer.valueOf(codProduto));
        objProdutoDao.excluir(objProduto);
        request.setAttribute("mensagem", "Produto excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codProduto", 0);
        request.setAttribute("nomeProduto", "");
        request.setAttribute("categoria", "");
        request.setAttribute("preco", "");
        request.setAttribute("descricao", "");
        request.setAttribute("lojinha_codLojinha", 0);
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}