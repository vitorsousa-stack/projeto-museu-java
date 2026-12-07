<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Museu Cultural - Sistema de Gerenciamento</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
        <style>
            .hero-section {
                text-align: center;
                padding: 60px 20px 40px 20px;
                flex: 1;
            }

            .logo-container {
                margin-bottom: 30px;
            }

            .logo img {
                max-width: 300px;
                width: 100%;
                height: auto;
            }

            .sistema-nome {
                font-size: 48px;
                color: #B22222;
                font-family: 'Playfair Display', serif;
                margin-bottom: 15px;
                animation: fadeInUp 0.8s ease;
            }

            .descricao-box {
                max-width: 800px;
                margin: 0 auto;
                background: #FFFFFF;
                padding: 35px;
                border-radius: 15px;
                box-shadow: 0 5px 20px rgba(0, 0, 0, 0.05);
                border: 1px solid rgba(178, 34, 34, 0.1);
                animation: fadeInUp 1s ease;
            }

            .descricao-box p {
                font-size: 16px;
                line-height: 1.8;
                color: #3A3A3A;
                margin-bottom: 20px;
            }

            .descricao-box p:last-child {
                margin-bottom: 0;
            }

            footer {
                background: linear-gradient(100deg, #2C2C2C, #1A1A1A);
                color: #FAF9F6;
                text-align: center;
                padding: 30px;
                margin-top: auto;
            }

            @keyframes fadeInUp {
                from {
                    opacity: 0;
                    transform: translateY(30px);
                }
                to {
                    opacity: 1;
                    transform: translateY(0);
                }
            }
        </style>
    </head>
    <body>
        <%@include file="Menu.jsp"%>

        <div class="hero-section">
            <div class="logo-container">
                <div class="logo">
                    <img src="${pageContext.request.contextPath}/imagens/logo.png" alt="Logo Museu Cultural">
                </div>
            </div>
            <h1 class="sistema-nome">Seja bem-vindo ao Museu Cultural</h1>

            <div class="descricao-box">
                <p>
                    O <strong>Museu Cultural</strong> é um sistema completo para gestão de museus, 
                    permitindo o controle eficiente de artistas, lojas, visitantes, obras, 
                    exposições e muito mais. Desenvolvido para otimizar processos e oferecer 
                    uma experiência organizada e profissional.
                </p>
                <p>
                    Com uma interface intuitiva e funcionalidades robustas, nossa plataforma 
                    auxilia na administração de acervos, gestão de eventos, controle de visitantes 
                    e operações diárias do museu.
                </p>
            </div>
        </div>

        <footer>
            <p>&copy; 2026 Museu Cultural - Sistema de Gerenciamento Museológico</p>
            <p style="margin-top: 10px; font-size: 12px; opacity: 0.7;">
                Desenvolvido para gestão integrada e operações museológicas
            </p>
        </footer>
    </body>
</html>