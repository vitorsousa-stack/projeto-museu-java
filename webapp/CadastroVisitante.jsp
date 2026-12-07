<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Visitantes</title>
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
        <h1>Visitante</h1>
        
        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VisitanteControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codVisitante" value="${codVisitante}"/>
                
                <p><label>Nome do Visitante:</label><input type="text" name="nomeVisitante" value="${nomeVisitante}" required/></p>  
                <p><label>CPF:</label><input type="text" id="cpf" name="cpf" value="${cpf}" class="masked-input" required/></p>
                <p><label>Data de Nascimento:</label><input type="date" name="nascimento" value="${nascimento}" placeholder="dd/mm/aaaa" required/></p>
                <p><label>Telefone:</label><input type="text" id="telefone" name="telefone" value="${telefone}" class="masked-input" required/></p>
                <p><label>Email:</label><input type="email" name="email" value="${email}"/></p>
                
                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Salvar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/VisitanteControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>
            
            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VisitanteControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>
        
        <c:if test="${not empty listaVisitante}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>NOME</th>
                            <th>CPF</th>
                            <th>NASCIMENTO</th>
                            <th>TELEFONE</th>
                            <th>EMAIL</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="visitante" items="${listaVisitante}">
                            <tr>
                                <td>${visitante.codVisitante}</td>
                                <td>${visitante.nomeVisitante}</td>
                                <td>${visitante.cpf}</td>
                                <td>${visitante.nascimentoFormatado}</td>
                                <td>${visitante.telefone}</td>
                                <td>${visitante.email}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/VisitanteControlador">
                                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                                            <input type="hidden" name="codVisitante" value="${visitante.codVisitante}"/>
                                            <input type="hidden" name="nomeVisitante" value="${visitante.nomeVisitante}"/>
                                            <input type="hidden" name="cpf" value="${visitante.cpf}"/>
                                            <input type="hidden" name="nascimento" value="${visitante.nascimento}"/>
                                            <input type="hidden" name="telefone" value="${visitante.telefone}"/>
                                            <input type="hidden" name="email" value="${visitante.email}"/>
                                            <button type="submit" class="btn-tabela btn-alterar">Alterar</button>
                                        </form>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/VisitanteControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codVisitante" value="${visitante.codVisitante}"/>
                                            <input type="hidden" name="nomeVisitante" value="${visitante.nomeVisitante}"/>
                                            <input type="hidden" name="cpf" value="${visitante.cpf}"/>
                                            <input type="hidden" name="nascimento" value="${visitante.nascimento}"/>
                                            <input type="hidden" name="telefone" value="${visitante.telefone}"/>
                                            <input type="hidden" name="email" value="${visitante.email}"/>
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
        
        <c:if test="${empty listaVisitante}">
            <div class="table-container">
                <div class="sem-dados">Nenhum visitante cadastrado.</div>
            </div>
        </c:if>
    </body>
</html>