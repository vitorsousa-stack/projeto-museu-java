package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.CargoDao;
import com.mycompany.projetomuseu.modelo.dao.FuncionarioDao;
import com.mycompany.projetomuseu.modelo.entidade.Cargo;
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

@WebServlet(WebConstante.BASE_PATH + "/FuncionarioControlador")
public class FuncionarioControlador extends HttpServlet {

    String codFuncionario = "", nomeFuncionario = "", cpf = "", nascimento = "", dataContratacao = "", dataDemissao = "", telefone = "", email = "", cidade = "", uf = "", cargo_codCargo = "", opcao = "";
    private Funcionario objFuncionario = new Funcionario();
    private FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    private CargoDao objCargoDao = new CargoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codFuncionario = request.getParameter("codFuncionario");
            nomeFuncionario = request.getParameter("nomeFuncionario");
            cpf = request.getParameter("cpf");
            nascimento = request.getParameter("nascimento");
            dataContratacao = request.getParameter("dataContratacao");
            dataDemissao = request.getParameter("dataDemissao");
            telefone = request.getParameter("telefone");
            email = request.getParameter("email");
            cidade = request.getParameter("cidade");
            uf = request.getParameter("uf");
            cargo_codCargo = request.getParameter("cargo_codCargo");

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
        objFuncionario.setNomeFuncionario(nomeFuncionario);
        objFuncionario.setCpf(cpf);
        objFuncionario.setNascimento(LocalDate.parse(nascimento));
        objFuncionario.setDataContratacao(LocalDate.parse(dataContratacao));
        objFuncionario.setDataDemissao(LocalDate.parse(dataDemissao));
        objFuncionario.setTelefone(telefone);
        objFuncionario.setEmail(email);
        objFuncionario.setCidade(cidade);
        objFuncionario.setUf(uf);
        objFuncionario.getCargo_codCargo().setCodCargo(Integer.valueOf(cargo_codCargo));
        objFuncionarioDao.salvar(objFuncionario);
        request.setAttribute("mensagem", "Funcionário cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);
        
        List<Cargo> listaCargo = objCargoDao.buscarTodosCargos();
        request.setAttribute("listaCargo", listaCargo);
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroFuncionario.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codFuncionario", codFuncionario);
        request.setAttribute("nomeFuncionario", nomeFuncionario);
        request.setAttribute("cpf", cpf);
        request.setAttribute("nascimento", nascimento);
        request.setAttribute("dataContratacao", dataContratacao);
        request.setAttribute("dataDemissao", dataDemissao);
        request.setAttribute("telefone", telefone);
        request.setAttribute("email", email);
        request.setAttribute("cidade", cidade);
        request.setAttribute("uf", uf);
        request.setAttribute("cargo_codCargo", cargo_codCargo);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setCodFuncionario(Integer.valueOf(codFuncionario));
        objFuncionario.setNomeFuncionario(nomeFuncionario);
        objFuncionario.setCpf(cpf);
        objFuncionario.setNascimento(LocalDate.parse(nascimento));
        objFuncionario.setDataContratacao(LocalDate.parse(dataContratacao));
        objFuncionario.setDataDemissao(LocalDate.parse(dataDemissao));
        objFuncionario.setTelefone(telefone);
        objFuncionario.setEmail(email);
        objFuncionario.setCidade(cidade);
        objFuncionario.setUf(uf);
        objFuncionario.getCargo_codCargo().setCodCargo(Integer.valueOf(cargo_codCargo));
        objFuncionarioDao.alterar(objFuncionario);
        request.setAttribute("mensagem", "Funcionário alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codFuncionario", codFuncionario);
        request.setAttribute("nomeFuncionario", nomeFuncionario);
        request.setAttribute("cpf", cpf);
        request.setAttribute("nascimento", nascimento);
        request.setAttribute("dataContratacao", dataContratacao);
        request.setAttribute("dataDemissao", dataDemissao);
        request.setAttribute("telefone", telefone);
        request.setAttribute("email", email);
        request.setAttribute("cidade", cidade);
        request.setAttribute("uf", uf);
        request.setAttribute("cargo_codCargo", cargo_codCargo);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setCodFuncionario(Integer.valueOf(codFuncionario));
        objFuncionarioDao.excluir(objFuncionario);
        request.setAttribute("mensagem", "Funcionário excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codFuncionario", 0);
        request.setAttribute("nomeFuncionario", "");
        request.setAttribute("cpf", "");
        request.setAttribute("nascimento", "");
        request.setAttribute("dataContratacao", "");
        request.setAttribute("dataDemissao", "");
        request.setAttribute("telefone", "");
        request.setAttribute("email", "");
        request.setAttribute("cidade", "");
        request.setAttribute("uf", "");
        request.setAttribute("cargo_codCargo", 0);
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}