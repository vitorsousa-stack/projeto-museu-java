<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Doações</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery.mask/1.14.16/jquery.mask.min.js"></script>
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Doação</h1>

        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/DoacaoControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codDoacao" value="${codDoacao}"/>

                <p><label>Data e Hora da Doação:</label><input type="datetime-local" name="dataHora" value="${dataHora}" required/></p>
                <p><label>Tipo:</label><input type="text" name="tipo" value="${tipo}" placeholder="Ex: Financeira, Material, Obra" required/></p>
                <p><label>Materiais:</label><input type="text" name="materiais" value="${materiais}" placeholder="Ex: Tintas, Pincéis, Telas"/></p>
                <p><label>Valor:</label><input type="number"  name="valor" value="${valor}"/></p>
                <p><label>Obra:</label>
                    <select name="obra_codObra" required>
                        <option value="">Selecione uma obra</option>
                        <c:forEach var="obra" items="${listaObra}">
                            <c:choose>
                                <c:when test="${obra.codObra eq obra_codObra}">
                                    <option selected value="${obra.codObra}">${obra.nomeObra}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${obra.codObra}">${obra.nomeObra}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Salvar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/DoacaoControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>

            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/DoacaoControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>

        <c:if test="${not empty listaDoacao}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>DATA/HORA</th>
                            <th>TIPO</th>
                            <th>MATERIAIS</th>
                            <th>VALOR</th>
                            <th>OBRA</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="doacao" items="${listaDoacao}">
                            <tr>
                                <td>${doacao.codDoacao}</td>
                                <td>${doacao.dataHoraFormatado}</td>
                                <td>${doacao.tipo}</td>
                                <td>${doacao.materiais}</td>
                                <td>R$${doacao.valor}</td>
                                <td>${doacao.obra_codObra.nomeObra}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/DoacaoControlador">
                                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                                            <input type="hidden" name="codDoacao" value="${doacao.codDoacao}"/>
                                            <input type="hidden" name="dataHora" value="${doacao.dataHora}"/>
                                            <input type="hidden" name="tipo" value="${doacao.tipo}"/>
                                            <input type="hidden" name="materiais" value="${doacao.materiais}"/>
                                            <input type="hidden" name="valor" value="${doacao.valor}"/>
                                            <input type="hidden" name="obra_codObra" value="${doacao.obra_codObra.codObra}"/>
                                            <button type="submit" class="btn-tabela btn-alterar">Alterar</button>
                                        </form>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/DoacaoControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codDoacao" value="${doacao.codDoacao}"/>
                                            <input type="hidden" name="dataHora" value="${doacao.dataHora}"/>
                                            <input type="hidden" name="tipo" value="${doacao.tipo}"/>
                                            <input type="hidden" name="materiais" value="${doacao.materiais}"/>
                                            <input type="hidden" name="valor" value="${doacao.valor}"/>
                                            <input type="hidden" name="obra_codObra" value="${doacao.obra_codObra.codObra}"/>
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

        <c:if test="${empty listaDoacao}">
            <div class="table-container">
                <div class="sem-dados">Nenhuma doação cadastrada.</div>
            </div>
        </c:if>
    </body>
</html>