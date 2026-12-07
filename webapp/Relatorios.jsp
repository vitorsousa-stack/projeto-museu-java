<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Central de Relatórios - Museu</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Central de Relatórios Gerenciais</h1>

        <div class="table-container">
            <h2>1. Relatórios em PDF (JasperReports)</h2>
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Relatório</th>
                        <th>Propósito Gerencial</th>
                        <th>Ação</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>1</td>
                        <td><strong>Faturamento de Ingressos</strong></td>
                        <td>Arrecadação por tipo de ingresso (Inteira/Meia/Gratuito) e forma de pagamento.</td>
                        <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=pdf_ingressos" target="_blank" class="btn-tabela btn-alterar">Gerar PDF</a></td>
                    </tr>
                    <tr>
                        <td>2</td>
                        <td><strong>Faturamento das Lojinhas</strong></td>
                        <td>Desempenho financeiro e volume de vendas por unidade de loja do museu.</td>
                        <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=pdf_lojinhas" target="_blank" class="btn-tabela btn-alterar">Gerar PDF</a></td>
                    </tr>
                    <tr>
                        <td>3</td>
                        <td><strong>Catálogo e Avaliação do Acervo</strong></td>
                        <td>Listagem de obras, artistas, dimensões, peso e valor patrimonial segurado.</td>
                        <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=pdf_acervo" target="_blank" class="btn-tabela btn-alterar">Gerar PDF</a></td>
                    </tr>
                    <tr>
                        <td>4</td>
                        <td><strong>Agenda de Exposições e Curadoria</strong></td>
                        <td>Cronograma de exposições ativas/planejadas, galerias e curadores responsáveis.</td>
                        <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=pdf_exposicoes" target="_blank" class="btn-tabela btn-alterar">Gerar PDF</a></td>
                    </tr>
                    <tr>
                        <td>5</td>
                        <td><strong>Quadro de Funcionários e Cargos</strong></td>
                        <td>Equipe ativa, cargos, carga horária e salários base para controle de RH.</td>
                        <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=pdf_funcionarios" target="_blank" class="btn-tabela btn-alterar">Gerar PDF</a></td>
                    </tr>
                </tbody>
            </table>
        </div>

        <br/>

        <div class="table-container">
            <h2>2. Relatórios em Planilha Excel (Apache POI)</h2>
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Relatório</th>
                        <th>Propósito Gerencial</th>
                        <th>Ação</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>6</td>
                        <td><strong>Ranking de Produtos Mais Vendidos</strong></td>
                        <td>Itens ordenados por quantidade vendida e receita para reposição de estoque.</td>
                        <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=excel_produtos" class="btn-tabela btn-alterar">Baixar Excel (.xlsx)</a></td>
                    </tr>
                    <tr>
                        <td>7</td>
                        <td><strong>Doações Recebidas</strong></td>
                        <td>Controle de doações financeiras e materiais vinculadas às obras do acervo.</td>
                        <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=excel_doacoes" class="btn-tabela btn-alterar">Baixar Excel (.xlsx)</a></td>
                    </tr>
                    <tr>
                        <td>8</td>
                        <td><strong>Obras Alocadas por Exposição</strong></td>
                        <td>Mapeamento físico das obras expostas em cada galeria para conferência.</td>
                        <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=excel_obras_exposicao" class="btn-tabela btn-alterar">Baixar Excel (.xlsx)</a></td>
                    </tr>
                    <tr>
                        <td>9</td>
                        <td><strong>Consumo Geral dos Visitantes</strong></td>
                        <td>Histórico consolidado de gastos com ingressos e compras nas lojinhas por visitante.</td>
                        <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=excel_visitantes" class="btn-tabela btn-alterar">Baixar Excel (.xlsx)</a></td>
                    </tr>
                    <tr>
                        <td>10</td>
                        <td><strong>Auditoria do Sistema</strong></td>
                        <td>Registro histórico de inserções, alterações e exclusões realizadas no banco.</td>
                        <td><a href="${pageContext.request.contextPath}/RelatorioControlador?tipo=excel_auditoria" class="btn-tabela btn-alterar">Baixar Excel (.xlsx)</a></td>
                    </tr>
                </tbody>
            </table>
        </div>
    </body>
</html>