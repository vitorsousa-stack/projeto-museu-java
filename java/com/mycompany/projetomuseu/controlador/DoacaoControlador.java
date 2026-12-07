package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.DoacaoDao;
import com.mycompany.projetomuseu.modelo.dao.ObraDao;
import com.mycompany.projetomuseu.modelo.entidade.Doacao;
import com.mycompany.projetomuseu.modelo.entidade.Obra;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/DoacaoControlador")
public class DoacaoControlador extends HttpServlet {

    String codDoacao = "", dataHora = "", tipo = "", materiais = "", valor = "", obra_codObra = "", opcao = "";
    private Doacao objDoacao = new Doacao();
    private DoacaoDao objDoacaoDao = new DoacaoDao();
    private ObraDao objObraDao = new ObraDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codDoacao = request.getParameter("codDoacao");
            dataHora = request.getParameter("dataHora");
            tipo = request.getParameter("tipo");
            materiais = request.getParameter("materiais");
            valor = request.getParameter("valor");
            obra_codObra = request.getParameter("obra_codObra");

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
        objDoacao.setDataHora(LocalDateTime.parse(dataHora));
        objDoacao.setTipo(tipo);
        objDoacao.setMateriais(materiais);
        objDoacao.setValor(Double.valueOf(valor));
        objDoacao.getObra_codObra().setCodObra(Integer.valueOf(obra_codObra));
        objDoacaoDao.salvar(objDoacao);
        request.setAttribute("mensagem", "Doação cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Doacao> listaDoacao = objDoacaoDao.buscarTodasDoacoes();
        request.setAttribute("listaDoacao", listaDoacao);

        List<Obra> listaObra = objObraDao.buscarTodasObras();
        request.setAttribute("listaObra", listaObra);

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroDoacao.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codDoacao", codDoacao);
        request.setAttribute("dataHora", dataHora);
        request.setAttribute("tipo", tipo);
        request.setAttribute("materiais", materiais);
        request.setAttribute("valor", valor);
        request.setAttribute("obra_codObra", obra_codObra);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objDoacao.setCodDoacao(Integer.valueOf(codDoacao));
        objDoacao.setDataHora(LocalDateTime.parse(dataHora));
        objDoacao.setTipo(tipo);
        objDoacao.setMateriais(materiais);
        objDoacao.setValor(Double.valueOf(valor));
        objDoacao.getObra_codObra().setCodObra(Integer.valueOf(obra_codObra));
        objDoacaoDao.alterar(objDoacao);
        request.setAttribute("mensagem", "Doação alterada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codDoacao", codDoacao);
        request.setAttribute("dataHora", dataHora);
        request.setAttribute("tipo", tipo);
        request.setAttribute("materiais", materiais);
        request.setAttribute("valor", valor);
        request.setAttribute("obra_codObra", obra_codObra);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objDoacao.setCodDoacao(Integer.valueOf(codDoacao));
        objDoacaoDao.excluir(objDoacao);
        request.setAttribute("mensagem", "Doação excluída com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codDoacao", 0);
        request.setAttribute("dataHora", "");
        request.setAttribute("tipo", "");
        request.setAttribute("materiais", "");
        request.setAttribute("valor", "");
        request.setAttribute("obra_codObra", 0);
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
