package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.CargoDao;
import com.mycompany.projetomuseu.modelo.entidade.Cargo;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/CargoControlador")
public class CargoControlador extends HttpServlet {

    String codCargo = "", nomeCargo = "", salarioInicial = "", cargaHoraria = "", descricao = "", opcao = "";
    private Cargo objCargo = new Cargo();
    private CargoDao objCargoDao = new CargoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codCargo = request.getParameter("codCargo");
            nomeCargo = request.getParameter("nomeCargo");
            salarioInicial = request.getParameter("salarioInicial");
            cargaHoraria = request.getParameter("cargaHoraria");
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
        objCargo.setNomeCargo(nomeCargo);
        objCargo.setSalarioInicial(Double.valueOf(salarioInicial));
        objCargo.setCargaHoraria(cargaHoraria);
        objCargo.setDescricao(descricao);
        objCargoDao.salvar(objCargo);
        request.setAttribute("mensagem", "Cargo cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Cargo> listaCargo = objCargoDao.buscarTodosCargos();
        request.setAttribute("listaCargo", listaCargo);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCargo.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codCargo", codCargo);
        request.setAttribute("nomeCargo", nomeCargo);
        request.setAttribute("salarioInicial", salarioInicial);
        request.setAttribute("cargaHoraria", cargaHoraria);
        request.setAttribute("descricao", descricao);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCargo.setCodCargo(Integer.valueOf(codCargo));
        objCargo.setNomeCargo(nomeCargo);
        objCargo.setSalarioInicial(Double.valueOf(salarioInicial));
        objCargo.setCargaHoraria(cargaHoraria);
        objCargo.setDescricao(descricao);
        objCargoDao.alterar(objCargo);
        request.setAttribute("mensagem", "Cargo alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codCargo", codCargo);
        request.setAttribute("nomeCargo", nomeCargo);
        request.setAttribute("salarioInicial", salarioInicial);
        request.setAttribute("cargaHoraria", cargaHoraria);
        request.setAttribute("descricao", descricao);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCargo.setCodCargo(Integer.valueOf(codCargo));
        objCargoDao.excluir(objCargo);
        request.setAttribute("mensagem", "Cargo excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codCargo", 0);
        request.setAttribute("nomeCargo", "");
        request.setAttribute("salarioInicial", "");
        request.setAttribute("cargaHoraria", "");
        request.setAttribute("descricao", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}