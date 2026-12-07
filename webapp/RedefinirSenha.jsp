<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Nova Senha - Museu Cultural</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Nova Senha</h1>

        <c:choose>
            <c:when test="${not empty token}">
                <div class="form-container auth-container">
                    <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/RecuperacaoSenhaControlador">
                        <input type="hidden" name="opcao" value="redefinir"/>
                        <input type="hidden" name="token" value="${token}"/>
                        <p><label>Nova senha:</label><input type="password" name="novaSenha" required></p>
                        <p><label>Confirmar nova senha:</label><input type="password" name="confirmarSenha" required></p>

                        <div class="form-actions">
                            <button type="submit" class="btn-salvar">Alterar Senha</button>
                        </div>
                    </form>
                </div>
            </c:when>
            <c:otherwise>
                <div class="mensagem">Link de recuperação inválido. Solicite um novo link.</div>
                <div class="auth-links">
                    <a href="${pageContext.request.contextPath}/RecuperarSenha.jsp">Solicitar nova recuperação</a>
                </div>
            </c:otherwise>
        </c:choose>
        <c:if test="${not empty mensagem}">
            <div class="mensagem">
                ${mensagem}
            </div>
        </c:if>
    </body>
</html>