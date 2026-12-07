<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Vendas</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Venda</h1>
        
        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codVenda" value="${codVenda}"/>
                
                <p><label>Visitante:</label>
                    <select name="visitante_codVisitante" required>
                        <option value="">Selecione um visitante</option>
                        <c:forEach var="visitante" items="${listaVisitante}">
                            <c:choose>
                                <c:when test="${visitante.codVisitante eq visitante_codVisitante}">
                                    <option selected value="${visitante.codVisitante}">${visitante.nomeVisitante}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${visitante.codVisitante}">${visitante.nomeVisitante}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>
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
                
                <p><label>Data:</label><input type="text" value="${data}" disabled style="background: #f0f0f0; width: 100%; padding: 10px 12px; border: 1px solid rgba(178,34,34,0.2); border-radius: 6px; box-sizing: border-box;"/>
                    <span style="font-size: 11px; color: #999;">(Gerada automaticamente)</span></p>
                
                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Criar Venda</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/VendaControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>
            
            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>
        
        <c:if test="${not empty listaVenda}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>DATA</th>
                            <th>VISITANTE</th>
                            <th>LOJINHA</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="venda" items="${listaVenda}">
                            <tr>
                                <td>${venda.codVenda}</td>
                                <td>${venda.dataFormatado}</td>
                                <td>${venda.visitante_codVisitante.nomeVisitante}</td>
                                <td>${venda.lojinha_codLojinha.nomeLojinha}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codVenda" value="${venda.codVenda}"/>
                                            <input type="hidden" name="visitante_codVisitante" value="${venda.visitante_codVisitante.codVisitante}"/>
                                            <input type="hidden" name="lojinha_codLojinha" value="${venda.lojinha_codLojinha.codLojinha}"/>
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
            
            
        
        <c:if test="${empty listaVenda}">
            <div class="table-container">
                <div class="sem-dados">Nenhuma venda cadastrada.</div>
            </div>
        </c:if>
    </body>
</html>