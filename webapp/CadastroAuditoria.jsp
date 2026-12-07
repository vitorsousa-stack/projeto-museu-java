<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=latin1">
        <title>Auditoria</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Tabela Auditoria</h1>

        <div class="table-container">
            <c:if test="${not empty listaAuditoria}">
                <table border="1">
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>TABELA</th>
                            <th>AÇÃO</th>
                            <th>DATA/HORA</th>
                            <th>USUÁRIO</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="auditoria" items="${listaAuditoria}">
                            <tr>
                                <td>${auditoria.codAuditoria}</td>
                                <td>${auditoria.tabela}</td>
                                <td class="descricao-cell">${auditoria.acao}</td>
                                <td>${auditoria.dataHora.toString().replace('T', ' ')}</td>
                                <td>${auditoria.usuario}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:if>
            <c:if test="${empty listaAuditoria}">
                <p>Nenhum registro de auditoria encontrado.</p>
            </c:if>
        </div>
    </body>
</html>