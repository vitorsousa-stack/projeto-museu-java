<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Recuperar Senha - Museu Cultural</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Recuperar Senha</h1>

        <div class="form-container auth-container">
            <p class="texto-explicativo">Informe o e-mail utilizado no cadastro. Você receberá um link para criar uma nova senha.</p>
            <form method="post"action="${pageContext.request.contextPath}${URL_BASE}/RecuperacaoSenhaControlador">
                <input type="hidden" name="opcao" value="solicitar"/><p>
                    <label>E-mail:</label><input type="email" name="email" required></p>

                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Enviar Link</button>
                    <a href="${pageContext.request.contextPath}/login.jsp" class="btn-link-cancelar">Voltar</a>
                </div>
            </form>
        </div>
        <c:if test="${not empty mensagem}">
            <div class="mensagem">
                ${mensagem}
            </div>
        </c:if>
    </body>
</html>