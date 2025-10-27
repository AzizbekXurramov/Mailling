package v_3_html_email;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.Properties;

public class MaltipartAttachment {
    public static void main(String[] args) throws Exception {
        Properties properties = new Properties();
        properties.put("mail.smtp.host","sandbox.smtp.mailtrap.io");
        properties.put("mail.smtp.port","465");
        properties.put("mail.smtp.starttls.enable","true");
        properties.put("mail.smtp.auth","true");

        String username = "a57695359667fd";
        String password = "45214363567520";

        Session session = getSession(properties, username, password);

        Message message =new MimeMessage(session);
        message.setFrom(new InternetAddress(username));
        String recipent = "azizjonxurramov1994@gmail.com";
        message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipent));

        message.setSubject("Test xabar");
        Multipart multipart = new MimeMultipart();


        BodyPart attachment = new MimeBodyPart();
        attachment.setFileName("Mycv.txt");
        DataSource ds = new FileDataSource("src/v_3_html_email/cv.txt");
        DataHandler dataHandler = new DataHandler(ds);
        attachment.setDataHandler(dataHandler);
        BodyPart contentMessagec= new MimeBodyPart();
        String body = """
        <div>
        <h1 style=\"color:red;\">Bu Azizbek rasmi</h1>
        <img src="data:image/jpeg;base64,%s">
        </div>
        """.formatted(getImageBase64());
        contentMessagec.setContent(body,"text/html");


        multipart.addBodyPart(attachment);
        multipart.addBodyPart(contentMessagec);

        message.setContent(multipart);

        Transport.send(message);
        System.out.println("Xabar muvaffaqqiyatli junatildi");
    }

    private static String getImageBase64() throws IOException {
        Base64.Encoder encoder = Base64.getEncoder();
        Path path = Path.of("src/v_3_html_email/aziz.jpeg");
        byte[] src = Files.readAllBytes(path);
        return encoder.encodeToString(src);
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