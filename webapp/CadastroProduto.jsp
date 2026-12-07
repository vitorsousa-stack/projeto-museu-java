<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Produtos</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery.mask/1.14.16/jquery.mask.min.js"></script>
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Produto</h1>

        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codProduto" value="${codProduto}"/>

                <p><label>Nome do Produto:</label><input type="text" name="nomeProduto" value="${nomeProduto}" required/></p>
                <p><label>Categoria:</label><input type="text" name="categoria" value="${categoria}" placeholder="Ex: Livros, Souvenirs, Alimentação" required/></p>
                <p><label>Preço:</label><input type="text" name="preco" value="${preco}" required/></p>
                <p><label>Descrição:</label><textarea name="descricao" rows="4">${descricao}</textarea></p>
                <p><label>Lojinha:</label>
                    <select name="lojinha_codLojinha" required>
                        <option value="">Selecione uma lojinha</option>
                        <c:forEach var="lojinha" items="${listaLojinha}">
                            <c:choose>
                                <c:when test="${lojinha.codLojinha eq lojinha_codLojinha}">
                                    <option selected value="${lojinha.codLojinha}">${lojinha.nomeLojinha}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${lojinha.codLojinha}">${lojinha.nomeLojinha}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Salvar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>

            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>

        <c:if test="${not empty listaProduto}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>NOME</th>
                            <th>CATEGORIA</th>
                            <th>PREÇO</th>
                            <th>DESCRIÇÃO</th>
                            <th>LOJINHA</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="produto" items="${listaProduto}">
                            <tr>
                                <td>${produto.codProduto}</td>
                                <td>${produto.nomeProduto}</td>
                                <td>${produto.categoria}</td>
                                <td>R$${produto.preco}</td>
                                <td class="texto-longo">${produto.descricao}</td>
                                <td>${produto.lojinha.nomeLojinha}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                                            <input type="hidden" name="codProduto" value="${produto.codProduto}"/>
                                            <input type="hidden" name="nomeProduto" value="${produto.nomeProduto}"/>
                                            <input type="hidden" name="categoria" value="${produto.categoria}"/>
                                            <input type="hidden" name="preco" value="${produto.preco}"/>
                                            <input type="hidden" name="descricao" value="${produto.descricao}"/>
                                            <input type="hidden" name="lojinha_codLojinha" value="${produto.lojinha.codLojinha}"/>
                                            <button type="submit" class="btn-tabela btn-alterar">Alterar</button>
                                        </form>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codProduto" value="${produto.codProduto}"/>
                                            <input type="hidden" name="nomeProduto" value="${produto.nomeProduto}"/>
                                            <input type="hidden" name="categoria" value="${produto.categoria}"/>
                                            <input type="hidden" name="preco" value="${produto.preco}"/>
                                            <input type="hidden" name="descricao" value="${produto.descricao}"/>
                                            <input type="hidden" name="lojinha_codLojinha" value="${produto.lojinha.codLojinha}"/>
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

        <c:if test="${empty listaProduto}">
            <div class="table-container">
                <div class="sem-dados">Nenhum produto cadastrado.</div>
            </div>
        </c:if>
    </body>
</html>