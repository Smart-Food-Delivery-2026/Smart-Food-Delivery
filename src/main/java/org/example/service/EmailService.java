package org.example.service;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class EmailService implements NotificationService {

    private final String username;
    private final String password;

    public EmailService(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    public void sendNotification(String recipient, String message) {

        Properties properties = new Properties();

        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(
                properties,
                new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(username, password);
                    }
                }
        );

        try {
            Message email = new MimeMessage(session);

            email.setFrom(new InternetAddress(username));
            email.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(recipient)
            );

            email.setSubject("Food Delivery - Order Update");
            email.setText(message);

            Transport.send(email);

            System.out.println("Email sent successfully to: " + recipient);

        } catch (MessagingException e) {
            throw new IllegalStateException("Failed to send email.", e);
        }
    }
}
