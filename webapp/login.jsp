<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Login - Museu Cultural</title>
        <link rel="stylesheet"href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Login</h1>

        <div class="form-container auth-container">
            <form method="post"action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">

                <input type="hidden" name="opcao" value="login"/>
                <p><label>Nome de usuário:</label><input type="text" name="username" required autocomplete="username"></p>
                <p><label>Senha:</label><input type="password" name="password" required autocomplete="current-password"></p>

                <div class="form-actions">
                    <button type="submit"class="btn-salvar">Entrar</button>
                </div>

            </form>
            <div class="auth-links">
                <a href="${pageContext.request.contextPath}/CadastroUsuario.jsp">Cadastrar usuário</a>
                <a href="${pageContext.request.contextPath}/RecuperarSenha.jsp">Esqueci minha senha</a>
            </div>
        </div>
        <c:if test="${not empty mensagem}">
            <div class="mensagem">
                ${mensagem}
            </div>
        </c:if>
    </body>
</html>