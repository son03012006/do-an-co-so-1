package Login;

import javax.mail.*;
import javax.mail.internet.*;

import java.util.Properties;

public class EmailSender {
	private static final String FROM_EMAIL = "nns03012006@gmail.com";
	private static final String PASSWORD = "zwpvakivfjvwabzr";

	public static boolean sendOTP(String toEmail, String otpCode) {
		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");

		Session session = Session.getInstance(props, new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(FROM_EMAIL, PASSWORD);
			}
		});

		try {
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(FROM_EMAIL, "ViVuBay"));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
			message.setSubject("Mã xác nhận đổi mật khẩu ViVuBay");
			message.setText("Mã OTP của bạn là: " + otpCode + "\nVui lòng không chia sẻ mã này cho bất kỳ ai.");

			Transport.send(message);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean sendRegisterOTP(String toEmail, String otpCode) {
		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");

		Session session = Session.getInstance(props, new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(FROM_EMAIL, PASSWORD);
			}
		});

		try {
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(FROM_EMAIL, "ViVuBay"));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
			message.setSubject("Xác nhận đăng ký tài khoản - ViVuBay");

			message.setText("Cảm ơn bạn đã đăng ký tài khoản ViVuBay!\n\n" + "Mã xác nhận (OTP) của bạn là: " + otpCode
					+ "\n\n" + "Vui lòng không chia sẻ mã này cho bất kỳ ai.");

			Transport.send(message);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
}
