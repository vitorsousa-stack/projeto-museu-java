package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.ItensVendaDao;
import com.mycompany.projetomuseu.modelo.dao.ProdutoDao;
import com.mycompany.projetomuseu.modelo.dao.VendaDao;
import com.mycompany.projetomuseu.modelo.entidade.ItensVenda;
import com.mycompany.projetomuseu.modelo.entidade.Produto;
import com.mycompany.projetomuseu.modelo.entidade.Venda;
import com.mycompany.projetomuseu.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/ItensVendaControlador")
public class ItensVendaControlador extends HttpServlet {

    String codItensVenda = "", quantidade = "", produto_codProduto = "", venda_codVenda = "", opcao = "";
    private ItensVenda objItensVenda = new ItensVenda();
    private ItensVendaDao objItensVendaDao = new ItensVendaDao();
    private ProdutoDao objProdutoDao = new ProdutoDao();
    private VendaDao objVendaDao = new VendaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codItensVenda = request.getParameter("codItensVenda");
            quantidade = request.getParameter("quantidade");
            produto_codProduto = request.getParameter("produto_codProduto");
            venda_codVenda = request.getParameter("venda_codVenda");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "excluir":
                    excluir(request, response);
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
        try {
            HttpSession session = request.getSession(); // Pega a venda atual da sessão
            Integer vendaId = (Integer) session.getAttribute("vendaAtual");
            
            if (vendaId == null) {
                request.setAttribute("mensagem", "Erro: Nenhuma venda em andamento!");
                encaminharPaginaItens(request, response);
                return;
            }
             
            if (produto_codProduto == null || produto_codProduto.isEmpty()) { // VALIDAÇÃO
                request.setAttribute("mensagem", "Erro: Selecione um produto!");
                encaminharPaginaItens(request, response);
                return;
            }
            
            if (quantidade == null || quantidade.isEmpty()) {
                request.setAttribute("mensagem", "Erro: Informe a quantidade!");
                encaminharPaginaItens(request, response);
                return;
            }
            
            int qtd = Integer.valueOf(quantidade);
            if (qtd <= 0) {
                request.setAttribute("mensagem", "Erro: Quantidade deve ser maior que zero!");
                encaminharPaginaItens(request, response);
                return;
            }
            
            Produto produto = objProdutoDao.buscarProdutoPorId(Integer.valueOf(produto_codProduto)); // Busca o produto para pegar o preço
            
            if (produto == null) {
                request.setAttribute("mensagem", "Erro: Produto não encontrado!");
                encaminharPaginaItens(request, response);
                return;
            }
            
            objItensVenda.setQuantidade(qtd); // Cria o item
            objItensVenda.setValor(produto.getPreco() * qtd);
            objItensVenda.getProduto_codProduto().setCodProduto(Integer.valueOf(produto_codProduto));
            objItensVenda.getVenda_codVenda().setCodVenda(vendaId);
            objItensVendaDao.salvar(objItensVenda);
            
            request.setAttribute("mensagem", "Produto \"" + produto.getNomeProduto() + "\" adicionado à venda!");
            encaminharPaginaItens(request, response);
            
        } catch (NumberFormatException ex) {
            request.setAttribute("mensagem", "Erro: Quantidade inválida! " + ex.getMessage());
            encaminharPaginaItens(request, response);
        } catch (Exception ex) {
            request.setAttribute("mensagem", "Erro ao adicionar produto: " + ex.getMessage());
            encaminharPaginaItens(request, response);
        }
    }

    protected void excluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            if (codItensVenda == null || codItensVenda.isEmpty()) {
                request.setAttribute("mensagem", "Erro: Item não encontrado!");
                encaminharPaginaItens(request, response);
                return;
            }
            
            ItensVenda item = objItensVendaDao.buscarItensVendaPorId(Integer.valueOf(codItensVenda));
            String nomeProduto = item.getProduto_codProduto().getNomeProduto();
            
            objItensVenda.setCodItensVenda(Integer.valueOf(codItensVenda));
            objItensVendaDao.excluir(objItensVenda);
            
            request.setAttribute("mensagem", "Produto \"" + nomeProduto + "\" removido da venda!");
            encaminharPaginaItens(request, response);
            
        } catch (Exception ex) {
            request.setAttribute("mensagem", "Erro ao remover item: " + ex.getMessage());
            encaminharPaginaItens(request, response);
        }
    }

    protected void encaminharPaginaItens(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos(); // SEMPRE carrega a lista de produtos
        request.setAttribute("listaProduto", listaProduto);
       
        HttpSession session = request.getSession(); // Pega a venda da sessão
        Integer vendaId = (Integer) session.getAttribute("vendaAtual");
        
        if (vendaId != null) {
            try {
                Venda venda = objVendaDao.buscarVendaPorId(vendaId);
                request.setAttribute("venda", venda);
                
                List<ItensVenda> listaItens = objItensVendaDao.buscarItensPorVendaManual(vendaId); // Usa o Método Manual
                request.setAttribute("listaItens", listaItens);
                
                double total = 0; // Calcula o total
                for (ItensVenda item : listaItens) {
                    total += item.getValor();
                }
                request.setAttribute("totalVenda", total);
            } catch (Exception ex) {
                System.err.println("Erro ao buscar venda: " + ex.getMessage());
            }
        }
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroItensVenda.jsp");
        dispacher.forward(request, response);
    }
}