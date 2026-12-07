<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Funcionários</title>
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
        <h1>Funcionário</h1>

        <div class="form-container">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                <input type="hidden" name="opcao" value="${opcao}"/>
                <input type="hidden" name="codFuncionario" value="${codFuncionario}"/>

                <p><label>Nome do Funcionário:</label><input type="text" name="nomeFuncionario" value="${nomeFuncionario}" required/></p>
                <p><label>CPF:</label><input type="text" id="cpf" name="cpf" value="${cpf}" class="masked-input" required/></p>
                <p><label>Data de Nascimento:</label><input type="date" name="nascimento" value="${nascimento}" placeholder="dd/mm/aaaa" required/></p>
                <p><label>Data de Contratação:</label><input type="date" name="dataContratacao" value="${dataContratacao}" placeholder="dd/mm/aaaa" required/></p>
                <p><label>Data de Demissão:</label><input type="date" name="dataDemissao" value="${dataDemissao}" placeholder="dd/mm/aaaa"/></p>
                <p><label>Telefone:</label><input type="text" id="telefone" name="telefone" value="${telefone}" class="masked-input" required/></p>
                <p><label>Email:</label><input type="email" name="email" value="${email}"/></p>
                <p><label>Cidade:</label><input type="text" name="cidade" value="${cidade}" placeholder="Ex: São Paulo, Rio de Janeiro" required/></p>
                <p><label>UF:</label>
                    <select name="uf" required>
                        <option value="">Selecione um estado</option>
                        <option value="AC" ${uf == 'AC' ? 'selected' : ''}>Acre</option>
                        <option value="AL" ${uf == 'AL' ? 'selected' : ''}>Alagoas</option>
                        <option value="AP" ${uf == 'AP' ? 'selected' : ''}>Amapá</option>
                        <option value="AM" ${uf == 'AM' ? 'selected' : ''}>Amazonas</option>
                        <option value="BA" ${uf == 'BA' ? 'selected' : ''}>Bahia</option>
                        <option value="CE" ${uf == 'CE' ? 'selected' : ''}>Ceará</option>
                        <option value="DF" ${uf == 'DF' ? 'selected' : ''}>Distrito Federal</option>
                        <option value="ES" ${uf == 'ES' ? 'selected' : ''}>Espírito Santo</option>
                        <option value="GO" ${uf == 'GO' ? 'selected' : ''}>Goiás</option>
                        <option value="MA" ${uf == 'MA' ? 'selected' : ''}>Maranhão</option>
                        <option value="MT" ${uf == 'MT' ? 'selected' : ''}>Mato Grosso</option>
                        <option value="MS" ${uf == 'MS' ? 'selected' : ''}>Mato Grosso do Sul</option>
                        <option value="MG" ${uf == 'MG' ? 'selected' : ''}>Minas Gerais</option>
                        <option value="PA" ${uf == 'PA' ? 'selected' : ''}>Pará</option>
                        <option value="PB" ${uf == 'PB' ? 'selected' : ''}>Paraíba</option>
                        <option value="PR" ${uf == 'PR' ? 'selected' : ''}>Paraná</option>
                        <option value="PE" ${uf == 'PE' ? 'selected' : ''}>Pernambuco</option>
                        <option value="PI" ${uf == 'PI' ? 'selected' : ''}>Piauí</option>
                        <option value="RJ" ${uf == 'RJ' ? 'selected' : ''}>Rio de Janeiro</option>
                        <option value="RN" ${uf == 'RN' ? 'selected' : ''}>Rio Grande do Norte</option>
                        <option value="RS" ${uf == 'RS' ? 'selected' : ''}>Rio Grande do Sul</option>
                        <option value="RO" ${uf == 'RO' ? 'selected' : ''}>Rondônia</option>
                        <option value="RR" ${uf == 'RR' ? 'selected' : ''}>Roraima</option>
                        <option value="SC" ${uf == 'SC' ? 'selected' : ''}>Santa Catarina</option>
                        <option value="SP" ${uf == 'SP' ? 'selected' : ''}>São Paulo</option>
                        <option value="SE" ${uf == 'SE' ? 'selected' : ''}>Sergipe</option>
                        <option value="TO" ${uf == 'TO' ? 'selected' : ''}>Tocantins</option>
                    </select>
                </p>
                <p><label>Cargo:</label>
                    <select name="cargo_codCargo" required>
                        <option value="">Selecione um cargo</option>
                        <c:forEach var="cargo" items="${listaCargo}">
                            <c:choose>
                                <c:when test="${cargo.codCargo eq cargo_codCargo}">
                                    <option selected value="${cargo.codCargo}">${cargo.nomeCargo}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${cargo.codCargo}">${cargo.nomeCargo}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <div class="form-actions">
                    <button type="submit" class="btn-salvar">Salvar</button>
                    <button type="submit" class="btn-cancelar" formaction="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador" form="form-cancelar">Cancelar</button>
                </div>
            </form>

            <form id="form-cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                <input type="hidden" name="opcao" value="cancelar">
            </form>
        </div>

        <c:if test="${not empty mensagem}">
            <div class="mensagem">${mensagem}</div>
        </c:if>

        <c:if test="${not empty listaFuncionario}">
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>CÓDIGO</th>
                            <th>NOME</th>
                            <th>CPF</th>
                            <th>NASCIMENTO</th>
                            <th>CONTRATAÇÃO</th>
                            <th>DEMISSÃO</th>
                            <th>TELEFONE</th>
                            <th>EMAIL</th>
                            <th>CIDADE</th>
                            <th>UF</th>
                            <th>CARGO</th>
                            <th>AÇÕES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="funcionario" items="${listaFuncionario}">
                            <tr>
                                <td>${funcionario.codFuncionario}</td>
                                <td>${funcionario.nomeFuncionario}</td>
                                <td>${funcionario.cpf}</td>
                                <td>${funcionario.nascimentoFormatado}</td>
                                <td>${funcionario.dataContratacaoFormatado}</td>
                                <td>${funcionario.dataDemissaoFormatado}</td>
                                <td>${funcionario.telefone}</td>
                                <td>${funcionario.email}</td>
                                <td>${funcionario.cidade}</td>
                                <td>${funcionario.uf}</td>
                                <td>${funcionario.cargo_codCargo.nomeCargo}</td>
                                <td>
                                    <div class="acoes-tabela">
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                                            <input type="hidden" name="codFuncionario" value="${funcionario.codFuncionario}"/>
                                            <input type="hidden" name="nomeFuncionario" value="${funcionario.nomeFuncionario}"/>
                                            <input type="hidden" name="cpf" value="${funcionario.cpf}"/>
                                            <input type="hidden" name="nascimento" value="${funcionario.nascimento}"/>
                                            <input type="hidden" name="dataContratacao" value="${funcionario.dataContratacao}"/>
                                            <input type="hidden" name="dataDemissao" value="${funcionario.dataDemissao}"/>
                                            <input type="hidden" name="telefone" value="${funcionario.telefone}"/>
                                            <input type="hidden" name="email" value="${funcionario.email}"/>
                                            <input type="hidden" name="cidade" value="${funcionario.cidade}"/>
                                            <input type="hidden" name="uf" value="${funcionario.uf}"/>
                                            <input type="hidden" name="cargo_codCargo" value="${funcionario.cargo_codCargo.codCargo}"/>
                                            <button type="submit" class="btn-tabela btn-alterar">Alterar</button>
                                        </form>
                                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                                            <input type="hidden" name="codFuncionario" value="${funcionario.codFuncionario}"/>
                                            <input type="hidden" name="nomeFuncionario" value="${funcionario.nomeFuncionario}"/>
                                            <input type="hidden" name="cpf" value="${funcionario.cpf}"/>
                                            <input type="hidden" name="nascimento" value="${funcionario.nascimento}"/>
                                            <input type="hidden" name="dataContratacao" value="${funcionario.dataContratacao}"/>
                                            <input type="hidden" name="dataDemissao" value="${funcionario.dataDemissao}"/>
                                            <input type="hidden" name="telefone" value="${funcionario.telefone}"/>
                                            <input type="hidden" name="email" value="${funcionario.email}"/>
                                            <input type="hidden" name="cidade" value="${funcionario.cidade}"/>
                                            <input type="hidden" name="uf" value="${funcionario.uf}"/>
                                            <input type="hidden" name="cargo_codCargo" value="${funcionario.cargo_codCargo.codCargo}"/>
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

        <c:if test="${empty listaFuncionario}">
            <div class="table-container">
                <div class="sem-dados">Nenhum funcionário cadastrado.</div>
            </div>
        </c:if>
    </body>
</html>