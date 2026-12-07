<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html> 
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Obras</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery.mask/1.14.16/jquery.mask.min.js"></script>
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Obra</h1>

        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ObraControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codObra" value="${codObra}"/>

                <p><label>Nome da Obra:</label><input type="text" name="nomeObra" value="${nomeObra}" required/></p>
                <p><label>Data de Criação:</label><input type="date" name="criacao" value="${criacao}" placeholder="dd/mm/aaaa"/></p>
                <p><label>Período Artístico:</label><input type="text" name="periodoArtistico" value="${periodoArtistico}" required/></p>
                <p><label>Técnicas:</label><input type="text" name="tecnicas" value="${tecnicas}"/></p>
                <p><label>Descrição:</label><textarea name="descricao" rows="4">${descricao}</textarea></p>
                <p><label>Largura (cm):</label><input type="number" name="cmLargura" value="${cmLargura}"/></p>
                <p><label>Altura (cm):</label><input type="number" name="cmAltura" value="${cmAltura}" /></p>
                <p><label>Profundidade (cm):</label><input type="number" id="cmProfundidade" name="cmProfundidade" value="${cmProfundidade}"/></p>
                <p><label>Peso (kg):</label><input type="number" name="kgPeso" value="${kgPeso}"/></p>
                <p><label>Valor:</label><input type="number" name="valor" value="${valor}"/></p>
                <p><label>Data de Aquisição:</label><input type="date" name="aquisicao" value="${aquisicao}" placeholder="dd/mm/aaaa" required/></p>
                <p><label>Categoria:</label>
                    <select name="categoria_codCategoria">
                        <c:forEach var="categoria" items="${listaCategoria}">
                            <c:choose>
                                <c:when test="${categoria.codCategoria eq categoria_codCategoria}">
                                    <option selected value="${categoria.codCategoria}">${categoria.nomeCategoria}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${categoria.codCategoria}">${categoria.nomeCategoria}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>
                <p><label>Artista:</label>
                    <select name="artista_codArtista">
                        <c:forEach var="artista" items="${listaArtista}">
                            <c:choose>
                                <c:when test="${artista.codArtista eq artista_codArtista}">
                                    <option selected value="${artista.codArtista}">${artista.nomeArtista}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${artista.codArtista}">${artista.nomeArtista}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Salvar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/ObraControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>

            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ObraControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>

        <c:if test="${not empty listaObra}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>NOME</th>
                            <th>CRIAÇÃO</th>
                            <th>PERÍODO</th>
                            <th>TÉCNICAS</th>
                            <th>DESCRIÇÃO</th>
                            <th>LARGURA</th>
                            <th>ALTURA</th>
                            <th>PROFUNDIDADE</th>
                            <th>PESO</th>
                            <th>VALOR</th>
                            <th>AQUISIÇÃO</th>
                            <th>CATEGORIA</th>
                            <th>ARTISTA</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="obra" items="${listaObra}">
                            <tr>
                                <td>${obra.codObra}</td>
                                <td>${obra.nomeObra}</td>
                                <td>${obra.criacaoFormatado}</td>
                                <td>${obra.periodoArtistico}</td>
                                <td>${obra.tecnicas}</td>
                                <td class="texto-longo">${obra.descricao}</td>
                                <td>${obra.cmLargura}</td>
                                <td>${obra.cmAltura}</td>
                                <td>${obra.cmProfundidade}</td>
                                <td>${obra.kgPeso}</td>
                                <td>R$${obra.valor}</td>
                                <td>${obra.aquisicaoFormatado}</td>
                                <td>${obra.categoria_codCategoria.nomeCategoria}</td>
                                <td>${obra.artista_codArtista.nomeArtista}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ObraControlador">
                                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                                            <input type="hidden" name="codObra" value="${obra.codObra}"/>
                                            <input type="hidden" name="nomeObra" value="${obra.nomeObra}"/>
                                            <input type="hidden" name="criacao" value="${obra.criacao}"/>
                                            <input type="hidden" name="periodoArtistico" value="${obra.periodoArtistico}"/>
                                            <input type="hidden" name="tecnicas" value="${obra.tecnicas}"/>
                                            <input type="hidden" name="descricao" value="${obra.descricao}"/>
                                            <input type="hidden" name="cmLargura" value="${obra.cmLargura}"/>
                                            <input type="hidden" name="cmAltura" value="${obra.cmAltura}"/>
                                            <input type="hidden" name="cmProfundidade" value="${obra.cmProfundidade}"/>
                                            <input type="hidden" name="kgPeso" value="${obra.kgPeso}"/>
                                            <input type="hidden" name="valor" value="${obra.valor}"/>
                                            <input type="hidden" name="aquisicao" value="${obra.aquisicao}"/>
                                            <input type="hidden" name="categoria_codCategoria" value="${obra.categoria_codCategoria.codCategoria}"/>
                                            <input type="hidden" name="artista_codArtista" value="${obra.artista_codArtista.codArtista}"/>
                                            <button type="submit" class="btn-tabela btn-alterar">Alterar</button>
                                        </form>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ObraControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codObra" value="${obra.codObra}"/>
                                            <input type="hidden" name="nomeObra" value="${obra.nomeObra}"/>
                                            <input type="hidden" name="criacao" value="${obra.criacao}"/>
                                            <input type="hidden" name="periodoArtistico" value="${obra.periodoArtistico}"/>
                                            <input type="hidden" name="tecnicas" value="${obra.tecnicas}"/>
                                            <input type="hidden" name="descricao" value="${obra.descricao}"/>
                                            <input type="hidden" name="cmLargura" value="${obra.cmLargura}"/>
                                            <input type="hidden" name="cmAltura" value="${obra.cmAltura}"/>
                                            <input type="hidden" name="cmProfundidade" value="${obra.cmProfundidade}"/>
                                            <input type="hidden" name="kgPeso" value="${obra.kgPeso}"/>
                                            <input type="hidden" name="valor" value="${obra.valor}"/>
                                            <input type="hidden" name="aquisicao" value="${obra.aquisicao}"/>
                                            <input type="hidden" name="categoria_codCategoria" value="${obra.categoria_codCategoria.codCategoria}"/>
                                            <input type="hidden" name="artista_codArtista" value="${obra.artista_codArtista.codArtista}"/>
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

        <c:if test="${empty listaObra}">
            <div class="table-container">
                <div class="sem-dados">Nenhuma obra cadastrada.</div>
            </div>
        </c:if>
    </body>
</html>