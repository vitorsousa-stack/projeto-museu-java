package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.IngressoDao;
import com.mycompany.projetomuseu.modelo.dao.VisitanteDao;
import com.mycompany.projetomuseu.modelo.entidade.Ingresso;
import com.mycompany.projetomuseu.modelo.entidade.Visitante;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/IngressoControlador")
public class IngressoControlador extends HttpServlet {

    String codIngresso = "", tipo = "", classe = "", dataHora = "", valor = "", formaPagamento = "", visitante_codVisitante = "", opcao = "";
    private Ingresso objIngresso = new Ingresso();
    private IngressoDao objIngressoDao = new IngressoDao();
    private VisitanteDao objVisitanteDao = new VisitanteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codIngresso = request.getParameter("codIngresso");
            tipo = request.getParameter("tipo");
            classe = request.getParameter("classe");
            dataHora = request.getParameter("dataHora");
            valor = request.getParameter("valor");
            formaPagamento = request.getParameter("formaPagamento");
            visitante_codVisitante = request.getParameter("visitante_codVisitante");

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
        objIngresso.setTipo(tipo);
        objIngresso.setClasse(classe);
        objIngresso.setDataHora(LocalDateTime.parse(dataHora));
        objIngresso.setValor(Double.valueOf(valor));
        objIngresso.setFormaPagamento(formaPagamento);
        objIngresso.getVisitante_codVisitante().setCodVisitante(Integer.valueOf(visitante_codVisitante));
        objIngressoDao.salvar(objIngresso);
        request.setAttribute("mensagem", "Ingresso cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Ingresso> listaIngresso = objIngressoDao.buscarTodosIngressos();
        request.setAttribute("listaIngresso", listaIngresso);
        
        List<Visitante> listaVisitante = objVisitanteDao.buscarTodosVisitantes();
        request.setAttribute("listaVisitante", listaVisitante);
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroIngresso.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codIngresso", codIngresso);
        request.setAttribute("tipo", tipo);
        request.setAttribute("classe", classe);
        request.setAttribute("dataHora", dataHora);
        request.setAttribute("valor", valor);
        request.setAttribute("formaPagamento", formaPagamento);
        request.setAttribute("visitante_codVisitante", visitante_codVisitante);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objIngresso.setCodIngresso(Integer.valueOf(codIngresso));
        objIngresso.setTipo(tipo);
        objIngresso.setClasse(classe);
        objIngresso.setDataHora(LocalDateTime.parse(dataHora));
        objIngresso.setValor(Double.valueOf(valor));
        objIngresso.setFormaPagamento(formaPagamento);
        objIngresso.getVisitante_codVisitante().setCodVisitante(Integer.valueOf(visitante_codVisitante));
        objIngressoDao.alterar(objIngresso);
        request.setAttribute("mensagem", "Ingresso alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codIngresso", codIngresso);
        request.setAttribute("tipo", tipo);
        request.setAttribute("classe", classe);
        request.setAttribute("dataHora", dataHora);
        request.setAttribute("valor", valor);
        request.setAttribute("formaPagamento", formaPagamento);
        request.setAttribute("visitante_codVisitante", visitante_codVisitante);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objIngresso.setCodIngresso(Integer.valueOf(codIngresso));
        objIngressoDao.excluir(objIngresso);
        request.setAttribute("mensagem", "Ingresso excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codIngresso", 0);
        request.setAttribute("tipo", "");
        request.setAttribute("classe", "");
        request.setAttribute("dataHora", "");
        request.setAttribute("valor", "");
        request.setAttribute("formaPagamento", "");
        request.setAttribute("visitante_codVisitante", 0);
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}