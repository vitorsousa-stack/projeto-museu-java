package com.mycompany.projetomuseu.servico;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

public class EmailServico {

    /*SEU_EMAIL@gmail.com*/
    private static final String EMAIL_REMETENTE = "vitor.sousa@alunos.ifsuldeminas.edu.br";

    /*SUA_SENHA_DE_APLICATIVO*/
    private static final String SENHA_APP = "xtox jrqu bsvl mvhc";

    public static void enviarEmailRecuperacao(String destinatario, String linkRecuperacao) throws MessagingException {
        Properties propriedades = new Properties();
        propriedades.put("mail.smtp.auth", "true");
        propriedades.put("mail.smtp.host", "smtp.gmail.com");
        propriedades.put("mail.smtp.port", "465");
        propriedades.put("mail.smtp.ssl.enable", "true");
        propriedades.put("mail.smtp.socketFactory.port", "465");
        propriedades.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        propriedades.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        propriedades.put("mail.smtp.ssl.protocols", "TLSv1.2");
        propriedades.put("mail.smtp.connectiontimeout", "5000");
        propriedades.put("mail.smtp.timeout", "5000");
        propriedades.put("mail.smtp.writetimeout", "5000");

        Session session = Session.getInstance(propriedades, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(EMAIL_REMETENTE, SENHA_APP);
            }
        });

        MimeMessage mensagem = new MimeMessage(session);
        mensagem.setFrom(new InternetAddress(EMAIL_REMETENTE));
        mensagem.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
        mensagem.setSubject("Museu Cultural - Recuperação de senha", "UTF-8");

        /*HTML do email enviado*/
        String conteudo
                = "<!DOCTYPE html>"
                + "<html>"
                + "<body style='"
                + "margin:0;"
                + "padding:0;"
                + "background-color:#f5f2ee;"
                + "font-family:Arial,sans-serif;"
                + "'>"
                + "<div style='"
                + "max-width:600px;"
                + "margin:40px auto;"
                + "background-color:#ffffff;"
                + "border-radius:12px;"
                + "overflow:hidden;"
                + "box-shadow:0 4px 15px rgba(0,0,0,0.10);"
                + "'>"
                + "<div style='"
                + "background-color:#6f1d1b;"
                + "padding:28px;"
                + "text-align:center;"
                + "color:white;"
                + "'>"
                + "<h1 style='"
                + "margin:0;"
                + "font-size:28px;"
                + "'>"
                + "Museu Cultural"
                + "</h1>"
                + "<p style='"
                + "margin:8px 0 0 0;"
                + "font-size:14px;"
                + "opacity:0.9;"
                + "'>"
                + "Recuperação de acesso"
                + "</p>"
                + "</div>"
                + "<div style='padding:35px;'>"
                + "<h2 style='"
                + "margin-top:0;"
                + "color:#333333;"
                + "font-size:22px;"
                + "'>"
                + "Redefinição de senha"
                + "</h2>"
                + "<p style='"
                + "color:#555555;"
                + "font-size:16px;"
                + "line-height:1.6;"
                + "'>"
                + "Olá!"
                + "</p>"
                + "<p style='"
                + "color:#555555;"
                + "font-size:16px;"
                + "line-height:1.6;"
                + "'>"
                + "Recebemos uma solicitação para redefinir "
                + "a senha da sua conta no sistema do "
                + "<strong>Museu Cultural</strong>."
                + "</p>"
                + "<p style='"
                + "color:#555555;"
                + "font-size:16px;"
                + "line-height:1.6;"
                + "'>"
                + "Clique no botão abaixo para cadastrar "
                + "uma nova senha:"
                + "</p>"
                + "<div style='"
                + "text-align:center;"
                + "margin:35px 0;"
                + "'>"
                + "<a href='"
                + linkRecuperacao
                + "' style='"
                + "display:inline-block;"
                + "background-color:#6f1d1b;"
                + "color:#ffffff;"
                + "padding:14px 28px;"
                + "text-decoration:none;"
                + "border-radius:7px;"
                + "font-size:16px;"
                + "font-weight:bold;"
                + "'>"
                + "Redefinir minha senha"
                + "</a>"
                + "</div>"
                + "<p style='"
                + "color:#666666;"
                + "font-size:14px;"
                + "line-height:1.6;"
                + "'>"
                + "Este link é válido por "
                + "<strong>30 minutos</strong> "
                + "e poderá ser utilizado apenas uma vez."
                + "</p>"
                + "<p style='"
                + "color:#666666;"
                + "font-size:14px;"
                + "line-height:1.6;"
                + "'>"
                + "Caso você não tenha solicitado "
                + "a recuperação de senha, "
                + "ignore este e-mail."
                + "</p>"
                + "<hr style='"
                + "border:none;"
                + "border-top:1px solid #eeeeee;"
                + "margin:30px 0;"
                + "'>"
                + "<p style='"
                + "margin:0;"
                + "text-align:center;"
                + "color:#999999;"
                + "font-size:12px;"
                + "'>"
                + "Museu Cultural"
                + "</p>"
                + "</div>"
                + "</div>"
                + "</body>"
                + "</html>";

        mensagem.setContent(conteudo, "text/html; charset=UTF-8");
        Transport.send(mensagem);
        System.out.println("E-mail de recuperação enviado com sucesso para: " + destinatario);
    }
}
