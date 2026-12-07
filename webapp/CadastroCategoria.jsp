<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Categorias</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Categoria</h1>

        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codCategoria" value="${codCategoria}"/>

                <p><label>Nome da Categoria:</label><input type="text" name="nomeCategoria" value="${nomeCategoria}" required/></p>
                <p><label>Descrição:</label><textarea name="descricao" rows="4">${descricao}</textarea></p>

                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Salvar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>

            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>

        <c:if test="${not empty listaCategoria}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>NOME</th>
                            <th>DESCRIÇÃO</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="categoria" items="${listaCategoria}">
                            <tr>
                                <td>${categoria.codCategoria}</td>
                                <td>${categoria.nomeCategoria}</td>
                                <td class="texto-longo">${categoria.descricao}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador">
                                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                                            <input type="hidden" name="codCategoria" value="${categoria.codCategoria}"/>
                                            <input type="hidden" name="nomeCategoria" value="${categoria.nomeCategoria}"/>
                                            <input type="hidden" name="descricao" value="${categoria.descricao}"/>
                                            <button type="submit" class="btn-tabela btn-alterar">Alterar</button>
                                        </form>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codCategoria" value="${categoria.codCategoria}"/>
                                            <input type="hidden" name="nomeCategoria" value="${categoria.nomeCategoria}"/>
                                            <input type="hidden" name="descricao" value="${categoria.descricao}"/>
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

        <c:if test="${empty listaCategoria}">
            <div class="table-container">
                <div class="sem-dados">Nenhuma categoria cadastrada.</div>
            </div>
        </c:if>
    </body>
</html>