package util;

import java.io.File;
import java.util.Properties;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.*;
import javax.mail.internet.*;

public class Email {

	private static final String from = "nns03012006@gmail.com";
	private static final String appPassword = "zwpv akiv fjvw abzr";

	public static void sendEmailWithAttachment(String to, String subject, String body, File attachment)
			throws Exception {
		Session session = getSession();

		Message message = new MimeMessage(session);
		message.setFrom(new InternetAddress(from, "ViVuBay"));
		message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
		message.setSubject(subject);

		MimeBodyPart textPart = new MimeBodyPart();
		textPart.setText(body);

		MimeBodyPart attachPart = new MimeBodyPart();
		DataSource source = new FileDataSource(attachment);
		attachPart.setDataHandler(new DataHandler(source));
		attachPart.setFileName(attachment.getName());

		Multipart multipart = new MimeMultipart();
		multipart.addBodyPart(textPart);
		multipart.addBodyPart(attachPart);

		message.setContent(multipart);

		Transport.send(message);
	}

	private static Session getSession() {
		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");

		return Session.getInstance(props, new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(from, appPassword);
			}
		});
	}
}
