<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Itens da Venda</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">

        <style>
            .venda-container {
                max-width: 1200px;
                margin: 20px auto;
                padding: 30px;
                background: #FFFFFF;
                border-radius: 16px;
                box-shadow: 0 8px 30px rgba(0, 0, 0, 0.08);
                border: 1px solid rgba(178, 34, 34, 0.08);
            }

            .venda-header {
                background: linear-gradient(135deg, #FDF8F0, #F5E6D3);
                border-radius: 12px;
                padding: 25px 30px;
                margin-bottom: 30px;
                display: flex;
                justify-content: space-between;
                align-items: center;
                flex-wrap: wrap;
                border-left: 4px solid #DC143C;
            }

            .venda-header .info {
                color: #3A3A3A;
            }

            .venda-header .info h2 {
                font-family: 'Playfair Display', serif;
                font-size: 22px;
                margin: 0 0 8px 0;
                color: #B22222;
            }

            .venda-header .info p {
                margin: 4px 0;
                font-size: 14px;
                color: #555;
            }

            .venda-header .info .label {
                color: #B22222;
                font-weight: 600;
                text-transform: uppercase;
                font-size: 12px;
                letter-spacing: 0.5px;
            }

            .venda-grid {
                display: grid;
                grid-template-columns: 1fr 1fr;
                gap: 35px;
                margin: 25px 0;
            }

            .card-lista {
                background: #FAF9F6;
                border-radius: 12px;
                border: 1px solid #eee;
                overflow: hidden;
                transition: box-shadow 0.3s ease;
            }

            .card-lista:hover {
                box-shadow: 0 4px 20px rgba(0, 0, 0, 0.06);
            }

            .card-lista .card-header {
                background: linear-gradient(135deg, #FAF9F6, #F5E6D3);
                padding: 15px 20px;
                border-bottom: 2px solid #DC143C;
                display: flex;
                justify-content: space-between;
                align-items: center;
            }

            .card-lista .card-header h3 {
                margin: 0;
                font-family: 'Playfair Display', serif;
                font-size: 18px;
                color: #B22222;
            }

            .card-lista .card-header .contador {
                background: #B22222;
                color: #fff;
                padding: 2px 12px;
                border-radius: 12px;
                font-size: 12px;
                font-weight: 600;
            }

            .card-lista .card-body {
                padding: 15px;
                max-height: 420px;
                overflow-y: auto;
            }

            .card-lista .card-body::-webkit-scrollbar {
                width: 6px;
            }

            .card-lista .card-body::-webkit-scrollbar-track {
                background: #f0f0f0;
                border-radius: 3px;
            }

            .card-lista .card-body::-webkit-scrollbar-thumb {
                background: #DC143C;
                border-radius: 3px;
            }

            .card-lista .card-body::-webkit-scrollbar-thumb:hover {
                background: #B22222;
            }

            .produto-card {
                background: #FFFFFF;
                border-radius: 8px;
                padding: 12px 15px;
                margin-bottom: 10px;
                border: 1px solid #e8e8e8;
                transition: all 0.25s ease;
                display: flex;
                justify-content: space-between;
                align-items: center;
            }

            .produto-card:hover {
                border-color: #DC143C;
                box-shadow: 0 2px 12px rgba(220, 20, 60, 0.1);
                transform: translateY(-1px);
            }

            .produto-card .produto-info {
                flex: 1;
            }

            .produto-card .produto-info .nome {
                font-weight: 600;
                font-size: 15px;
                color: #1A1A1A;
            }

            .produto-card .produto-info .categoria {
                font-size: 12px;
                color: #888;
                display: block;
                margin-top: 2px;
            }

            .produto-card .produto-info .preco {
                font-weight: 700;
                color: #B22222;
                font-size: 16px;
                margin-left: 12px;
            }

            .produto-card .produto-actions {
                display: flex;
                align-items: center;
                gap: 10px;
            }

            .produto-card .produto-actions .qtd-wrapper {
                display: flex;
                align-items: center;
                gap: 6px;
                background: #f5f0eb;
                padding: 4px 10px;
                border-radius: 6px;
            }

            .produto-card .produto-actions .qtd-wrapper label {
                font-size: 11px;
                font-weight: 600;
                color: #666;
                text-transform: uppercase;
            }

            .produto-card .produto-actions .qtd-wrapper input {
                width: 45px;
                padding: 4px 6px;
                border: 1px solid #ddd;
                border-radius: 4px;
                text-align: center;
                font-size: 13px;
                font-weight: 600;
                background: #fff;
            }

            .produto-card .produto-actions .qtd-wrapper input:focus {
                outline: none;
                border-color: #B22222;
                box-shadow: 0 0 0 2px rgba(178, 34, 34, 0.1);
            }

            .btn-vender {
                background: linear-gradient(135deg, #B22222, #DC143C);
                color: #fff;
                border: none;
                padding: 8px 20px;
                border-radius: 6px;
                font-size: 12px;
                font-weight: 600;
                cursor: pointer;
                transition: all 0.25s ease;
                text-transform: uppercase;
                letter-spacing: 0.5px;
                white-space: nowrap;
            }

            .btn-vender:hover {
                transform: scale(1.05);
                box-shadow: 0 4px 15px rgba(178, 34, 34, 0.35);
            }

            .btn-vender:active {
                transform: scale(0.95);
            }

            .item-vendido-card {
                background: #FFFFFF;
                border-radius: 8px;
                padding: 12px 15px;
                margin-bottom: 10px;
                border: 1px solid #e8e8e8;
                display: flex;
                justify-content: space-between;
                align-items: center;
                transition: all 0.2s ease;
                border-left: 3px solid #DC143C;
            }

            .item-vendido-card:hover {
                border-color: #DC143C;
                box-shadow: 0 2px 12px rgba(220, 20, 60, 0.08);
            }

            .item-vendido-card .item-info {
                display: flex;
                align-items: center;
                gap: 15px;
                flex-wrap: wrap;
            }

            .item-vendido-card .item-info .nome {
                font-weight: 600;
                font-size: 14px;
                color: #1A1A1A;
            }

            .item-vendido-card .item-info .qtd {
                background: #f5f0eb;
                padding: 2px 12px;
                border-radius: 12px;
                font-size: 13px;
                color: #666;
            }

            .item-vendido-card .item-info .qtd span {
                font-weight: 700;
                color: #B22222;
            }

            .item-vendido-card .item-info .valor {
                font-weight: 700;
                color: #B22222;
                font-size: 16px;
            }

            .btn-remover-item {
                background: transparent;
                color: #999;
                border: 1px solid #ddd;
                padding: 5px 14px;
                border-radius: 6px;
                font-size: 12px;
                cursor: pointer;
                transition: all 0.2s ease;
            }

            .btn-remover-item:hover {
                background: #D32F2F;
                color: #fff;
                border-color: #D32F2F;
                box-shadow: 0 2px 10px rgba(211, 47, 47, 0.3);
            }

            .empty-message {
                text-align: center;
                padding: 40px 20px;
                color: #999;
            }

            .empty-message .icon {
                font-size: 40px;
                display: block;
                margin-bottom: 10px;
            }

            .empty-message p {
                margin: 5px 0;
                font-size: 14px;
            }

            .empty-message .sub {
                font-size: 12px;
                color: #bbb;
            }

            .total-container {
                margin-top: 20px;
                padding: 18px 25px;
                background: linear-gradient(135deg, #fff5f0, #fdf0ea);
                border-radius: 10px;
                border-left: 4px solid #B22222;
                display: flex;
                justify-content: space-between;
                align-items: center;
                flex-wrap: wrap;
            }

            .total-container .label-total {
                font-size: 14px;
                font-weight: 600;
                color: #666;
                text-transform: uppercase;
                letter-spacing: 0.5px;
            }

            .total-container .valor-total {
                font-size: 28px;
                font-weight: 700;
                color: #B22222;
                font-family: 'Playfair Display', serif;
            }

            .venda-actions {
                display: flex;
                gap: 15px;
                margin-top: 25px;
                justify-content: flex-end;
                flex-wrap: wrap;
                border-top: 1px solid #eee;
                padding-top: 25px;
            }

            .btn-finalizar {
                background: transparent;
                color: #55A38B;
                border: 2px solid #55A38B;
                padding: 12px 35px;
                border-radius: 8px;
                font-size: 14px;
                font-weight: 600;
                cursor: pointer;
                transition: all 0.3s ease;
                text-transform: uppercase;
                letter-spacing: 0.5px;
            }

            .btn-finalizar:hover {
                background: #55A38B;
                color: #FFFFFF;
                transform: translateY(-2px);
                box-shadow: 0 6px 20px rgba(85, 163, 139, 0.3);
            }

            .btn-cancelar-venda {
                background: transparent;
                color: #D32F2F;
                border: 2px solid #D32F2F;
                padding: 12px 35px;
                border-radius: 8px;
                font-size: 14px;
                font-weight: 600;
                cursor: pointer;
                transition: all 0.3s ease;
                text-transform: uppercase;
                letter-spacing: 0.5px;
            }

            .btn-cancelar-venda:hover {
                background: #D32F2F;
                color: #fff;
                transform: translateY(-2px);
                box-shadow: 0 6px 20px rgba(211, 47, 47, 0.3);
            }

            .warning-box {
                padding: 20px 25px;
                background: #FFF3E0;
                border-radius: 10px;
                border-left: 4px solid #FF9800;
                margin-bottom: 20px;
                display: flex;
                align-items: center;
                gap: 15px;
                flex-wrap: wrap;
            }

            .warning-box .icon {
                font-size: 28px;
            }

            .warning-box .text {
                flex: 1;
            }

            .warning-box .text strong {
                color: #E65100;
            }

            .warning-box .text a {
                color: #B22222;
                font-weight: 600;
                text-decoration: none;
            }

            .warning-box .text a:hover {
                text-decoration: underline;
            }

            .valor-formatado {
                font-weight: 700;
                color: #B22222;
            }

            @media (max-width: 992px) {
                .venda-grid {
                    grid-template-columns: 1fr;
                    gap: 25px;
                }

                .venda-header {
                    flex-direction: column;
                    align-items: flex-start;
                    gap: 15px;
                }
            }

            @media (max-width: 768px) {
                .venda-container {
                    padding: 15px;
                }

                .produto-card {
                    flex-direction: column;
                    align-items: stretch;
                    gap: 10px;
                }

                .produto-card .produto-actions {
                    justify-content: space-between;
                    flex-wrap: wrap;
                }

                .item-vendido-card {
                    flex-direction: column;
                    align-items: stretch;
                    gap: 10px;
                }

                .item-vendido-card .item-info {
                    justify-content: space-between;
                }

                .venda-actions {
                    flex-direction: column;
                }

                .venda-actions button {
                    width: 100%;
                    text-align: center;
                }

                .total-container {
                    flex-direction: column;
                    text-align: center;
                    gap: 8px;
                }
            }
        </style>

        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script> <%-- Biblioteca JavaScript que facilita a manipulação de elementos HTML --%>

        <script>
            function adicionarItem(produtoId) {
                var quantidadeInput = document.getElementById('qtd_' + produtoId);
                var quantidade = quantidadeInput ? quantidadeInput.value : 1;

                if (quantidade === "" || quantidade === null || parseInt(quantidade) <= 0) {
                    alert("Por favor, informe uma quantidade válida (maior que 0)!");
                    if (quantidadeInput) {
                        quantidadeInput.focus();
                        quantidadeInput.style.borderColor = '#D32F2F';
                        setTimeout(function () {
                            quantidadeInput.style.borderColor = '#ddd';
                        }, 1500);
                    }
                    return false;
                }

                var form = document.getElementById('formAdicionar');
                document.getElementById('produtoIdHidden').value = produtoId;
                document.getElementById('quantidadeHidden').value = quantidade;
                form.submit();
            }

            function removerItem(codItem, nomeProduto) {
                if (codItem === "" || codItem === null) {
                    alert("Erro: Item não identificado!");
                    return;
                }

                if (confirm("Deseja realmente remover \"" + nomeProduto + "\" da venda?")) {
                    window.location.href = "${pageContext.request.contextPath}${URL_BASE}/ItensVendaControlador?opcao=excluir&codItensVenda=" + codItem;
                }
            }

            function finalizarVenda() {
                var itensCount = document.querySelectorAll('.item-vendido-card').length;

                if (itensCount === 0) {
                    alert("Não há itens na venda para finalizar! Adicione pelo menos um produto.");
                    return;
                }

                if (confirm("Deseja finalizar essa venda?")) {
                    window.location.href = "${pageContext.request.contextPath}${URL_BASE}/VendaControlador?opcao=finalizar";
                }
            }

            function cancelarVenda() {
                if (confirm("Deseja cancelar essa venda? Todos os itens serão removidos permanentemente!")) {
                    window.location.href = "${pageContext.request.contextPath}${URL_BASE}/VendaControlador?opcao=cancelar";
                }
            }

            document.addEventListener('DOMContentLoaded', function () {
                document.querySelectorAll('.quantidade-input').forEach(function (input) {
                    input.addEventListener('mouseenter', function () {
                        this.style.borderColor = '#B22222';
                    });
                    input.addEventListener('mouseleave', function () {
                        this.style.borderColor = '#ddd';
                    });
                });
            });
        </script>
    </head>
    <%@include file="Menu.jsp"%>
    <body>
        <h1>Itens da Venda</h1>

        <c:if test="${not empty venda}">
            <div class="venda-container">
                <div class="venda-header">
                    <div class="info">
                        <h2>Venda #${venda.codVenda}</h2>
                        <p><span class="label">Visitante:</span> ${venda.visitante_codVisitante.nomeVisitante}</p>
                        <p><span class="label">Lojinha:</span> ${venda.lojinha_codLojinha.nomeLojinha}</p>
                        <p><span class="label">Data da Venda:</span> ${venda.dataFormatado}</p>
                    </div>
                </div>

                <c:if test="${not empty mensagem}">
                    <div class="mensagem">${mensagem}</div>
                </c:if>

                <form id="formAdicionar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ItensVendaControlador">
                    <input type="hidden" name="opcao" value="cadastrar"/>
                    <input type="hidden" id="produtoIdHidden" name="produto_codProduto"/>
                    <input type="hidden" id="quantidadeHidden" name="quantidade"/>
                    <input type="hidden" name="venda_codVenda" value="${venda.codVenda}"/>
                </form>

                <c:choose>
                    <c:when test="${empty listaProduto}">
                        <div class="warning-box">
                            <span class="icon">?</span>
                            <div class="text">
                                <strong>Nenhum produto cadastrado!</strong>
                                <p style="margin: 5px 0 0 0; color: #666;">Você precisa cadastrar produtos antes de vender.<a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">Cadastrar Produtos</a></p>
                            </div>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="venda-grid">
                            <div class="card-lista">
                                <div class="card-header">
                                    <h3>Produtos Disponíveis</h3>
                                    <span class="contador">${listaProduto.size()} itens</span>
                                </div>
                                <div class="card-body">
                                    <c:forEach var="produto" items="${listaProduto}">
                                        <div class="produto-card">
                                            <div class="produto-info">
                                                <span class="nome">${produto.nomeProduto}</span>
                                                <span class="categoria">${produto.categoria}</span>
                                                <span class="preco">R$ <fmt:formatNumber value="${produto.preco}" minFractionDigits="2" maxFractionDigits="2"/></span>
                                            </div>
                                            <div class="produto-actions">
                                                <div class="qtd-wrapper">
                                                    <label>Qtd</label>
                                                    <input type="number" id="qtd_${produto.codProduto}" class="quantidade-input" min="1" value="1"/>
                                                </div>
                                                <button onclick="adicionarItem(${produto.codProduto})" class="btn-vender">
                                                    Vender
                                                </button>
                                            </div>
                                        </div>
                                    </c:forEach>
                                </div>
                            </div>

                            <div class="card-lista">
                                <div class="card-header">
                                    <h3>Produtos Vendidos</h3>
                                    <span class="contador">${listaItens.size()} itens</span>
                                </div>
                                <div class="card-body">
                                    <c:choose>
                                        <c:when test="${empty listaItens}">
                                            <div class="empty-message">
                                                <span class="icon">??</span>
                                                <p>Nenhum item adicionado ainda</p>
                                                <p class="sub">Selecione um produto ao lado e clique em "Vender"</p>
                                            </div>
                                        </c:when>
                                        <c:otherwise>
                                            <c:forEach var="item" items="${listaItens}">
                                                <div class="item-vendido-card">
                                                    <div class="item-info">
                                                        <span class="nome">${item.produto_codProduto.nomeProduto}</span>
                                                        <span class="qtd">x <span>${item.quantidade}</span></span>
                                                        <span class="valor">R$ <fmt:formatNumber value="${item.valor}" minFractionDigits="2" maxFractionDigits="2"/></span>
                                                    </div>
                                                    <button onclick="removerItem(${item.codItensVenda}, '${item.produto_codProduto.nomeProduto}')" class="btn-remover-item">
                                                        Remover
                                                    </button>
                                                </div>
                                            </c:forEach>
                                        </c:otherwise>
                                    </c:choose>
                                </div>
                            </div>
                        </div>

                        <c:if test="${not empty listaItens}">
                            <div class="total-container">
                                <span class="label-total">Total da Venda</span>
                                <span class="valor-total">R$ <fmt:formatNumber value="${totalVenda}" minFractionDigits="2" maxFractionDigits="2"/></span>
                            </div>
                        </c:if>
                    </c:otherwise>
                </c:choose>

                <div class="venda-actions">
                    <button type="button" class="btn-cancelar-venda" onclick="cancelarVenda()">
                        Cancelar Venda
                    </button>
                    <button type="button" class="btn-finalizar" onclick="finalizarVenda()">
                        Finalizar Venda
                    </button>
                </div>
            </div>
        </c:if>
    </body>
</html>