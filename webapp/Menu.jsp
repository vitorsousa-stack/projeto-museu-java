<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/estilo.css">

<nav>
    <ul>
        <li>
            <a href="${pageContext.request.contextPath}/index.jsp">MUSEU CULTURAL</a>
        </li>

        <c:if test="${not empty sessionScope.user}">
            <li>
                <a href="#">PESSOAS</a>
                <ul>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/ArtistaControlador?opcao=cancelar">Artista</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/CuradorControlador?opcao=cancelar">Curador</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar">Funcionário</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/VisitanteControlador?opcao=cancelar">Visitante</a></li>
                </ul>
            </li>
            <li><a href="#">EVENTOS</a>
                <ul>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/DoacaoControlador?opcao=cancelar">Doação</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/ExposicaoControlador?opcao=cancelar">Exposição</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/VendaControlador?opcao=cancelar">Venda</a></li>
                </ul>
            </li>

            <li><a href="#">ITENS</a>
                <ul>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/ObraControlador?opcao=cancelar">Obra</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/IngressoControlador?opcao=cancelar">Ingresso</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador?opcao=cancelar">Produto</a></li>
                </ul>
            </li>
            <li><a href="#">CLASSIFICAÇÕES</a>
                <ul>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/CategoriaControlador?opcao=cancelar">Categoria</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/CargoControlador?opcao=cancelar">Cargo</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/LojinhaControlador?opcao=cancelar">Lojinha</a></li>
                </ul>
            </li>
            <li><a href="#">RELATÓRIOS</a>
                <ul>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/AuditoriaControlador?opcao=cancelar">Auditoria</a></li>
                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/ObraPorExposicaoControlador?opcao=cancelar">Obras por Exposição</a></li>
                    <li><a href="${pageContext.request.contextPath}/Relatorios.jsp">Relatórios Gerenciais (PDF / Excel)</a></li>
                </ul>
            </li>

            <li class="usuario-menu"><a href="#">OLÁ,<c:out value="${sessionScope.user}"/></a></li>
            <li><a href="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">LOGOUT</a></li>
        </c:if>

        <c:if test="${empty sessionScope.user}">
            <li>
                <a href="${pageContext.request.contextPath}/login.jsp">LOGIN</a>
            </li>
        </c:if>
    </ul>
</nav>