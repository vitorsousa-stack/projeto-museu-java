package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.ExposicaoDao;
import com.mycompany.projetomuseu.modelo.dao.ObraDao;
import com.mycompany.projetomuseu.modelo.dao.ObraPorExposicaoDao;
import com.mycompany.projetomuseu.modelo.entidade.Exposicao;
import com.mycompany.projetomuseu.modelo.entidade.Obra;
import com.mycompany.projetomuseu.modelo.entidade.ObraPorExposicao;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/ObraPorExposicaoControlador")
public class ObraPorExposicaoControlador extends HttpServlet {

    String codObraPorExposicao = "", obra_codObra = "", exposicao_codExposicao = "", opcao = "";
    private ObraPorExposicao objObraPorExposicao = new ObraPorExposicao();
    private ObraPorExposicaoDao objObraPorExposicaoDao = new ObraPorExposicaoDao();
    private ObraDao objObraDao = new ObraDao();
    private ExposicaoDao objExposicaoDao = new ExposicaoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codObraPorExposicao = request.getParameter("codObraPorExposicao");
            obra_codObra = request.getParameter("obra_codObra");
            exposicao_codExposicao = request.getParameter("exposicao_codExposicao");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "excluir":
                    excluir(request, response);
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
        objObraPorExposicao.getObra_codObra().setCodObra(Integer.valueOf(obra_codObra));
        objObraPorExposicao.getExposicao_codExposicao().setCodExposicao(Integer.valueOf(exposicao_codExposicao));
        objObraPorExposicaoDao.salvar(objObraPorExposicao);
        
        request.setAttribute("mensagem", "Obra adicionada à exposição com sucesso!");
        encaminharPagina(request, response);
    }

    protected void excluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objObraPorExposicao.setCodObraPorExposicao(Integer.valueOf(codObraPorExposicao));
        objObraPorExposicaoDao.excluir(objObraPorExposicao);
        
        request.setAttribute("mensagem", "Obra removida da exposição com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<ObraPorExposicao> listaObraPorExposicao = objObraPorExposicaoDao.buscarTodos();
        request.setAttribute("listaObraPorExposicao", listaObraPorExposicao);
        
        List<Obra> listaObra = objObraDao.buscarTodasObras();
        request.setAttribute("listaObra", listaObra);
        
        List<Exposicao> listaExposicao = objExposicaoDao.buscarTodasExposicoes();
        request.setAttribute("listaExposicao", listaExposicao);
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroObraPorExposicao.jsp");
        dispacher.forward(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codObraPorExposicao", 0);
        request.setAttribute("obra_codObra", "");
        request.setAttribute("exposicao_codExposicao", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}