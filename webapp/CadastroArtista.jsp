<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Artistas</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

        <%--  Biblioteca que facilita a manipulação de elementos da página --%>
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

        <%-- Plugin que formata automaticamente campos de formulário --%>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery.mask/1.14.16/jquery.mask.min.js"></script>
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Artista</h1>

        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ArtistaControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codArtista" value="${codArtista}"/>

                <p><label>Nome do Artista:</label> <input type="text" name="nomeArtista" value="${nomeArtista}" required/> </p>
                <p><label>Nacionalidade:</label><input type="text" name="nacionalidade" value="${nacionalidade}"/></p>
                <p><label>Data de Nascimento:</label><input type="date" name="nascimento" value="${nascimento}" placeholder="dd/mm/aaaa" required/></p>
                <p><label>Data de Falecimento:</label><input type="date" name="falecimento" value="${falecimento}" placeholder="dd/mm/aaaa"/></p>
                <p><label>Biografia:</label><textarea name="biografia" rows="4">${biografia}</textarea></p>

                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Salvar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/ArtistaControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>

            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ArtistaControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>

        <c:if test="${not empty listaArtista}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>NOME</th>
                            <th>NACIONALIDADE</th>
                            <th>NASCIMENTO</th>
                            <th>FALECIMENTO</th>
                            <th>BIOGRAFIA</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="artista" items="${listaArtista}">
                            <tr>
                                <td>${artista.codArtista}</td>
                                <td>${artista.nomeArtista}</td>
                                <td>${artista.nacionalidade}</td>
                                <td>${artista.nascimentoFormatado}</td>
                                <td>${artista.falecimentoFormatado}</td>
                                <td class="texto-longo">${artista.biografia}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ArtistaControlador">
                                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                                            <input type="hidden" name="codArtista" value="${artista.codArtista}"/>
                                            <input type="hidden" name="nomeArtista" value="${artista.nomeArtista}"/>
                                            <input type="hidden" name="nacionalidade" value="${artista.nacionalidade}"/>
                                            <input type="hidden" name="nascimento" value="${artista.nascimento}"/>
                                            <input type="hidden" name="falecimento" value="${artista.falecimento}"/>
                                            <input type="hidden" name="biografia" value="${artista.biografia}"/>
                                            <button type="submit" class="btn-tabela btn-alterar">Alterar</button>
                                        </form>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ArtistaControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codArtista" value="${artista.codArtista}"/>
                                            <input type="hidden" name="nomeArtista" value="${artista.nomeArtista}"/>
                                            <input type="hidden" name="nacionalidade" value="${artista.nacionalidade}"/>
                                            <input type="hidden" name="nascimento" value="${artista.nascimento}"/>
                                            <input type="hidden" name="falecimento" value="${artista.falecimento}"/>
                                            <input type="hidden" name="biografia" value="${artista.biografia}"/>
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
        <c:if test="${empty listaArtista}">
            <div class="table-container">
                <div class="sem-dados">Nenhum artista cadastrado.</div>
            </div>
        </c:if>
    </body>
</html>