<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Cargos</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
        
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery.mask/1.14.16/jquery.mask.min.js"></script>
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Cargo</h1>
        
        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codCargo" value="${codCargo}"/>
                
                <p><label>Nome do Cargo:</label> <input type="text" name="nomeCargo" value="${nomeCargo}" required/></p>
                <p><label>Salário Inicial:</label><input type="number" name="salarioInicial" value="${salarioInicial}" required/></p>
                <p><label>Carga Horária:</label><input type="text" name="cargaHoraria" value="${cargaHoraria}" placeholder="Ex: 40h semanais" required/></p>
                <p><label>Descrição:</label><textarea name="descricao" rows="4">${descricao}</textarea></p>
                
                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Salvar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/CargoControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>
          
            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>
        
        <c:if test="${not empty listaCargo}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>NOME</th>
                            <th>SALÁRIO INICIAL</th>
                            <th>CARGA HORÁRIA</th>
                            <th>DESCRIÇÃO</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="cargo" items="${listaCargo}">
                            <tr>
                                <td>${cargo.codCargo}</td>
                                <td>${cargo.nomeCargo}</td>
                                <td>R$${cargo.salarioInicial}</td>
                                <td>${cargo.cargaHoraria}</td>
                                <td class="texto-longo">${cargo.descricao}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">
                                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                                            <input type="hidden" name="codCargo" value="${cargo.codCargo}"/>
                                            <input type="hidden" name="nomeCargo" value="${cargo.nomeCargo}"/>
                                            <input type="hidden" name="salarioInicial" value="${cargo.salarioInicial}"/>
                                            <input type="hidden" name="cargaHoraria" value="${cargo.cargaHoraria}"/>
                                            <input type="hidden" name="descricao" value="${cargo.descricao}"/>
                                            <button type="submit" class="btn-tabela btn-alterar">Alterar</button>
                                        </form>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codCargo" value="${cargo.codCargo}"/>
                                            <input type="hidden" name="nomeCargo" value="${cargo.nomeCargo}"/>
                                            <input type="hidden" name="salarioInicial" value="${cargo.salarioInicial}"/>
                                            <input type="hidden" name="cargaHoraria" value="${cargo.cargaHoraria}"/>
                                            <input type="hidden" name="descricao" value="${cargo.descricao}"/>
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
        
        <c:if test="${empty listaCargo}">
            <div class="table-container">
                <div class="sem-dados">Nenhum cargo cadastrado.</div>
            </div>
        </c:if>
    </body>
</html>