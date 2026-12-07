<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Curadores</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery.mask/1.14.16/jquery.mask.min.js"></script>

        <script>
            $(document).ready(function () {
                $('#cpf').mask('000.000.000-00');
                $('#telefone').mask('(00) 00000-0000');
            });
        </script>
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Curador</h1>

        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CuradorControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codCurador" value="${codCurador}"/>

                <p><label>Nome do Curador:</label><input type="text" name="nomeCurador" value="${nomeCurador}" required/></p>
                <p><label>CPF:</label><input type="text" id="cpf" name="cpf" value="${cpf}" class="masked-input" required/></p>
                <p><label>Salário:</label><input type="number" name="salario" value="${salario}" required/></p>
                <p><label>Titulação:</label><input type="text" name="titulacao" value="${titulacao}" required/></p>
                <p><label>Formação:</label><input type="text" name="formacao" value="${formacao}"/></p>
                <p><label>Telefone:</label><input type="text" id="telefone" name="telefone" value="${telefone}" class="masked-input" required/></p>
                <p><label>Email:</label><input type="email" name="email" value="${email}"/></p>

                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Salvar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/CuradorControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>

            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CuradorControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>

        <c:if test="${not empty listaCurador}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>NOME</th>
                            <th>CPF</th>
                            <th>SALÁRIO</th>
                            <th>TITULAÇÃO</th>
                            <th>FORMAÇÃO</th>
                            <th>TELEFONE</th>
                            <th>EMAIL</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="curador" items="${listaCurador}">
                            <tr>
                                <td>${curador.codCurador}</td>
                                <td>${curador.nomeCurador}</td>
                                <td>${curador.cpf}</td>
                                <td>R$${curador.salario}</td>
                                <td>${curador.titulacao}</td>
                                <td>${curador.formacao}</td>
                                <td>${curador.telefone}</td>
                                <td>${curador.email}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CuradorControlador">
                                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                                            <input type="hidden" name="codCurador" value="${curador.codCurador}"/>
                                            <input type="hidden" name="nomeCurador" value="${curador.nomeCurador}"/>
                                            <input type="hidden" name="cpf" value="${curador.cpf}"/>
                                            <input type="hidden" name="salario" value="${curador.salario}"/>
                                            <input type="hidden" name="titulacao" value="${curador.titulacao}"/>
                                            <input type="hidden" name="formacao" value="${curador.formacao}"/>
                                            <input type="hidden" name="telefone" value="${curador.telefone}"/>
                                            <input type="hidden" name="email" value="${curador.email}"/>
                                            <button type="submit" class="btn-tabela btn-alterar">Alterar</button>
                                        </form>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CuradorControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codCurador" value="${curador.codCurador}"/>
                                            <input type="hidden" name="nomeCurador" value="${curador.nomeCurador}"/>
                                            <input type="hidden" name="cpf" value="${curador.cpf}"/>
                                            <input type="hidden" name="salario" value="${curador.salario}"/>
                                            <input type="hidden" name="titulacao" value="${curador.titulacao}"/>
                                            <input type="hidden" name="formacao" value="${curador.formacao}"/>
                                            <input type="hidden" name="telefone" value="${curador.telefone}"/>
                                            <input type="hidden" name="email" value="${curador.email}"/>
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

        <c:if test="${empty listaCurador}">
            <div class="table-container">
                <div class="sem-dados">Nenhum curador cadastrado.</div>
            </div>
        </c:if>
    </body>
</html>