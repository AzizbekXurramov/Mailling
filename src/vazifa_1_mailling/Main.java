package vazifa_1_mailling;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class Main {
    public static void main(String[] args) throws MessagingException {
        Properties properties = new Properties();
        properties.put("mail.smtp.host","smtp.gmail.com");
        properties.put("mail.smtp.port","465");
        properties.put("mail.smtp.ssl.enable","true");
        properties.put("mail.smtp.auth","true");

        String username = "azizbekxurramov0102@gmail.com";
        String password = "zcypgjkwlaadowkq";

        Session session = getSession(properties, username, password);

        Message message =new MimeMessage(session);
        message.setSubject("Test xabar");
        message.setText("Men birichi marta macbookdan kelyapman\nazizbekxurramov0102@gmail.com");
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