package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.FuncionarioDao;
import com.mycompany.projetomuseu.modelo.dao.LojinhaDao;
import com.mycompany.projetomuseu.modelo.entidade.Funcionario;
import com.mycompany.projetomuseu.modelo.entidade.Lojinha;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/LojinhaControlador")
public class LojinhaControlador extends HttpServlet {

    String codLojinha = "", nomeLojinha = "", localizacao = "", telefone = "", funcionario_codFuncionario = "", opcao = "";
    private Lojinha objLojinha = new Lojinha();
    private LojinhaDao objLojinhaDao = new LojinhaDao();
    private FuncionarioDao objFuncionarioDao = new FuncionarioDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codLojinha = request.getParameter("codLojinha");
            nomeLojinha = request.getParameter("nomeLojinha");
            localizacao = request.getParameter("localizacao");
            telefone = request.getParameter("telefone");
            funcionario_codFuncionario = request.getParameter("funcionario_codFuncionario");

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
        objLojinha.setNomeLojinha(nomeLojinha);
        objLojinha.setLocalizacao(localizacao);
        objLojinha.setTelefone(telefone);
        objLojinha.getFuncionario_codFuncionario().setCodFuncionario(Integer.valueOf(funcionario_codFuncionario));
        objLojinhaDao.salvar(objLojinha);
        request.setAttribute("mensagem", "Lojinha cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Lojinha> listaLojinha = objLojinhaDao.buscarTodasLojinhas();
        request.setAttribute("listaLojinha", listaLojinha);
        
        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroLojinha.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codLojinha", codLojinha);
        request.setAttribute("nomeLojinha", nomeLojinha);
        request.setAttribute("localizacao", localizacao);
        request.setAttribute("telefone", telefone);
        request.setAttribute("funcionario_codFuncionario", funcionario_codFuncionario);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objLojinha.setCodLojinha(Integer.valueOf(codLojinha));
        objLojinha.setNomeLojinha(nomeLojinha);
        objLojinha.setLocalizacao(localizacao);
        objLojinha.setTelefone(telefone);
        objLojinha.getFuncionario_codFuncionario().setCodFuncionario(Integer.valueOf(funcionario_codFuncionario));
        objLojinhaDao.alterar(objLojinha);
        request.setAttribute("mensagem", "Lojinha alterada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codLojinha", codLojinha);
        request.setAttribute("nomeLojinha", nomeLojinha);
        request.setAttribute("localizacao", localizacao);
        request.setAttribute("telefone", telefone);
        request.setAttribute("funcionario_codFuncionario", funcionario_codFuncionario);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objLojinha.setCodLojinha(Integer.valueOf(codLojinha));
        objLojinhaDao.excluir(objLojinha);
        request.setAttribute("mensagem", "Lojinha excluída com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codLojinha", 0);
        request.setAttribute("nomeLojinha", "");
        request.setAttribute("localizacao", "");
        request.setAttribute("telefone", "");
        request.setAttribute("funcionario_codFuncionario", 0);
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}