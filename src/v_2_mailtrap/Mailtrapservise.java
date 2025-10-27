package v_2_mailtrap;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class Mailtrapservise {
    public static void main(String[] args) throws MessagingException {
        Properties properties = new Properties();
        properties.put("mail.smtp.host","sandbox.smtp.mailtrap.io");
        properties.put("mail.smtp.port","465");
        properties.put("mail.smtp.starttls.enable","true");
        properties.put("mail.smtp.auth","true");

        String username = "a57695359667fd";
        String password = "45214363567520";

        Session session = getSession(properties, username, password);

        Message message =new MimeMessage(session);
        message.setSubject("Test xabar");
        message.setContent("<h1 style=\"color:red;\">azizbekxurramov0102@gmail.com</h1>","text/html");
        message.setFrom(new InternetAddress(username));
        String recipent = "azizjonxurramov1994@gmail.com";
        message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipent));

        Transport.send(message);
        System.out.println("Xabar muvaffaqqiyatli junatildi");
    }

    private static Session getSession(Properties properties, String username, String password) {
        return Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });
    }

}