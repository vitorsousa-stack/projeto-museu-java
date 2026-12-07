<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Lojinhas</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery.mask/1.14.16/jquery.mask.min.js"></script>

        <script>
            $(document).ready(function () {
                $('#telefone').mask('(00) 00000-0000');
            });
        </script>
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Lojinha</h1>

        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/LojinhaControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codLojinha" value="${codLojinha}"/>

                <p><label>Nome da Lojinha:</label><input type="text" name="nomeLojinha" value="${nomeLojinha}" required/></p>
                <p><label>Localização:</label><input type="text" name="localizacao" value="${localizacao}" placeholder="Ex: Área - Local" required/></p>
                <p><label>Telefone:</label><input type="text" id="telefone" name="telefone" value="${telefone}" class="masked-input" required/></p>
                <p><label>Funcionário Responsável:</label>
                    <select name="funcionario_codFuncionario" required>
                        <option value="">Selecione um funcionário</option>
                        <c:forEach var="funcionario" items="${listaFuncionario}">
                            <c:choose>
                                <c:when test="${funcionario.codFuncionario eq funcionario_codFuncionario}">
                                    <option selected value="${funcionario.codFuncionario}">${funcionario.nomeFuncionario}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${funcionario.codFuncionario}">${funcionario.nomeFuncionario}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Salvar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/LojinhaControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>

            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/LojinhaControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>

        <c:if test="${not empty listaLojinha}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>NOME</th>
                            <th>LOCALIZAÇÃO</th>
                            <th>TELEFONE</th>
                            <th>FUNCIONÁRIO</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="lojinha" items="${listaLojinha}">
                            <tr>
                                <td>${lojinha.codLojinha}</td>
                                <td>${lojinha.nomeLojinha}</td>
                                <td>${lojinha.localizacao}</td>
                                <td>${lojinha.telefone}</td>
                                <td>${lojinha.funcionario_codFuncionario.nomeFuncionario}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/LojinhaControlador">
                                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                                            <input type="hidden" name="codLojinha" value="${lojinha.codLojinha}"/>
                                            <input type="hidden" name="nomeLojinha" value="${lojinha.nomeLojinha}"/>
                                            <input type="hidden" name="localizacao" value="${lojinha.localizacao}"/>
                                            <input type="hidden" name="telefone" value="${lojinha.telefone}"/>
                                            <input type="hidden" name="funcionario_codFuncionario" value="${lojinha.funcionario_codFuncionario.codFuncionario}"/>
                                            <button type="submit" class="btn-tabela btn-alterar">Alterar</button>
                                        </form>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/LojinhaControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codLojinha" value="${lojinha.codLojinha}"/>
                                            <input type="hidden" name="nomeLojinha" value="${lojinha.nomeLojinha}"/>
                                            <input type="hidden" name="localizacao" value="${lojinha.localizacao}"/>
                                            <input type="hidden" name="telefone" value="${lojinha.telefone}"/>
                                            <input type="hidden" name="funcionario_codFuncionario" value="${lojinha.funcionario_codFuncionario.codFuncionario}"/>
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

        <c:if test="${empty listaLojinha}">
            <div class="table-container">
                <div class="sem-dados">Nenhuma lojinha cadastrada.</div>
            </div>
        </c:if>
    </body>
</html>