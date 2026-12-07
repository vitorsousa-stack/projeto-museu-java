package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.ArtistaDao;
import com.mycompany.projetomuseu.modelo.dao.CategoriaDao;
import com.mycompany.projetomuseu.modelo.dao.ObraDao;
import com.mycompany.projetomuseu.modelo.entidade.Artista;
import com.mycompany.projetomuseu.modelo.entidade.Categoria;
import com.mycompany.projetomuseu.modelo.entidade.Obra;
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

@WebServlet(WebConstante.BASE_PATH + "/ObraControlador")
public class ObraControlador extends HttpServlet {

    String codObra = "", nomeObra = "", criacao = "", periodoArtistico = "", tecnicas = "", descricao = "", cmLargura = "", cmAltura = "", cmProfundidade = "", kgPeso = "", valor = "", aquisicao = "", categoria_codCategoria = "", artista_codArtista = "", opcao = "";
    private Obra objObra = new Obra();
    private ObraDao objObraDao = new ObraDao();
    private CategoriaDao objCategoriaDao = new CategoriaDao();
    private ArtistaDao objArtistaDao = new ArtistaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codObra = request.getParameter("codObra");
            nomeObra = request.getParameter("nomeObra");
            criacao = request.getParameter("criacao");
            periodoArtistico = request.getParameter("periodoArtistico");
            tecnicas = request.getParameter("tecnicas");
            descricao = request.getParameter("descricao");
            cmLargura = request.getParameter("cmLargura");
            cmAltura = request.getParameter("cmAltura");
            cmProfundidade = request.getParameter("cmProfundidade");
            kgPeso = request.getParameter("kgPeso");
            valor = request.getParameter("valor");
            aquisicao = request.getParameter("aquisicao");
            categoria_codCategoria = request.getParameter("categoria_codCategoria");
            artista_codArtista = request.getParameter("artista_codArtista");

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
        objObra.setNomeObra(nomeObra);
        objObra.setCriacao(LocalDate.parse(criacao));
        objObra.setPeriodoArtistico(periodoArtistico);
        objObra.setTecnicas(tecnicas);
        objObra.setDescricao(descricao);
        objObra.setCmLargura(Double.valueOf(cmLargura));
        objObra.setCmAltura(Double.valueOf(cmAltura));
        objObra.setCmProfundidade(Double.valueOf(cmProfundidade));
        objObra.setKgPeso(Double.valueOf(kgPeso));
        objObra.setValor(Double.valueOf(valor));
        objObra.setAquisicao(LocalDate.parse(aquisicao));
        objObra.getCategoria_codCategoria().setCodCategoria(Integer.valueOf(categoria_codCategoria));
        objObra.getArtista_codArtista().setCodArtista(Integer.valueOf(artista_codArtista));
        objObraDao.salvar(objObra);
        request.setAttribute("mensagem", "Obra cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Obra> listaObra = objObraDao.buscarTodasObras();
        request.setAttribute("listaObra", listaObra);
        
        List<Categoria> listaCategoria = objCategoriaDao.buscarTodasCategorias();
        request.setAttribute("listaCategoria", listaCategoria);
        
        List<Artista> listaArtista = objArtistaDao.buscarTodosArtistas();
        request.setAttribute("listaArtista", listaArtista);
        
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroObra.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codObra", codObra);
        request.setAttribute("nomeObra", nomeObra);
        request.setAttribute("criacao", criacao);
        request.setAttribute("periodoArtistico", periodoArtistico);
        request.setAttribute("tecnicas", tecnicas);
        request.setAttribute("descricao", descricao);
        request.setAttribute("cmLargura", cmLargura);
        request.setAttribute("cmAltura", cmAltura);
        request.setAttribute("cmProfundidade", cmProfundidade);
        request.setAttribute("kgPeso", kgPeso);
        request.setAttribute("valor", valor);
        request.setAttribute("aquisicao", aquisicao);
        request.setAttribute("categoria_codCategoria", categoria_codCategoria);
        request.setAttribute("artista_codArtista", artista_codArtista);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objObra.setCodObra(Integer.valueOf(codObra));
        objObra.setNomeObra(nomeObra);
        objObra.setCriacao(LocalDate.parse(criacao));
        objObra.setPeriodoArtistico(periodoArtistico);
        objObra.setTecnicas(tecnicas);
        objObra.setDescricao(descricao);
        objObra.setCmLargura(Double.valueOf(cmLargura));
        objObra.setCmAltura(Double.valueOf(cmAltura));
        objObra.setCmProfundidade(Double.valueOf(cmProfundidade));
        objObra.setKgPeso(Double.valueOf(kgPeso));
        objObra.setValor(Double.valueOf(valor));
        objObra.setAquisicao(LocalDate.parse(aquisicao));
        objObra.getCategoria_codCategoria().setCodCategoria(Integer.valueOf(categoria_codCategoria));
        objObra.getArtista_codArtista().setCodArtista(Integer.valueOf(artista_codArtista));
        objObraDao.alterar(objObra);
        request.setAttribute("mensagem", "Obra alterada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codObra", codObra);
        request.setAttribute("nomeObra", nomeObra);
        request.setAttribute("criacao", criacao);
        request.setAttribute("periodoArtistico", periodoArtistico);
        request.setAttribute("tecnicas", tecnicas);
        request.setAttribute("descricao", descricao);
        request.setAttribute("cmLargura", cmLargura);
        request.setAttribute("cmAltura", cmAltura);
        request.setAttribute("cmProfundidade", cmProfundidade);
        request.setAttribute("kgPeso", kgPeso);
        request.setAttribute("valor", valor);
        request.setAttribute("aquisicao", aquisicao);
        request.setAttribute("categoria_codCategoria", categoria_codCategoria);
        request.setAttribute("artista_codArtista", artista_codArtista);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objObra.setCodObra(Integer.valueOf(codObra));
        objObraDao.excluir(objObra);
        request.setAttribute("mensagem", "Obra excluída com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codObra", 0);
        request.setAttribute("nomeObra", "");
        request.setAttribute("criacao", "");
        request.setAttribute("periodoArtistico", "");
        request.setAttribute("tecnicas", "");
        request.setAttribute("descricao", "");
        request.setAttribute("cmLargura", "");
        request.setAttribute("cmAltura", "");
        request.setAttribute("cmProfundidade", "");
        request.setAttribute("kgPeso", "");
        request.setAttribute("valor", "");
        request.setAttribute("aquisicao", "");
        request.setAttribute("categoria_codCategoria", 0);
        request.setAttribute("artista_codArtista", 0);
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}