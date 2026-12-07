<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Usuário - Museu Cultural</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Cadastrar Usuário</h1>

        <div class="form-container auth-container">
            <form method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
                <input type="hidden" name="opcao" value="cadastrar"/>

                <p><label>Nome de usuário:</label><input type="text" name="username" required></p>
                <p><label>E-mail:</label><input type="email" name="email" required></p>
                <p><label>Senha:</label><input type="password" name="password" required></p>

                <div class="form-actions">
                    <button type="submit" class="btn-salvar"> Cadastrar</button>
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