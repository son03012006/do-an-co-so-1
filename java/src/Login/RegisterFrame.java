package Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegisterFrame extends JFrame {
	private JTextField nameField, emailField, phoneField, otpField;
	private JPasswordField passwordField, confirmPasswordField;
	private JCheckBox termsCheckBox;
	private JButton showPassBtn, showConfirmBtn, sendOtpButton;
	private boolean isPassVisible = false;
	private boolean isConfirmVisible = false;
	private String sentOtp = "";

	public RegisterFrame() {
		setTitle("Đăng ký tài khoản");
		setSize(480, 500);
		setLocationRelativeTo(null);
		setResizable(false); 
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		getContentPane().setBackground(new Color(220, 240, 255));
		setLayout(null);

		setIconImage(new ImageIcon(getClass().getResource("/Login/maybay.png")).getImage());

		JPanel titlePanel = new JPanel();
		titlePanel.setBounds(64, 10, 340, 100);
		titlePanel.setOpaque(false);
		titlePanel.setLayout(null);

		ImageIcon icon = new ImageIcon(getClass().getResource("/Login/maybay1.png"));
		Image img = icon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);

		JLabel leftIcon = new JLabel(new ImageIcon(img));
		leftIcon.setBounds(35, 21, 55, 48);
		JLabel rightIcon = new JLabel(new ImageIcon(img));
		rightIcon.setBounds(243, 21, 55, 48);
		JLabel titleLabel = new JLabel("ViVuBay");
		titleLabel.setBounds(82, 21, 172, 48);
		titleLabel.setFont(new Font("Monotype Corsiva", Font.BOLD, 45));
		titleLabel.setForeground(new Color(0, 128, 255));
		JLabel sloganLabel = new JLabel("- Cùng bạn bay khắp mọi nơi -");
		sloganLabel.setFont(new Font("Serif", Font.ITALIC, 14));
		sloganLabel.setForeground(new Color(0, 128, 255));
		sloganLabel.setHorizontalAlignment(SwingConstants.CENTER);
		sloganLabel.setBounds(-10, 70, 340, 20);

		titlePanel.add(leftIcon);
		titlePanel.add(titleLabel);
		titlePanel.add(rightIcon);
		titlePanel.add(sloganLabel);
		getContentPane().add(titlePanel);

		addLabelAndField("Họ tên:", nameField = new JTextField(), 130);
		addLabelAndField("Email:", emailField = new JTextField(), 165);
		addLabelAndField("Số điện thoại:", phoneField = new JTextField(), 200);
		addLabelAndPasswordField("Mật khẩu:", passwordField = new JPasswordField(), showPassBtn = new JButton("Hiện"),
				235);
		addLabelAndPasswordField("Xác nhận mật khẩu:", confirmPasswordField = new JPasswordField(),
				showConfirmBtn = new JButton("Hiện"), 270);

		JLabel otpLabel = new JLabel("Mã OTP:");
		otpLabel.setBounds(40, 305, 100, 25);
		otpLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
		getContentPane().add(otpLabel);

		otpField = new JTextField();
		otpField.setBounds(194, 305, 160, 25);
		otpField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		getContentPane().add(otpField);

		sendOtpButton = new JButton("Gửi");
		sendOtpButton.setBounds(363, 305, 60, 25);
		sendOtpButton.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		sendOtpButton.addActionListener(e -> {
			String email = emailField.getText().trim();
			if (email.isEmpty() || !email.matches("^\\w+@\\w+\\.\\w+$")) {
				JOptionPane.showMessageDialog(this, "Vui lòng nhập email hợp lệ trước khi gửi OTP.", "Lỗi email",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			sentOtp = OTPUtil.generateOTP(6);
			boolean sent = EmailSender.sendRegisterOTP(email, sentOtp);
			if (sent) {
				JOptionPane.showMessageDialog(this, "Mã OTP đã được gửi đến email.", "Thành công",
						JOptionPane.INFORMATION_MESSAGE);
			} else {
				JOptionPane.showMessageDialog(this, "Không thể gửi OTP. Kiểm tra kết nối hoặc email.", "Lỗi",
						JOptionPane.ERROR_MESSAGE);
			}
		});
		getContentPane().add(sendOtpButton);

		termsCheckBox = new JCheckBox("Tôi đồng ý với điều khoản sử dụng");
		termsCheckBox.setBounds(117, 338, 250, 25);
		termsCheckBox.setBackground(new Color(220, 240, 255));
		termsCheckBox.setFont(new Font("Times New Roman", Font.ITALIC, 13));
		getContentPane().add(termsCheckBox);

		RoundedButton registerButton = new RoundedButton("Đăng ký", 20);
		registerButton.setBounds(133, 372, 220, 32);
		registerButton.setBackground(new Color(0, 204, 102));
		registerButton.setToolTipText("Nhấn để tạo tài khoản mới");
		registerButton.addActionListener(e -> handleRegister());
		registerButton.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent evt) {
				registerButton.setBackground(new Color(0, 153, 76));
			}

			public void mouseExited(MouseEvent evt) {
				registerButton.setBackground(new Color(0, 204, 102));
			}
		});
		getContentPane().add(registerButton);

		setVisible(true);
	}

	private void addLabelAndField(String labelText, JTextField field, int y) {
		JLabel label = new JLabel(labelText);
		label.setBounds(40, y, 150, 25);
		label.setFont(new Font("Times New Roman", Font.BOLD, 16));
		field.setBounds(194, y, 229, 25);
		field.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		getContentPane().add(label);
		getContentPane().add(field);
	}

	private void addLabelAndPasswordField(String labelText, JPasswordField field, JButton toggleBtn, int y) {
		JLabel label = new JLabel(labelText);
		label.setBounds(40, y, 150, 25);
		label.setFont(new Font("Times New Roman", Font.BOLD, 16));
		field.setBounds(194, y, 159, 25);
		field.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		toggleBtn.setBounds(363, y, 60, 25);
		toggleBtn.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		toggleBtn.addActionListener(e -> togglePasswordVisibility(field, toggleBtn));
		getContentPane().add(label);
		getContentPane().add(field);
		getContentPane().add(toggleBtn);
	}

	private void togglePasswordVisibility(JPasswordField field, JButton button) {
		boolean isVisible = field.getEchoChar() == (char) 0;
		field.setEchoChar(isVisible ? '*' : (char) 0);
		button.setText(isVisible ? "Hiện" : "Ẩn");
	}

	private void handleRegister() {
		String name = nameField.getText().trim();
		String email = emailField.getText().trim();
		String phone = phoneField.getText().trim();
		String pass = new String(passwordField.getPassword());
		String confirm = new String(confirmPasswordField.getPassword());
		String inputOtp = otpField.getText().trim();

		if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || pass.isEmpty() || confirm.isEmpty()
				|| inputOtp.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin và mã OTP.", "Thiếu thông tin",
					JOptionPane.WARNING_MESSAGE);
		} else if (!termsCheckBox.isSelected()) {
			JOptionPane.showMessageDialog(this, "Bạn cần đồng ý với điều khoản sử dụng.", "Chưa đồng ý điều khoản",
					JOptionPane.WARNING_MESSAGE);
		} else if (!email.matches("^\\w+@\\w+\\.\\w+$")) {
			JOptionPane.showMessageDialog(this, "Email không đúng định dạng.", "Lỗi email", JOptionPane.ERROR_MESSAGE);
		} else if (!phone.matches("^\\d{10}$")) {
			JOptionPane.showMessageDialog(this, "Số điện thoại phải gồm 10 chữ số.", "Lỗi số điện thoại",
					JOptionPane.ERROR_MESSAGE);
		} else if (!pass.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,}")) {
			JOptionPane.showMessageDialog(this,
					"Mật khẩu phải ít nhất 8 ký tự, gồm chữ hoa, thường, số và ký tự đặc biệt.", "Mật khẩu yếu",
					JOptionPane.ERROR_MESSAGE);
		} else if (!pass.equals(confirm)) {
			JOptionPane.showMessageDialog(this, "Xác nhận mật khẩu không khớp.", "Lỗi xác nhận",
					JOptionPane.ERROR_MESSAGE);
		} else if (!inputOtp.equals(sentOtp)) {
			JOptionPane.showMessageDialog(this, "Mã OTP không chính xác.", "Lỗi xác thực", JOptionPane.ERROR_MESSAGE);
		} else {
			UserDAO.registerUser(name, email, phone, PasswordUtil.hashPassword(pass));
			JOptionPane.showMessageDialog(this, "Xác thực thành công! Đăng ký hoàn tất.");
			new LoginFrame();
			this.dispose();
		}
	}
}
