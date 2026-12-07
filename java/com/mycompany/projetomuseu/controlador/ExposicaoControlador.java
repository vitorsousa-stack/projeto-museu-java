package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.CuradorDao;
import com.mycompany.projetomuseu.modelo.dao.ExposicaoDao;
import com.mycompany.projetomuseu.modelo.dao.FuncionarioDao;
import com.mycompany.projetomuseu.modelo.entidade.Curador;
import com.mycompany.projetomuseu.modelo.entidade.Exposicao;
import com.mycompany.projetomuseu.modelo.entidade.Funcionario;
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

@WebServlet(WebConstante.BASE_PATH + "/ExposicaoControlador")
public class ExposicaoControlador extends HttpServlet {

    String codExposicao = "", nomeExposicao = "", status = "", tema = "", classificacaoIndicativa = "", local = "", horarioAtivo = "", dataInicio = "", dataFim = "", funcionario_codFuncionario = "", curador_codCurador = "", opcao = "";
    private Exposicao objExposicao = new Exposicao();
    private ExposicaoDao objExposicaoDao = new ExposicaoDao();
    private FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    private CuradorDao objCuradorDao = new CuradorDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codExposicao = request.getParameter("codExposicao");
            nomeExposicao = request.getParameter("nomeExposicao");
            status = request.getParameter("status");
            tema = request.getParameter("tema");
            classificacaoIndicativa = request.getParameter("classificacaoIndicativa");
            local = request.getParameter("local");
            horarioAtivo = request.getParameter("horarioAtivo");
            dataInicio = request.getParameter("dataInicio");
            dataFim = request.getParameter("dataFim");
            funcionario_codFuncionario = request.getParameter("funcionario_codFuncionario");
            curador_codCurador = request.getParameter("curador_codCurador");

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
        objExposicao.setNomeExposicao(nomeExposicao);
        objExposicao.setStatus(status);
        objExposicao.setTema(tema);
        objExposicao.setClassificacaoIndicativa(Integer.parseInt(classificacaoIndicativa));
        objExposicao.setLocal(local);
        objExposicao.setHorarioAtivo(horarioAtivo);
        objExposicao.setDataInicio(LocalDate.parse(dataInicio));
        objExposicao.setDataFim(LocalDate.parse(dataFim));
        objExposicao.getFuncionario_codFuncionario().setCodFuncionario(Integer.valueOf(funcionario_codFuncionario));
        objExposicao.getCurador_codCurador().setCodCurador(Integer.valueOf(curador_codCurador));
        objExposicaoDao.salvar(objExposicao);
        request.setAttribute("mensagem", "Exposição cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Exposicao> listaExposicao = objExposicaoDao.buscarTodasExposicoes();
        request.setAttribute("listaExposicao", listaExposicao);

        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);

        List<Curador> listaCurador = objCuradorDao.buscarTodosCuradores();
        request.setAttribute("listaCurador", listaCurador);

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroExposicao.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codExposicao", codExposicao);
        request.setAttribute("nomeExposicao", nomeExposicao);
        request.setAttribute("status", status);
        request.setAttribute("tema", tema);
        request.setAttribute("classificacaoIndicativa", classificacaoIndicativa);
        request.setAttribute("local", local);
        request.setAttribute("horarioAtivo", horarioAtivo);
        request.setAttribute("dataInicio", dataInicio);
        request.setAttribute("dataFim", dataFim);
        request.setAttribute("funcionario_codFuncionario", funcionario_codFuncionario);
        request.setAttribute("curador_codCurador", curador_codCurador);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objExposicao.setCodExposicao(Integer.valueOf(codExposicao));
        objExposicao.setNomeExposicao(nomeExposicao);
        objExposicao.setStatus(status);
        objExposicao.setTema(tema);
        objExposicao.setClassificacaoIndicativa(Integer.parseInt(classificacaoIndicativa));
        objExposicao.setLocal(local);
        objExposicao.setHorarioAtivo(horarioAtivo);
        objExposicao.setDataInicio(LocalDate.parse(dataInicio));
        objExposicao.setDataFim(LocalDate.parse(dataFim));
        objExposicao.getFuncionario_codFuncionario().setCodFuncionario(Integer.valueOf(funcionario_codFuncionario));
        objExposicao.getCurador_codCurador().setCodCurador(Integer.valueOf(curador_codCurador));
        objExposicaoDao.alterar(objExposicao);
        request.setAttribute("mensagem", "Exposição alterada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codExposicao", codExposicao);
        request.setAttribute("nomeExposicao", nomeExposicao);
        request.setAttribute("status", status);
        request.setAttribute("tema", tema);
        request.setAttribute("classificacaoIndicativa", classificacaoIndicativa);
        request.setAttribute("local", local);
        request.setAttribute("horarioAtivo", horarioAtivo);
        request.setAttribute("dataInicio", dataInicio);
        request.setAttribute("dataFim", dataFim);
        request.setAttribute("funcionario_codFuncionario", funcionario_codFuncionario);
        request.setAttribute("curador_codCurador", curador_codCurador);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objExposicao.setCodExposicao(Integer.valueOf(codExposicao));
        objExposicaoDao.excluir(objExposicao);
        request.setAttribute("mensagem", "Exposição excluída com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codExposicao", 0);
        request.setAttribute("nomeExposicao", "");
        request.setAttribute("status", "");
        request.setAttribute("tema", "");
        request.setAttribute("classificacaoIndicativa", "");
        request.setAttribute("local", "");
        request.setAttribute("horarioAtivo", "");
        request.setAttribute("dataInicio", "");
        request.setAttribute("dataFim", "");
        request.setAttribute("funcionario_codFuncionario", 0);
        request.setAttribute("curador_codCurador", 0);
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
