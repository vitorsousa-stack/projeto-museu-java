package com.mycompany.projetomuseu.modelo.dao;

import java.io.OutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class RelatorioExcelDao {

    private CellStyle criarEstiloCabecalho(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        Font font = wb.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.WHITE.getIndex());
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        return style;
    }

    private CellStyle criarEstiloMoeda(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        DataFormat format = wb.createDataFormat();
        style.setDataFormat(format.getFormat("R$ #,##0.00"));
        return style;
    }

    private void ajustarColunas(Sheet sheet, int numColunas) {
        for (int i = 0; i < numColunas; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    // RELATÓRIO 6: Ranking de Produtos Mais Vendidos
    public void gerarRelatorioProdutosMaisVendidos(OutputStream out) throws Exception {
        String sql = "SELECT p.codProduto, p.nomeProduto, p.categoria, l.nomeLojinha, "
                   + "COALESCE(SUM(iv.quantidade), 0) AS qtdVendida, "
                   + "COALESCE(SUM(iv.valor), 0) AS totalArrecadado "
                   + "FROM produto p "
                   + "INNER JOIN lojinha l ON p.lojinha_codLojinha = l.codLojinha "
                   + "LEFT JOIN itensvenda iv ON p.codProduto = iv.produto_codProduto "
                   + "GROUP BY p.codProduto, p.nomeProduto, p.categoria, l.nomeLojinha "
                   + "ORDER BY qtdVendida DESC";

        try (Workbook wb = new XSSFWorkbook();
             Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Sheet sheet = wb.createSheet("Produtos Mais Vendidos");
            CellStyle headerStyle = criarEstiloCabecalho(wb);
            CellStyle moedaStyle = criarEstiloMoeda(wb);

            String[] colunas = {"Código", "Produto", "Categoria", "Lojinha", "Qtd. Vendida", "Total Arrecadado"};
            Row header = sheet.createRow(0);
            for (int i = 0; i < colunas.length; i++) {
                Cell c = header.createCell(i);
                c.setCellValue(colunas[i]);
                c.setCellStyle(headerStyle);
            }

            int rowNum = 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(rs.getInt("codProduto"));
                row.createCell(1).setCellValue(rs.getString("nomeProduto"));
                row.createCell(2).setCellValue(rs.getString("categoria"));
                row.createCell(3).setCellValue(rs.getString("nomeLojinha"));
                row.createCell(4).setCellValue(rs.getInt("qtdVendida"));
                Cell cellValor = row.createCell(5);
                cellValor.setCellValue(rs.getDouble("totalArrecadado"));
                cellValor.setCellStyle(moedaStyle);
            }

            ajustarColunas(sheet, colunas.length);
            wb.write(out);
        }
    }

    // RELATÓRIO 7: Doações Recebidas
    public void gerarRelatorioDoacoes(OutputStream out) throws Exception {
        String sql = "SELECT d.codDoacao, DATE_FORMAT(d.dataHora, '%d/%m/%Y %H:%i') AS dataFormatada, "
                   + "d.tipo, COALESCE(d.materiais, '-') AS materiais, COALESCE(d.valor, 0) AS valor, "
                   + "o.nomeObra, a.nomeArtista "
                   + "FROM doacao d "
                   + "INNER JOIN obra o ON d.obra_codObra = o.codObra "
                   + "INNER JOIN artista a ON o.artista_codArtista = a.codArtista "
                   + "ORDER BY d.dataHora DESC";

        try (Workbook wb = new XSSFWorkbook();
             Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Sheet sheet = wb.createSheet("Doações");
            CellStyle headerStyle = criarEstiloCabecalho(wb);
            CellStyle moedaStyle = criarEstiloMoeda(wb);

            String[] colunas = {"Código", "Data/Hora", "Tipo", "Materiais", "Valor (R$)", "Obra Vinculada", "Artista"};
            Row header = sheet.createRow(0);
            for (int i = 0; i < colunas.length; i++) {
                Cell c = header.createCell(i);
                c.setCellValue(colunas[i]);
                c.setCellStyle(headerStyle);
            }

            int rowNum = 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(rs.getInt("codDoacao"));
                row.createCell(1).setCellValue(rs.getString("dataFormatada"));
                row.createCell(2).setCellValue(rs.getString("tipo"));
                row.createCell(3).setCellValue(rs.getString("materiais"));
                Cell cellValor = row.createCell(4);
                cellValor.setCellValue(rs.getDouble("valor"));
                cellValor.setCellStyle(moedaStyle);
                row.createCell(5).setCellValue(rs.getString("nomeObra"));
                row.createCell(6).setCellValue(rs.getString("nomeArtista"));
            }

            ajustarColunas(sheet, colunas.length);
            wb.write(out);
        }
    }

    // RELATÓRIO 8: Obras Alocadas por Exposição
    public void gerarRelatorioObrasPorExposicao(OutputStream out) throws Exception {
        String sql = "SELECT e.nomeExposicao, e.status, e.local, o.nomeObra, o.periodoArtistico, a.nomeArtista "
                   + "FROM obraporexposicao ope "
                   + "INNER JOIN exposicao e ON ope.exposicao_codExposicao = e.CodExposicao "
                   + "INNER JOIN obra o ON ope.obra_codObra = o.codObra "
                   + "INNER JOIN artista a ON o.artista_codArtista = a.codArtista "
                   + "ORDER BY e.nomeExposicao, o.nomeObra";

        try (Workbook wb = new XSSFWorkbook();
             Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Sheet sheet = wb.createSheet("Obras por Exposição");
            CellStyle headerStyle = criarEstiloCabecalho(wb);

            String[] colunas = {"Exposição", "Status", "Galeria/Local", "Obra", "Período Artístico", "Artista"};
            Row header = sheet.createRow(0);
            for (int i = 0; i < colunas.length; i++) {
                Cell c = header.createCell(i);
                c.setCellValue(colunas[i]);
                c.setCellStyle(headerStyle);
            }

            int rowNum = 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(rs.getString("nomeExposicao"));
                row.createCell(1).setCellValue(rs.getString("status"));
                row.createCell(2).setCellValue(rs.getString("local"));
                row.createCell(3).setCellValue(rs.getString("nomeObra"));
                row.createCell(4).setCellValue(rs.getString("periodoArtistico"));
                row.createCell(5).setCellValue(rs.getString("nomeArtista"));
            }

            ajustarColunas(sheet, colunas.length);
            wb.write(out);
        }
    }

    // RELATÓRIO 9: Histórico de Consumo dos Visitantes
    public void gerarRelatorioConsumoVisitantes(OutputStream out) throws Exception {
        String sql = "SELECT v.codVisitante, v.nomeVisitante, v.cpf, "
                   + "(SELECT COUNT(*) FROM ingresso i WHERE i.visitante_codVisitante = v.codVisitante) AS qtdIngressos, "
                   + "(SELECT COALESCE(SUM(i.valor), 0) FROM ingresso i WHERE i.visitante_codVisitante = v.codVisitante) AS totalIngressos, "
                   + "(SELECT COALESCE(SUM(iv.valor), 0) FROM venda vd INNER JOIN itensvenda iv ON vd.codVenda = iv.venda_codVenda WHERE vd.visitante_codVisitante = v.codVisitante) AS totalLojinha "
                   + "FROM visitante v ORDER BY v.nomeVisitante";

        try (Workbook wb = new XSSFWorkbook();
             Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Sheet sheet = wb.createSheet("Consumo Visitantes");
            CellStyle headerStyle = criarEstiloCabecalho(wb);
            CellStyle moedaStyle = criarEstiloMoeda(wb);

            String[] colunas = {"Código", "Visitante", "CPF", "Qtd. Ingressos", "Gasto Ingressos", "Gasto Lojinhas", "Total Geral"};
            Row header = sheet.createRow(0);
            for (int i = 0; i < colunas.length; i++) {
                Cell c = header.createCell(i);
                c.setCellValue(colunas[i]);
                c.setCellStyle(headerStyle);
            }

            int rowNum = 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                double gIng = rs.getDouble("totalIngressos");
                double gLoj = rs.getDouble("totalLojinha");

                row.createCell(0).setCellValue(rs.getInt("codVisitante"));
                row.createCell(1).setCellValue(rs.getString("nomeVisitante"));
                row.createCell(2).setCellValue(rs.getString("cpf"));
                row.createCell(3).setCellValue(rs.getInt("qtdIngressos"));

                Cell cIng = row.createCell(4);
                cIng.setCellValue(gIng);
                cIng.setCellStyle(moedaStyle);

                Cell cLoj = row.createCell(5);
                cLoj.setCellValue(gLoj);
                cLoj.setCellStyle(moedaStyle);

                Cell cTot = row.createCell(6);
                cTot.setCellValue(gIng + gLoj);
                cTot.setCellStyle(moedaStyle);
            }

            ajustarColunas(sheet, colunas.length);
            wb.write(out);
        }
    }

    // RELATÓRIO 10: Log de Auditoria do Sistema
    public void gerarRelatorioAuditoria(OutputStream out) throws Exception {
        String sql = "SELECT codAuditoria, tabela, acao, DATE_FORMAT(dataHora, '%d/%m/%Y %H:%i:%s') AS dataHoraFmt, usuario "
                   + "FROM auditoria ORDER BY codAuditoria DESC LIMIT 200";

        try (Workbook wb = new XSSFWorkbook();
             Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Sheet sheet = wb.createSheet("Auditoria");
            CellStyle headerStyle = criarEstiloCabecalho(wb);

            String[] colunas = {"ID", "Tabela Afetada", "Ação Registrada", "Data e Hora", "Usuário Banco"};
            Row header = sheet.createRow(0);
            for (int i = 0; i < colunas.length; i++) {
                Cell c = header.createCell(i);
                c.setCellValue(colunas[i]);
                c.setCellStyle(headerStyle);
            }

            int rowNum = 1;
            while (rs.next()) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(rs.getInt("codAuditoria"));
                row.createCell(1).setCellValue(rs.getString("tabela"));
                row.createCell(2).setCellValue(rs.getString("acao"));
                row.createCell(3).setCellValue(rs.getString("dataHoraFmt"));
                row.createCell(4).setCellValue(rs.getString("usuario"));
            }

            ajustarColunas(sheet, colunas.length);
            wb.write(out);
        }
    }
}