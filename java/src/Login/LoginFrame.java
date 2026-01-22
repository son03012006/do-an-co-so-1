package Login;

import javax.swing.*;
import java.io.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import View.DACS1;

public class LoginFrame extends JFrame {
	private JTextField emailField;
	private JPasswordField passwordField;
	private JCheckBox rememberMeCheckBox;
	private JCheckBox showPasswordCheckBox;
	private int currentUserId;

	public LoginFrame() {
		setTitle("Đăng nhập hệ thống đặt vé máy bay");
		setSize(381, 500);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setResizable(false);
		setIconImage(new ImageIcon(getClass().getResource("/Login/maybay.png")).getImage());
		getContentPane().setBackground(new Color(220, 240, 255));
		getContentPane().setLayout(null);

		// Panel tiêu đề
		JPanel titlePanel = new JPanel();
		titlePanel.setBounds(20, 5, 340, 100);
		titlePanel.setOpaque(false);
		titlePanel.setLayout(null);

		ImageIcon icon = new ImageIcon(getClass().getResource("/Login/maybay1.png"));
		Image img = icon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);

		JLabel leftIcon = new JLabel(new ImageIcon(img));
		leftIcon.setBounds(35, 21, 55, 48);
		JLabel rightIcon = new JLabel(new ImageIcon(img));
		rightIcon.setBounds(243, 21, 55, 48);
		JLabel titleLabel = new JLabel("ViVuBay");
		titleLabel.setBounds(89, 21, 164, 48);
		titleLabel.setFont(new Font("Monotype Corsiva", Font.BOLD, 42));
		titleLabel.setForeground(new Color(0, 128, 255));

		JLabel sloganLabel = new JLabel("- Cùng bạn bay khắp mọi nơi -");
		sloganLabel.setBounds(-10, 70, 340, 20);
		sloganLabel.setFont(new Font("Serif", Font.ITALIC, 12));
		sloganLabel.setForeground(new Color(0, 128, 255));
		sloganLabel.setHorizontalAlignment(SwingConstants.CENTER);

		titlePanel.add(leftIcon);
		titlePanel.add(titleLabel);
		titlePanel.add(rightIcon);
		titlePanel.add(sloganLabel);
		getContentPane().add(titlePanel);

		JLabel emailLabel = new JLabel("Email:");
		emailLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
		emailLabel.setBounds(30, 115, 94, 32);
		getContentPane().add(emailLabel);

		emailField = new JTextField();
		emailField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		emailField.setBounds(136, 115, 193, 32);
		emailField.setToolTipText("Nhập email đã đăng ký");
		getContentPane().add(emailField);

		JLabel passwordLabel = new JLabel("Mật khẩu:");
		passwordLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
		passwordLabel.setBounds(29, 161, 76, 32);
		getContentPane().add(passwordLabel);

		passwordField = new JPasswordField();
		passwordField.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		passwordField.setBounds(136, 161, 193, 32);
		passwordField.setToolTipText("Nhập mật khẩu của bạn");
		getContentPane().add(passwordField);

		showPasswordCheckBox = new JCheckBox("Hiển thị mật khẩu");
		showPasswordCheckBox.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		showPasswordCheckBox.setBackground(new Color(220, 240, 255));
		showPasswordCheckBox.setBounds(94, 209, 193, 32);
		showPasswordCheckBox.addActionListener(e -> {
			passwordField.setEchoChar(showPasswordCheckBox.isSelected() ? (char) 0 : '*');
		});
		getContentPane().add(showPasswordCheckBox);

		rememberMeCheckBox = new JCheckBox("Ghi nhớ đăng nhập");
		rememberMeCheckBox.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		rememberMeCheckBox.setBackground(new Color(220, 240, 255));
		rememberMeCheckBox.setBounds(94, 243, 193, 32);
		getContentPane().add(rememberMeCheckBox);

		JButton forgotPassButton = new JButton("Quên mật khẩu?");
		forgotPassButton.setFont(new Font("Times New Roman", Font.ITALIC, 15));
		forgotPassButton.setBounds(94, 281, 150, 25);
		forgotPassButton.setBorderPainted(false);
		forgotPassButton.setContentAreaFilled(false);
		forgotPassButton.setForeground(Color.BLUE);
		forgotPassButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		forgotPassButton.addActionListener(e -> new ForgotPassword(this));
		getContentPane().add(forgotPassButton);

		RoundedButton loginButton = new RoundedButton("Đăng nhập", 20);
		loginButton.setBounds(71, 310, 216, 32);
		loginButton.setBackground(new Color(0, 153, 255));
		loginButton.addActionListener(e -> handleLogin());
		loginButton.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent evt) {
				loginButton.setBackground(new Color(0, 102, 204));
			}

			public void mouseExited(MouseEvent evt) {
				loginButton.setBackground(new Color(0, 153, 255));
			}
		});
		getContentPane().add(loginButton);

		JPanel orPanel = new JPanel();
		orPanel.setLayout(new BoxLayout(orPanel, BoxLayout.X_AXIS));
		orPanel.setBackground(new Color(220, 240, 255));
		orPanel.setBounds(59, 355, 250, 20);

		JSeparator leftLine = new JSeparator();
		leftLine.setForeground(Color.GRAY);
		leftLine.setPreferredSize(new Dimension(100, 1));
		JLabel orLabel = new JLabel("Hoặc");
		orLabel.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		orLabel.setHorizontalAlignment(SwingConstants.CENTER);
		orLabel.setPreferredSize(new Dimension(50, 20));
		JSeparator rightLine = new JSeparator();
		rightLine.setForeground(Color.GRAY);
		rightLine.setPreferredSize(new Dimension(100, 1));

		orPanel.add(leftLine);
		orPanel.add(Box.createRigidArea(new Dimension(10, 0)));
		orPanel.add(orLabel);
		orPanel.add(Box.createRigidArea(new Dimension(10, 0)));
		orPanel.add(rightLine);

		getContentPane().add(orPanel);

		RoundedButton registerButton = new RoundedButton("Đăng ký", 20);
		registerButton.setBounds(71, 385, 216, 32);
		registerButton.setBackground(new Color(0, 204, 102));
		registerButton.addActionListener(e -> {
			new RegisterFrame();
			this.dispose();
		});
		registerButton.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent evt) {
				registerButton.setBackground(new Color(0, 153, 76));
			}

			public void mouseExited(MouseEvent evt) {
				registerButton.setBackground(new Color(0, 204, 102));
			}
		});
		getContentPane().add(registerButton);
		try (BufferedReader reader = new BufferedReader(new FileReader("remember.txt"))) {
			String savedEmail = reader.readLine();
			String savedPassword = reader.readLine();
			if (savedEmail != null)
				emailField.setText(savedEmail);
			if (savedPassword != null)
				passwordField.setText(savedPassword);
			rememberMeCheckBox.setSelected(true);
		} catch (IOException e) {

		}
		setVisible(true);
	}

	private void handleLogin() {
		String email = emailField.getText().trim();
		String password = new String(passwordField.getPassword());

		if (email.isEmpty() || password.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ email và mật khẩu.", "Thiếu thông tin",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (!UserDAO.isEmailExists(email)) {
			JOptionPane.showMessageDialog(this, "Email chưa được đăng ký trong hệ thống.", "Đăng nhập thất bại",
					JOptionPane.ERROR_MESSAGE);
		} else if (!UserDAO.isPasswordCorrect(email, password)) {
			JOptionPane.showMessageDialog(this, "Mật khẩu không chính xác, vui lòng thử lại.", "Sai mật khẩu",
					JOptionPane.ERROR_MESSAGE);
		} else {
			int userId = UserDAO.getUserIdByEmail(email);
			JOptionPane.showMessageDialog(this, "Đăng nhập thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);

			if (rememberMeCheckBox.isSelected()) {
				try (PrintWriter writer = new PrintWriter("remember.txt")) {
					writer.println(email);
					writer.println(password);
				} catch (IOException ex) {
					ex.printStackTrace();
				}
			} else {
				File file = new File("remember.txt");
				if (file.exists())
					file.delete();
			}
			String name = UserDAO.getUserNameByEmail(email);
			DACS1 mainFrame = new DACS1(name);
			mainFrame.setCurrentUserId(userId);
			mainFrame.hienthidanhsachdatve();
			mainFrame.setVisible(true);
			this.dispose();
		}
	}

	public void setCurrentUserId(int userId) {
		this.currentUserId = userId;
	}
}
