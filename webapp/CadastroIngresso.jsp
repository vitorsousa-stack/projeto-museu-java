<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Ingressos</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery.mask/1.14.16/jquery.mask.min.js"></script>
    </head>   
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Ingresso</h1>

        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/IngressoControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codIngresso" value="${codIngresso}"/>

                <p><label>Tipo:</label>
                    <select name="tipo" required>
                        <option value="">Selecione o tipo</option>
                        <option value="Inteira" ${tipo == 'Inteira' ? 'selected' : ''}>Inteira</option>
                        <option value="Meia" ${tipo == 'Meia' ? 'selected' : ''}>Meia</option>
                        <option value="Gratuito" ${tipo == 'Gratuito' ? 'selected' : ''}>Gratuito</option>
                    </select>
                </p>
                <p><label>Classe:</label>
                    <select name="classe" required>
                        <option value="">Selecione a classe</option>
                        <option value="Adulto" ${classe == 'Adulto' ? 'selected' : ''}>Adulto</option>
                        <option value="Idoso" ${classe == 'Idoso' ? 'selected' : ''}>Idoso</option>
                        <option value="Professor" ${classe == 'Professor' ? 'selected' : ''}>Professor</option>
                        <option value="Criança" ${classe == 'Criança' ? 'selected' : ''}>Criança</option>
                        <option value="Intercambista" ${classe == 'Intercambista' ? 'selected' : ''}>Intercambista</option>
                    </select>
                </p>
                <p><label>Data e Hora:</label><input type="datetime-local" name="dataHora" value="${dataHora}" required/></p>
                <p><label>Valor:</label><input type="text" name="valor" value="${valor}" required/></p>
                <p><label>Forma de Pagamento:</label>
                    <select name="formaPagamento" required>
                        <option value="">Selecione a forma de pagamento</option>
                        <option value="Dinheiro" ${formaPagamento == 'Dinheiro' ? 'selected' : ''}>Dinheiro</option>
                        <option value="Cartão Débito" ${formaPagamento == 'Cartão Débito' ? 'selected' : ''}>Cartão Débito</option>
                        <option value="Cartão Crédito" ${formaPagamento == 'Cartão Crédito' ? 'selected' : ''}>Cartão Crédito</option>
                        <option value="Pix" ${formaPagamento == 'Pix' ? 'selected' : ''}>Pix</option>
                        <option value="Vale" ${formaPagamento == 'Vale' ? 'selected' : ''}>Vale</option>
                    </select>
                </p>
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

                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Salvar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/IngressoControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>

            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/IngressoControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>

        <c:if test="${not empty listaIngresso}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>TIPO</th>
                            <th>CLASSE</th>
                            <th>DATA/HORA</th>
                            <th>VALOR</th>
                            <th>FORMA PAGAMENTO</th>
                            <th>VISITANTE</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="ingresso" items="${listaIngresso}">
                            <tr>
                                <td>${ingresso.codIngresso}</td>
                                <td>${ingresso.tipo}</td>
                                <td>${ingresso.classe}</td>
                                <td>${ingresso.dataHoraFormatado}</td>
                                <td>R$${ingresso.valor}</td>
                                <td>${ingresso.formaPagamento}</td>
                                <td>${ingresso.visitante_codVisitante.nomeVisitante}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/IngressoControlador">
                                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                                            <input type="hidden" name="codIngresso" value="${ingresso.codIngresso}"/>
                                            <input type="hidden" name="tipo" value="${ingresso.tipo}"/>
                                            <input type="hidden" name="classe" value="${ingresso.classe}"/>
                                            <input type="hidden" name="dataHora" value="${ingresso.dataHora}"/>
                                            <input type="hidden" name="valor" value="${ingresso.valor}"/>
                                            <input type="hidden" name="formaPagamento" value="${ingresso.formaPagamento}"/>
                                            <input type="hidden" name="visitante_codVisitante" value="${ingresso.visitante_codVisitante.codVisitante}"/>
                                            <button type="submit" class="btn-tabela btn-alterar">Alterar</button>
                                        </form>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/IngressoControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codIngresso" value="${ingresso.codIngresso}"/>
                                            <input type="hidden" name="tipo" value="${ingresso.tipo}"/>
                                            <input type="hidden" name="classe" value="${ingresso.classe}"/>
                                            <input type="hidden" name="dataHora" value="${ingresso.dataHora}"/>
                                            <input type="hidden" name="valor" value="${ingresso.valor}"/>
                                            <input type="hidden" name="formaPagamento" value="${ingresso.formaPagamento}"/>
                                            <input type="hidden" name="visitante_codVisitante" value="${ingresso.visitante_codVisitante.codVisitante}"/>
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

        <c:if test="${empty listaIngresso}">
            <div class="table-container">
                <div class="sem-dados">Nenhum ingresso cadastrado.</div>
            </div>
        </c:if>
    </body>
</html>