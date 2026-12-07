package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.ArtistaDao;
import com.mycompany.projetomuseu.modelo.entidade.Artista;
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

@WebServlet(WebConstante.BASE_PATH + "/ArtistaControlador")
public class ArtistaControlador extends HttpServlet {

    String codArtista = "", nomeArtista = "", nacionalidade = "", nascimento = "", falecimento = "", biografia = "", opcao = "";
    private Artista objArtista = new Artista();
    private ArtistaDao objArtistaDao = new ArtistaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codArtista = request.getParameter("codArtista");
            nomeArtista = request.getParameter("nomeArtista");
            nacionalidade = request.getParameter("nacionalidade");
            nascimento = request.getParameter("nascimento");
            falecimento = request.getParameter("falecimento");
            biografia = request.getParameter("biografia");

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
        objArtista.setNomeArtista(nomeArtista);
        objArtista.setNacionalidade(nacionalidade);
        objArtista.setNascimento(LocalDate.parse(nascimento));
        objArtista.setFalecimento(LocalDate.parse(falecimento));
        objArtista.setBiografia(biografia);
        objArtistaDao.salvar(objArtista);
        request.setAttribute("mensagem", "Artista cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Artista> listaArtista = objArtistaDao.buscarTodosArtistas();
        request.setAttribute("listaArtista", listaArtista);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroArtista.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codArtista", codArtista);
        request.setAttribute("nomeArtista", nomeArtista);
        request.setAttribute("nacionalidade", nacionalidade);
        request.setAttribute("nascimento", nascimento);
        request.setAttribute("falecimento", falecimento);
        request.setAttribute("biografia", biografia);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objArtista.setCodArtista(Integer.valueOf(codArtista));
        objArtista.setNomeArtista(nomeArtista);
        objArtista.setNacionalidade(nacionalidade);
        objArtista.setNascimento(LocalDate.parse(nascimento));
        objArtista.setFalecimento(LocalDate.parse(falecimento));
        objArtista.setBiografia(biografia);
        objArtistaDao.alterar(objArtista);
        request.setAttribute("mensagem", "Artista alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codArtista", codArtista);
        request.setAttribute("nomeArtista", nomeArtista);
        request.setAttribute("nacionalidade", nacionalidade);
        request.setAttribute("nascimento", nascimento);
        request.setAttribute("falecimento", falecimento);
        request.setAttribute("biografia", biografia);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objArtista.setCodArtista(Integer.valueOf(codArtista));
        objArtistaDao.excluir(objArtista);
        request.setAttribute("mensagem", "Artista excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codArtista", 0);
        request.setAttribute("nomeArtista", "");
        request.setAttribute("nacionalidade", "");
        request.setAttribute("nascimento", "");
        request.setAttribute("falecimento", "");
        request.setAttribute("biografia", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}