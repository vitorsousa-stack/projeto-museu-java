package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.AuditoriaDao;
import com.mycompany.projetomuseu.modelo.entidade.Auditoria;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/AuditoriaControlador")
public class AuditoriaControlador extends HttpServlet {

    String opcao = "";
    AuditoriaDao objAuditoriaDao = new AuditoriaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            switch (opcao) {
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

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Auditoria> listaAuditoria = objAuditoriaDao.buscarTodasAuditorias();
        request.setAttribute("listaAuditoria", listaAuditoria);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroAuditoria.jsp");
        dispatcher.forward(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codAuditoria", 0);
        request.setAttribute("tabela", "");
        request.setAttribute("acao", "");
        request.setAttribute("dataHora", "");
        request.setAttribute("usuario", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}