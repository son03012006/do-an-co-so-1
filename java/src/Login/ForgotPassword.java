package Login;

import javax.swing.*;
import java.awt.*;

public class ForgotPassword extends JDialog {
	private String otpSent;

	public ForgotPassword(JFrame parent) {
		super(parent, "🔐 Quên mật khẩu", true);
		setSize(400, 320);
		setResizable(false); 
		setLocationRelativeTo(parent);
		getContentPane().setBackground(new Color(220, 240, 255));
		getContentPane().setLayout(null);

		JLabel lblNewLabel = new JLabel("Quên mật khẩu");
		lblNewLabel.setBounds(110, 20, 200, 48);
		lblNewLabel.setForeground(new Color(0, 128, 255));
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 25));
		getContentPane().add(lblNewLabel);

		JLabel emailLabel = new JLabel("Email đã đăng ký:");
		emailLabel.setBounds(30, 83, 162, 25);
		emailLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
		getContentPane().add(emailLabel);

		JTextField emailField = new JTextField();
		emailField.setBounds(160, 80, 200, 30);
		emailField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		getContentPane().add(emailField);

		JLabel otpLabel = new JLabel("Nhập mã OTP:");
		otpLabel.setBounds(30, 131, 120, 25);
		otpLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
		getContentPane().add(otpLabel);

		JTextField otpField = new JTextField();
		otpField.setBounds(160, 129, 87, 29);
		otpField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		getContentPane().add(otpField);

		JButton sendOtpBtn = new JButton("Gửi mã OTP");
		sendOtpBtn.setBounds(257, 129, 103, 30);
		sendOtpBtn.setFont(new Font("Times New Roman", Font.BOLD, 13));
		getContentPane().add(sendOtpBtn);

		JLabel newPassLabel = new JLabel("Mật khẩu mới:");
		newPassLabel.setBounds(30, 183, 120, 25);
		newPassLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
		getContentPane().add(newPassLabel);

		JPasswordField newPassField = new JPasswordField();
		newPassField.setBounds(160, 179, 200, 32);
		newPassField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		getContentPane().add(newPassField);

		JButton resetBtn = new JButton("Đổi mật khẩu");
		resetBtn.setBackground(new Color(0, 255, 0));
		resetBtn.setForeground(new Color(255, 0, 0));
		resetBtn.setFont(new Font("Times New Roman", Font.BOLD, 16));
		resetBtn.setBounds(122, 229, 130, 32);
		getContentPane().add(resetBtn);

		sendOtpBtn.addActionListener(e -> {
			String email = emailField.getText().trim();
			if (!UserDAO.isEmailExists(email)) {
				JOptionPane.showMessageDialog(this, "Email không tồn tại trong hệ thống.", "Lỗi",
						JOptionPane.ERROR_MESSAGE);
			} else {
				otpSent = OTPUtil.generateOTP(6);
				boolean sent = EmailSender.sendOTP(email, otpSent);
				if (sent) {
					JOptionPane.showMessageDialog(this, "Mã OTP đã được gửi đến email của bạn!", "Thành công",
							JOptionPane.INFORMATION_MESSAGE);
				} else {
					JOptionPane.showMessageDialog(this, "Không thể gửi OTP. Vui lòng kiểm tra kết nối hoặc email.",
							"Lỗi gửi OTP", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		resetBtn.addActionListener(e -> {
			String enteredOtp = otpField.getText().trim();
			String newPass = new String(newPassField.getPassword());

			if (enteredOtp.equals(otpSent)) {
				String hashed = PasswordUtil.hashPassword(newPass);
				UserDAO.updatePassword(emailField.getText().trim(), hashed);
				JOptionPane.showMessageDialog(this, "Đổi mật khẩu thành công!");
				dispose();
			} else {
				JOptionPane.showMessageDialog(this, "Mã OTP không chính xác.", "Lỗi xác thực",
						JOptionPane.ERROR_MESSAGE);
			}
		});

		setVisible(true);
	}
}
