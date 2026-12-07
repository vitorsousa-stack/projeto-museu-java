package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.ItensVendaDao;
import com.mycompany.projetomuseu.modelo.dao.LojinhaDao;
import com.mycompany.projetomuseu.modelo.dao.VendaDao;
import com.mycompany.projetomuseu.modelo.dao.VisitanteDao;
import com.mycompany.projetomuseu.modelo.entidade.Lojinha;
import com.mycompany.projetomuseu.modelo.entidade.Venda;
import com.mycompany.projetomuseu.modelo.entidade.Visitante;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/VendaControlador")
public class VendaControlador extends HttpServlet {

    String codVenda = "", visitante_codVisitante = "", lojinha_codLojinha = "", opcao = "";
    private Venda objVenda = new Venda();
    private VendaDao objVendaDao = new VendaDao();
    private VisitanteDao objVisitanteDao = new VisitanteDao();
    private LojinhaDao objLojinhaDao = new LojinhaDao();
    private ItensVendaDao objItensVendaDao = new ItensVendaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codVenda = request.getParameter("codVenda");
            visitante_codVisitante = request.getParameter("visitante_codVisitante");
            lojinha_codLojinha = request.getParameter("lojinha_codLojinha");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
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
                case "finalizar":
                    finalizar(request, response);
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
        LocalDate dataAtual = LocalDate.now(); // Pega a data atual
       
        objVenda.setData(dataAtual);
        objVenda.getVisitante_codVisitante().setCodVisitante(Integer.valueOf(visitante_codVisitante));
        objVenda.getLojinha_codLojinha().setCodLojinha(Integer.valueOf(lojinha_codLojinha));
        objVendaDao.salvar(objVenda);
        
        int vendaId = objVendaDao.getLastId(); // Pega o ID gerado
        
        HttpSession session = request.getSession(); // Guarda o ID da venda na sessão
        session.setAttribute("vendaAtual", vendaId);
        request.setAttribute("mensagem", "Venda criada com sucesso! Adicione os itens.");
        
        response.sendRedirect(request.getContextPath() + WebConstante.BASE_PATH + "/ItensVendaControlador"); // Redireciona para a página de itens
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Venda> listaVenda = objVendaDao.buscarTodasVendas();
        request.setAttribute("listaVenda", listaVenda);
        
        List<Visitante> listaVisitante = objVisitanteDao.buscarTodosVisitantes();
        request.setAttribute("listaVisitante", listaVisitante);
        
        List<Lojinha> listaLojinha = objLojinhaDao.buscarTodasLojinhas();
        request.setAttribute("listaLojinha", listaLojinha);
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroVenda.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Venda venda = objVendaDao.buscarVendaPorId(Integer.valueOf(codVenda));
        
        request.setAttribute("codVenda", codVenda);
        request.setAttribute("visitante_codVisitante", venda.getVisitante_codVisitante().getCodVisitante());
        request.setAttribute("lojinha_codLojinha", venda.getLojinha_codLojinha().getCodLojinha());
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir a venda e todos os itens!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int codVendaExcluir = Integer.valueOf(codVenda);

        objItensVendaDao.excluirPorVenda(codVendaExcluir); // Exclui todos os itens da venda primeiro
        objVenda.setCodVenda(codVendaExcluir); // Depois exclui a venda
        objVendaDao.excluir(objVenda);
        
        request.setAttribute("mensagem", "Venda e todos os itens excluídos com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();  // Pega a venda atual da sessão
        Integer vendaId = (Integer) session.getAttribute("vendaAtual");
        
        // Se existe uma venda em andamento, exclui ela e os itens
        if (vendaId != null) {
            objItensVendaDao.excluirPorVenda(vendaId); // Exclui os itens da venda
            objVenda.setCodVenda(vendaId); // Exclui a venda
            objVendaDao.excluir(objVenda);
            session.removeAttribute("vendaAtual"); // Remove da sessão
        }
        
        request.setAttribute("codVenda", 0);
        request.setAttribute("visitante_codVisitante", "");
        request.setAttribute("lojinha_codLojinha", "");
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("mensagem", "Venda cancelada com sucesso!");
        
        encaminharPagina(request, response);
    }
    
    protected void finalizar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(); // Remove a venda da sessão
        session.removeAttribute("vendaAtual");
        
        request.setAttribute("mensagem", "Venda finalizada com sucesso!");
        encaminharPagina(request, response);
    }
}