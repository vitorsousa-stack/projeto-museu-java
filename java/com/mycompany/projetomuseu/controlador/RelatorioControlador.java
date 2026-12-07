package com.mycompany.projetomuseu.controlador;

import com.mycompany.projetomuseu.modelo.dao.ConnectionFactory;
import com.mycompany.projetomuseu.modelo.dao.RelatorioExcelDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

@WebServlet(name = "RelatorioControlador", urlPatterns = {"/RelatorioControlador"})
public class RelatorioControlador extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String tipo = request.getParameter("tipo");
        if (tipo == null) {
            response.sendRedirect("Relatorios.jsp");
            return;
        }

        try {
            // ================= RELATÓRIOS EXCEL (APACHE POI) =================
            if (tipo.startsWith("excel_")) {
                RelatorioExcelDao excelDAO = new RelatorioExcelDao();
                response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

                switch (tipo) {
                    case "excel_produtos":
                        response.setHeader("Content-Disposition", "attachment; filename=Relatorio_Produtos_Mais_Vendidos.xlsx");
                        excelDAO.gerarRelatorioProdutosMaisVendidos(response.getOutputStream());
                        break;
                    case "excel_doacoes":
                        response.setHeader("Content-Disposition", "attachment; filename=Relatorio_Doacoes.xlsx");
                        excelDAO.gerarRelatorioDoacoes(response.getOutputStream());
                        break;
                    case "excel_obras_exposicao":
                        response.setHeader("Content-Disposition", "attachment; filename=Relatorio_Obras_Por_Exposicao.xlsx");
                        excelDAO.gerarRelatorioObrasPorExposicao(response.getOutputStream());
                        break;
                    case "excel_visitantes":
                        response.setHeader("Content-Disposition", "attachment; filename=Relatorio_Consumo_Visitantes.xlsx");
                        excelDAO.gerarRelatorioConsumoVisitantes(response.getOutputStream());
                        break;
                    case "excel_auditoria":
                        response.setHeader("Content-Disposition", "attachment; filename=Relatorio_Auditoria.xlsx");
                        excelDAO.gerarRelatorioAuditoria(response.getOutputStream());
                        break;
                }
                response.getOutputStream().flush();
            }

            // ================= RELATÓRIOS PDF (JASPERREPORTS) =================
            else if (tipo.startsWith("pdf_")) {
                String arquivoJrxml = "";
                String nomeDownload = "";

                switch (tipo) {
                    case "pdf_ingressos":
                        arquivoJrxml = "/relatorios/rel_ingressos.xml";
                        nomeDownload = "Relatorio_Faturamento_Ingressos.pdf";
                        break;
                    case "pdf_lojinhas":
                        arquivoJrxml = "/relatorios/rel_lojinhas.xml";
                        nomeDownload = "Relatorio_Faturamento_Lojinhas.pdf";
                        break;
                    case "pdf_acervo":
                        arquivoJrxml = "/relatorios/rel_acervo.xml";
                        nomeDownload = "Relatorio_Catalogo_Acervo.pdf";
                        break;
                    case "pdf_exposicoes":
                        arquivoJrxml = "/relatorios/rel_exposicoes.xml";
                        nomeDownload = "Relatorio_Agenda_Exposicoes.pdf";
                        break;
                    case "pdf_funcionarios":
                        arquivoJrxml = "/relatorios/rel_funcionarios.xml";
                        nomeDownload = "Relatorio_Quadro_Funcionarios.pdf";
                        break;
                }

                try (Connection con = ConnectionFactory.getInstance().getConnection();
                     InputStream jrxmlStream = getServletContext().getResourceAsStream(arquivoJrxml)) {

                    if (jrxmlStream == null) {
                        throw new ServletException("Arquivo " + arquivoJrxml + " não encontrado na pasta Web Pages/relatorios!");
                    }

                    net.sf.jasperreports.engine.JasperReport jasperReport =
                            net.sf.jasperreports.engine.JasperCompileManager.compileReport(jrxmlStream);

                    JasperPrint print = JasperFillManager.fillReport(jasperReport, new HashMap<>(), con);
                    response.setContentType("application/pdf");
                    response.setHeader("Content-Disposition", "inline; filename=" + nomeDownload);
                    JasperExportManager.exportReportToPdfStream(print, response.getOutputStream());
                    response.getOutputStream().flush();
                }
            }

        } catch (Exception e) {
            throw new ServletException("Erro ao gerar relatório: " + e.getMessage(), e);
        }
    }
}