<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Exposições</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery.mask/1.14.16/jquery.mask.min.js"></script>
    </head> 
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Exposição</h1>

        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ExposicaoControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codExposicao" value="${codExposicao}"/>

                <p><label>Nome da Exposição:</label><input type="text" name="nomeExposicao" value="${nomeExposicao}" required/></p>
                <p><label>Status:</label>
                    <select name="status" required>
                        <option value="">Selecione um status</option>
                        <option value="Ativa" ${status == 'Ativa' ? 'selected' : ''}>Ativa</option>
                        <option value="Planejada" ${status == 'Planejada' ? 'selected' : ''}>Planejada</option>
                        <option value="Encerrada" ${status == 'Encerrada' ? 'selected' : ''}>Encerrada</option>
                    </select>
                </p>
                <p><label>Tema:</label><input type="text" name="tema" value="${tema}" required/></p>
                <p><label>Classificação Indicativa:</label><input type="number" name="classificacaoIndicativa" value="${classificacaoIndicativa}" min="0" max="18" placeholder="Ex: 0, 10, 14, 18" required/></p>
                <p><label>Local:</label><input type="text" name="local" value="${local}" placeholder="Ex: Sala 1, Pavilhão A" required/></p>
                <p><label>Horário de Funcionamento:</label><input type="text" name="horarioAtivo" value="${horarioAtivo}" placeholder="Ex: 09:00 às 18:00" required/></p>
                <p><label>Data de Início:</label><input type="date" name="dataInicio" value="${dataInicio}" placeholder="dd/mm/aaaa" required/></p>
                <p><label>Data de Fim:</label><input type="date" name="dataFim" value="${dataFim}" placeholder="dd/mm/aaaa"/></p>
                <p><label>Funcionário Responsável:</label>
                    <select name="funcionario_codFuncionario" required>
                        <option value="">Selecione um funcionário</option>
                        <c:forEach var="funcionario" items="${listaFuncionario}">
                            <c:choose>
                                <c:when test="${funcionario.codFuncionario eq funcionario_codFuncionario}">
                                    <option selected value="${funcionario.codFuncionario}">${funcionario.nomeFuncionario}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${funcionario.codFuncionario}">${funcionario.nomeFuncionario}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <p>
                    <label>Curador Responsável:</label>
                    <select name="curador_codCurador" required>
                        <option value="">Selecione um curador</option>
                        <c:forEach var="curador" items="${listaCurador}">
                            <c:choose>
                                <c:when test="${curador.codCurador eq curador_codCurador}">
                                    <option selected value="${curador.codCurador}">${curador.nomeCurador}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${curador.codCurador}">${curador.nomeCurador}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Salvar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/ExposicaoControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>

            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ExposicaoControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>

        <c:if test="${not empty listaExposicao}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>NOME</th>
                            <th>STATUS</th>
                            <th>TEMA</th>
                            <th>CLASSIFICAÇÃO</th>
                            <th>LOCAL</th>
                            <th>HORÁRIO</th>
                            <th>DATA INÍCIO</th>
                            <th>DATA FIM</th>
                            <th>FUNCIONÁRIO</th>
                            <th>CURADOR</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="exposicao" items="${listaExposicao}">
                            <tr>
                                <td>${exposicao.codExposicao}</td>
                                <td>${exposicao.nomeExposicao}</td>
                                <td>${exposicao.status}</td>
                                <td>${exposicao.tema}</td>
                                <td>${exposicao.classificacaoIndicativa}</td>
                                <td>${exposicao.local}</td>
                                <td>${exposicao.horarioAtivo}</td>
                                <td>${exposicao.dataInicioFormatado}</td>
                                <td>${exposicao.dataFimFormatado}</td>
                                <td>${exposicao.funcionario_codFuncionario.nomeFuncionario}</td>
                                <td>${exposicao.curador_codCurador.nomeCurador}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ExposicaoControlador">
                                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                                            <input type="hidden" name="codExposicao" value="${exposicao.codExposicao}"/>
                                            <input type="hidden" name="nomeExposicao" value="${exposicao.nomeExposicao}"/>
                                            <input type="hidden" name="status" value="${exposicao.status}"/>
                                            <input type="hidden" name="tema" value="${exposicao.tema}"/>
                                            <input type="hidden" name="classificacaoIndicativa" value="${exposicao.classificacaoIndicativa}"/>
                                            <input type="hidden" name="local" value="${exposicao.local}"/>
                                            <input type="hidden" name="horarioAtivo" value="${exposicao.horarioAtivo}"/>
                                            <input type="hidden" name="dataInicio" value="${exposicao.dataInicio}"/>
                                            <input type="hidden" name="dataFim" value="${exposicao.dataFim}"/>
                                            <input type="hidden" name="funcionario_codFuncionario" value="${exposicao.funcionario_codFuncionario.codFuncionario}"/>
                                            <input type="hidden" name="curador_codCurador" value="${exposicao.curador_codCurador.codCurador}"/>
                                            <button type="submit" class="btn-tabela btn-alterar">Alterar</button>
                                        </form>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ExposicaoControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codExposicao" value="${exposicao.codExposicao}"/>
                                            <input type="hidden" name="nomeExposicao" value="${exposicao.nomeExposicao}"/>
                                            <input type="hidden" name="status" value="${exposicao.status}"/>
                                            <input type="hidden" name="tema" value="${exposicao.tema}"/>
                                            <input type="hidden" name="classificacaoIndicativa" value="${exposicao.classificacaoIndicativa}"/>
                                            <input type="hidden" name="local" value="${exposicao.local}"/>
                                            <input type="hidden" name="horarioAtivo" value="${exposicao.horarioAtivo}"/>
                                            <input type="hidden" name="dataInicio" value="${exposicao.dataInicio}"/>
                                            <input type="hidden" name="dataFim" value="${exposicao.dataFim}"/>
                                            <input type="hidden" name="funcionario_codFuncionario" value="${exposicao.funcionario_codFuncionario.codFuncionario}"/>
                                            <input type="hidden" name="curador_codCurador" value="${exposicao.curador_codCurador.codCurador}"/>
                                            <button type="submit" class="btn-tabela btn-excluir">Excluir</button>
                                        </form>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>

        <c:if test="${empty listaExposicao}">
            <div class="table-container">
                <div class="sem-dados">Nenhuma exposição cadastrada.</div>
            </div>
        </c:if>
    </body>
</html>