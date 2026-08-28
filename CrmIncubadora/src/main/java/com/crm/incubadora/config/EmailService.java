/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.crm.incubadora.config;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
import java.io.File;
import javax.activation.DataHandler;

public class EmailService {

    // Gmail y "Contraseña de Aplicación"
    private static final String REMITENTE = "danielreyesmtz43@gmail.com"; 
    private static final String PASSWORD = "vwvrlonddehklvzj"; 
    
    // Destinatario por defecto para las pruebas de la demo
    private static final String DESTINATARIO = "danielreyesmtz43@gmail.com";

    public static boolean enviarReporteConAdjunto(String rutaArchivo) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(REMITENTE, PASSWORD);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(REMITENTE));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(DESTINATARIO));
            message.setSubject("Reporte de Clientes");

            // Cuerpo del correo
            BodyPart textoParte = new MimeBodyPart();
            textoParte.setText("Hola,\n\nAdjunto el último reporte exportado del CRM.\n\nSaludos.");

            // Archivo adjunto (El CSV que ya generas)
            BodyPart adjuntoParte = new MimeBodyPart();
            adjuntoParte.setDataHandler(new DataHandler(new javax.activation.FileDataSource(new File(rutaArchivo))));
            adjuntoParte.setFileName("Reporte_Clientes.csv");

            // Unir texto y adjunto
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(textoParte);
            multipart.addBodyPart(adjuntoParte);

            message.setContent(multipart);
            Transport.send(message);
            return true;

        } catch (MessagingException e) {
            e.printStackTrace();
            return false;
        }
    }
}