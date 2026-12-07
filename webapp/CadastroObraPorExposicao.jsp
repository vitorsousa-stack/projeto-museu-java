<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Obras por Exposição</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Obras por Exposição</h1>
        
        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ObraPorExposicaoControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codObraPorExposicao" value="${codObraPorExposicao}"/>
                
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
                
                <p><label>Exposição:</label>
                    <select name="exposicao_codExposicao" required>
                        <option value="">Selecione uma exposição</option>
                        <c:forEach var="exposicao" items="${listaExposicao}">
                            <c:choose>
                                <c:when test="${exposicao.codExposicao eq exposicao_codExposicao}">
                                    <option selected value="${exposicao.codExposicao}">${exposicao.nomeExposicao}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${exposicao.codExposicao}">${exposicao.nomeExposicao}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>
                
                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Adicionar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/ObraPorExposicaoControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>
            
            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ObraPorExposicaoControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>
        
        <c:if test="${not empty listaObraPorExposicao}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>OBRA</th>
                            <th>EXPOSIÇÃO</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="item" items="${listaObraPorExposicao}">
                            <tr>
                                <td>${item.codObraPorExposicao}</td>
                                <td>${item.obra_codObra.nomeObra}</td>
                                <td>${item.exposicao_codExposicao.nomeExposicao}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ObraPorExposicaoControlador">
                                            <input type="hidden" name="opcao" value="excluir"/>
                                            <input type="hidden" name="codObraPorExposicao" value="${item.codObraPorExposicao}"/>
                                            <button type="submit" class="btn-tabela btn-excluir">Remover</button>
                                        </form>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>
        
        <c:if test="${empty listaObraPorExposicao}">
            <div class="table-container">
                <div class="sem-dados">Nenhuma obra vinculada a exposição.</div>
            </div>
        </c:if>
    </body>
</html>