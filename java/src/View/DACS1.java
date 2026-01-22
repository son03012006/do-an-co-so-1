package View;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPasswordField;

import controller.MouseListenerImpl;
import controller.chuyenbayDAO;
import controller.controller;
import controller.danhsachdatveDAO;
import controller.lichsudatveDAO;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JDialog;

import java.awt.Font;

import java.awt.Image;
import java.awt.Insets;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;

import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;

import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.net.URLEncoder;
import java.sql.Date;
import java.util.Scanner;
import Model.ChuyenBay;
import Model.LichSuDatVe;
import Model.danhsachdatve;

import javax.swing.JTextField;

import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;

import javax.swing.ButtonGroup;
import javax.swing.DefaultCellEditor;
import javax.swing.ImageIcon;

import java.awt.Toolkit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.JTextArea;

import java.awt.CardLayout;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;

import javax.swing.JRadioButton;
import Login.LoginFrame;

public class DACS1 extends JFrame {
	private JPanel panel_2;
	private controller mouseli;
	private final Map<String, JButton> gheButtons = new HashMap<>();
	private final Set<String> gheDaDat = new HashSet<>();

	private JLabel lblTrangChu, lblVeMayBay, lblDanhSachDatVe, lblLichSuDatVe, lblHuongDan, lblHotLine;
	private static final long serialVersionUID = 1L;
	private JTable table;
	private DefaultTableModel model;
	private ArrayList<ChuyenBay> ds = new ArrayList<>();
	private JLabel lblanhnen;
	private JTextField diemdi, diemden;
	private DatePicker datePicker, datePickerNgaySinh, datePickerVe;
	private JRadioButton rbNam, rbNu, rdbMotChieu, rdbKhuHoi;
	private JTextField[] leftFields, rightFields;
	private JLabel selectedLabel = null;
	private JTextField textField_3, textField_4, textField_5, tfEmail, tfCMND, tfHoTen, tfSDT, tfSearchCMND;
	private int userId;
	private String currentUserName;

	public DACS1(String userName) {
		this.setTitle("VIVUBAY - ĐẶT VÉ MÁY BAY");
		this.setSize(1063, 737);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.currentUserName = userName;
		this.setIconImage(new ImageIcon(getClass().getResource("/View/maybay.png")).getImage());

		getContentPane().setLayout(null);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 153, 255));
		panel.setBounds(0, 0, 1049, 37);
		panel.setLayout(null);
		getContentPane().add(panel);

		JLabel lblUser = new JLabel(currentUserName);
		lblUser.setForeground(Color.WHITE);
		lblUser.setFont(new Font("Times New Roman", Font.BOLD, 17));
		lblUser.setIcon(new ImageIcon(Toolkit.getDefaultToolkit()
				.createImage(DACS1.class.getResource("Graphicloads-Flat-Finance-Person.24.png"))));
		lblUser.setBounds(802, 5, 200, 31);
		lblUser.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		panel.add(lblUser);

		JLabel logothoat = new JLabel("");
		logothoat.setIcon(new ImageIcon(Toolkit.getDefaultToolkit()
				.createImage(DACS1.class.getResource("Icons8-Windows-8-User-Interface-Login.24.png"))));
		logothoat.setBounds(998, 5, 30, 31);
		panel.add(logothoat);

		logothoat.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int result = JOptionPane.showConfirmDialog(DACS1.this, "Bạn có muốn đăng xuất khỏi tài khoản không?",
						"Xác nhận đăng xuất", JOptionPane.YES_NO_OPTION);
				if (result == JOptionPane.YES_OPTION) {
					dispose();
					new LoginFrame();
				}
			}
		});

		JPanel panel_1 = new JPanel();
		panel_1.setBounds(0, 36, 1049, 107);
		getContentPane().add(panel_1);
		panel_1.setLayout(null);

		JLabel lblViVuBay = new JLabel("ViVuBay");
		lblViVuBay.setBackground(new Color(255, 255, 255));
		lblViVuBay.setForeground(new Color(0, 153, 255));
		lblViVuBay.setFont(new Font("Snap ITC", Font.BOLD, 30));
		lblViVuBay.setIcon(new ImageIcon(Toolkit.getDefaultToolkit()
				.createImage(DACS1.class.getResource("Itzikgur-My-Seven-Travel-Airplane.96.png"))));
		lblViVuBay.setBounds(10, 10, 274, 96);
		panel_1.add(lblViVuBay);

		lblTrangChu = new JLabel("Trang chủ");
		lblTrangChu.setForeground(new Color(0, 153, 255));
		lblTrangChu.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblTrangChu.setIcon(new ImageIcon(Toolkit.getDefaultToolkit()
				.createImage(DACS1.class.getResource("Double-J-Design-Origami-Colored-Pencil-Blue-home.32.png"))));
		lblTrangChu.setBounds(294, 47, 118, 33);
		panel_1.add(lblTrangChu);

		lblHotLine = new JLabel("Hotline: 0826 778 435");
		lblHotLine.setForeground(new Color(255, 255, 255));
		lblHotLine.setFont(new Font("Times New Roman", Font.BOLD, 19));
		lblHotLine.setBounds(46, 12, 200, 15);
		panel.add(lblHotLine);

		lblVeMayBay = new JLabel("Vé máy bay");
		lblVeMayBay.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblVeMayBay.setForeground(new Color(0, 153, 255));
		lblVeMayBay.setIcon(
				new ImageIcon(Toolkit.getDefaultToolkit().createImage(DACS1.class.getResource("logomaybay.png"))));
		lblVeMayBay.setBounds(422, 47, 118, 33);
		panel_1.add(lblVeMayBay);

		lblDanhSachDatVe = new JLabel("Quản lý đặt chỗ");
		lblDanhSachDatVe.setForeground(new Color(0, 153, 255));
		lblDanhSachDatVe.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblDanhSachDatVe.setIcon(new ImageIcon(Toolkit.getDefaultToolkit()
				.createImage(DACS1.class.getResource("Icons8-Windows-8-Household-Booking.24.png"))));
		lblDanhSachDatVe.setBounds(560, 53, 161, 21);
		panel_1.add(lblDanhSachDatVe);

		lblLichSuDatVe = new JLabel("Lịch sử đặt vé");
		lblLichSuDatVe.setForeground(new Color(0, 153, 255));
		lblLichSuDatVe.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblLichSuDatVe.setIcon(new ImageIcon(Toolkit.getDefaultToolkit()
				.createImage(DACS1.class.getResource("Paomedia-Small-N-Flat-Book-bookmark.32.png"))));
		lblLichSuDatVe.setBounds(740, 47, 140, 33);
		panel_1.add(lblLichSuDatVe);

		lblHuongDan = new JLabel("Hướng dẫn");
		lblHuongDan.setForeground(new Color(0, 153, 255));
		lblHuongDan.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblHuongDan.setIcon(new ImageIcon(
				Toolkit.getDefaultToolkit().createImage(DACS1.class.getResource("Webiconset-Mobile-Note.32.png"))));
		lblHuongDan.setBounds(900, 53, 190, 21);
		panel_1.add(lblHuongDan);

		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 116, 1049, 2);
		separator_1.setForeground(Color.LIGHT_GRAY);
		panel_1.add(separator_1);

		panel_2 = new JPanel();
		panel_2.setBounds(0, 142, 1049, 558);
		getContentPane().add(panel_2);
		panel_2.setLayout(new CardLayout(0, 0));

		panel_2.add(createHomePanel(), "TrangChu");
		panel_2.add(createFlightPanel(), "ChuyenBay");
		panel_2.add(danhSachDatVePanel(), "DanhSachDatVe");
		panel_2.add(hienthilichsudatve(), "LichSuDatVe");
		panel_2.add(createHuongDanPanel(), "HuongDan");

		MouseListenerImpl mouseListener = new MouseListenerImpl(this);
		lblTrangChu.addMouseListener(mouseListener);
		lblVeMayBay.addMouseListener(mouseListener);
		lblDanhSachDatVe.addMouseListener(mouseListener);
		lblLichSuDatVe.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				JPanel newLichSu = hienthilichsudatve();
				panel_2.add(newLichSu, "LichSuDatVe");
				showPanel("LichSuDatVe");
				setActiveLabel(lblLichSuDatVe);
			}
		});
		lblHuongDan.addMouseListener(mouseListener);

		this.setVisible(true);
	}

	public JPanel createFlightPanel() {
		JPanel panel = new JPanel(null);
		panel.setBackground(Color.WHITE);

		JLabel lblTitle = new JLabel("Mở cánh cửa khám phá cùng ViVuBay");
		lblTitle.setFont(new Font("Times New Roman", Font.BOLD, 33));
		lblTitle.setBounds(230, 70, 560, 39);
		panel.add(lblTitle);

		JLabel lblSlogan = new JLabel("ViVuBay - Đặt chân lên đỉnh mây với một bước nhảy");
		lblSlogan.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblSlogan.setBounds(306, 100, 430, 47);
		panel.add(lblSlogan);

		rdbMotChieu = new JRadioButton("Một chiều");
		rdbMotChieu.setFont(new Font("Times New Roman", Font.BOLD, 20));
		rdbMotChieu.setBounds(87, 161, 126, 39);
		rdbMotChieu.setOpaque(false);
		panel.add(rdbMotChieu);

		rdbKhuHoi = new JRadioButton("Khứ hồi");
		rdbKhuHoi.setFont(new Font("Times New Roman", Font.BOLD, 20));
		rdbKhuHoi.setBounds(230, 161, 100, 39);
		rdbKhuHoi.setOpaque(false);
		panel.add(rdbKhuHoi);

		ButtonGroup group = new ButtonGroup();
		group.add(rdbMotChieu);
		group.add(rdbKhuHoi);
		rdbMotChieu.setSelected(true);

		JLabel lblDiemDi = new JLabel("Điểm đi:");
		lblDiemDi.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblDiemDi.setBounds(103, 238, 79, 26);
		panel.add(lblDiemDi);

		diemdi = new JTextField("");
		diemdi.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		diemdi.setBounds(185, 232, 293, 39);
		panel.add(diemdi);

		JLabel lblDiemDen = new JLabel("Điểm đến:");
		lblDiemDen.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblDiemDen.setBounds(532, 238, 90, 26);
		panel.add(lblDiemDen);

		diemden = new JTextField("");
		diemden.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		diemden.setBounds(630, 232, 302, 39);
		panel.add(diemden);

		JLabel lblNgayDi = new JLabel("Ngày đi:");
		lblNgayDi.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblNgayDi.setBounds(103, 313, 90, 26);
		panel.add(lblNgayDi);

		DatePickerSettings settings = new DatePickerSettings();
		settings.setFormatForDatesCommonEra("dd/MM/yyyy");
		settings.setAllowEmptyDates(false);
		datePicker = new DatePicker(settings);
		datePicker.getComponentDateTextField().setFont(new Font("Times New Roman", Font.PLAIN, 20));
		datePicker.setBounds(185, 310, 293, 39);
		panel.add(datePicker);

		JLabel lblNgayVe = new JLabel("Ngày về:");
		lblNgayVe.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblNgayVe.setBounds(532, 316, 90, 26);
		panel.add(lblNgayVe);
		lblNgayVe.setVisible(false);

		DatePickerSettings settingsVe = new DatePickerSettings();
		settingsVe.setFormatForDatesCommonEra("dd/MM/yyyy");
		settingsVe.setAllowEmptyDates(false);
		datePickerVe = new DatePicker(settingsVe);
		datePickerVe.getComponentDateTextField().setFont(new Font("Times New Roman", Font.PLAIN, 20));
		datePickerVe.setBounds(630, 310, 302, 39);
		panel.add(datePickerVe);
		datePickerVe.setVisible(false);

		ActionListener sc = new controller(this);
		JButton btnTimChuyen = new JButton("Tìm chuyến bay");
		btnTimChuyen.setActionCommand("TIMCHUYENBAY");
		btnTimChuyen.addActionListener(sc);
		btnTimChuyen.setBackground(Color.CYAN);
		btnTimChuyen.setFont(new Font("Time New Roman", Font.BOLD, 20));
		btnTimChuyen.setBounds(379, 404, 250, 50);
		panel.add(btnTimChuyen);

		rdbMotChieu.addActionListener(e -> {
			lblNgayVe.setVisible(false);
			datePickerVe.setVisible(false);
		});

		rdbKhuHoi.addActionListener(e -> {
			lblNgayVe.setVisible(true);
			datePickerVe.setVisible(true);
		});

		Color semiTransparentWhite = new Color(255, 255, 255, 150);
		RoundedLabel backgroundBox = new RoundedLabel("", 40);
		backgroundBox.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		backgroundBox.setBackground(semiTransparentWhite);
		backgroundBox.setBounds(40, 33, 954, 490);
		panel.add(backgroundBox);

		JLabel bgImage = new JLabel();
		bgImage.setBounds(0, 0, 1049, 558);
		ImageIcon bgIcon = new ImageIcon(getClass().getResource("/View/anhbautroi.jpg"));
		Image img = bgIcon.getImage().getScaledInstance(bgImage.getWidth(), bgImage.getHeight(), Image.SCALE_SMOOTH);
		bgImage.setIcon(new ImageIcon(img));
		panel.add(bgImage);

		return panel;
	}

	public JPanel createHomePanel() {
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setForeground(new Color(255, 255, 255));
		panel.setPreferredSize(new Dimension(1049, 1400));
		panel.setLayout(null);

		JScrollPane scrollPane = new JScrollPane(panel);
		scrollPane.setAlignmentY(Component.BOTTOM_ALIGNMENT);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

		lblanhnen = new JLabel();
		lblanhnen.setBounds(0, 0, 1049, 558);
		panel.add(lblanhnen);
		ImageIcon originalIcon = new ImageIcon(getClass().getResource("/View/gioithieu.png"));
		Image img = originalIcon.getImage().getScaledInstance(lblanhnen.getWidth(), lblanhnen.getHeight(),
				Image.SCALE_SMOOTH);
		lblanhnen.setIcon(new ImageIcon(img));
		panel.add(lblanhnen);

		RoundedLabel lbltrangchu1 = new RoundedLabel(
				"<html>" + "<div style='text-align:left; font-size:11px; padding:10px;'>"
						+ "<h2 style='text-align:center;'>Tại sao phải chọn ViVuBay?</h2>" + "</div></html>",
				40);

		lbltrangchu1.setBackground(new Color(255, 250, 205));
		lbltrangchu1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lbltrangchu1.setBounds(608, 581, 321, 51);
		lbltrangchu1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		panel.add(lbltrangchu1);

		RoundedLabel lblgioithieu = new RoundedLabel("<html>"
				+ "<div style='text-align:left; font-size:11px; padding:10px;'>"
				+ "<h2 style='text-align:center;'>Giới thiệu</h2>"
				+ "Chào mừng bạn đến với hệ thống đặt vé máy bay trực tuyến! 🚀<br><br>"

				+ "Ứng dụng giúp bạn tìm kiếm và đặt vé nhanh chóng chỉ với vài thao tác đơn giản. Không cần đăng ký tài khoản, bạn có thể dễ dàng:<br><br>"

				+ "✔️ Tra cứu thông tin chuyến bay theo điểm đi, điểm đến, và ngày bay.<br><br>"
				+ "✔️ Xem giá vé và lựa chọn chuyến bay phù hợp với nhu cầu.<br><br>"
				+ "✔️ Đặt vé ngay lập tức và nhận mã đặt chỗ nhanh chóng.<br><br>"

				+ "✨ Tiện lợi – Nhanh chóng – Dễ sử dụng ✨<br><br>"

				+ "Bắt đầu hành trình của bạn ngay hôm nay! 🛫" + "</div></html>", 60);

		lblgioithieu.setBackground(new Color(255, 250, 205));
		lblgioithieu.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblgioithieu.setBounds(10, 568, 487, 329);
		lblgioithieu.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		panel.add(lblgioithieu);

		JLabel lblanh1 = new JLabel("");
		lblanh1.setBounds(600, 629, 63, 51);
		lblanh1.setIcon(new ImageIcon(
				Toolkit.getDefaultToolkit().createImage(DACS1.class.getResource("Zerode-Plump-Search.48.png"))));
		panel.add(lblanh1);

		RoundedLabel lblanh1_1 = new RoundedLabel("<html>"
				+ "<h2 style='text-align:center; font-size:10px'>Dễ dàng tìm kiếm – Đặt vé chỉ trong vài phút</h2>"
				+ "</html>", 20);
		lblanh1_1.setBackground(new Color(255, 250, 205));
		lblanh1_1.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblanh1_1.setBounds(524, 669, 219, 69);
		lblanh1_1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		panel.add(lblanh1_1);

		JLabel lblanh2 = new JLabel("");
		lblanh2.setIcon(new ImageIcon(
				Toolkit.getDefaultToolkit().createImage(DACS1.class.getResource("Rockettheme-Ecommerce-Sale.48.png"))));
		lblanh2.setBounds(863, 620, 45, 60);
		panel.add(lblanh2);

		RoundedLabel lblanh2_1 = new RoundedLabel(
				"<html><h2 style='text-align:center; font-size:10px'>Giá vé tốt – Ưu đãi hấp dẫn mỗi ngày</h2></html>",
				20);
		lblanh2_1.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblanh2_1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		lblanh2_1.setBackground(new Color(255, 250, 205));
		lblanh2_1.setBounds(777, 673, 234, 65);
		panel.add(lblanh2_1);

		JLabel lblanh3 = new JLabel("");
		lblanh3.setIcon(new ImageIcon(Toolkit.getDefaultToolkit().createImage(
				DACS1.class.getResource("Custom-Icon-Design-Flatastic-3-Payment-creditcard-visa.48.png"))));
		lblanh3.setBounds(608, 776, 56, 51);
		panel.add(lblanh3);

		RoundedLabel lblanh3_1 = new RoundedLabel(
				"<html><h2 style='text-align:center; font-size:10px'>Đặt vé an toàn – Thanh toán linh hoạt</h2></html>",
				20);
		lblanh3_1.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblanh3_1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		lblanh3_1.setBackground(new Color(255, 250, 205));
		lblanh3_1.setBounds(524, 819, 234, 65);
		panel.add(lblanh3_1);

		JLabel lblanh4 = new JLabel("");
		lblanh4.setIcon(new ImageIcon(Toolkit.getDefaultToolkit().createImage(DACS1.class.getResource(
				"Icons-Land-Vista-People-Occupations-Technical-Support-Representative-Male-Light.48.png"))));
		lblanh4.setBounds(863, 776, 56, 51);
		panel.add(lblanh4);

		RoundedLabel lblanh4_1 = new RoundedLabel(
				"<html><h2 style='text-align:center; font-size:10px'>Hỗ trợ tận tâm 24/7 – Đồng hành cùng bạn mọi lúc\r\n"
						+ "</h2></html>",
				20);

		lblanh4_1.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblanh4_1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		lblanh4_1.setBackground(new Color(255, 250, 205));
		lblanh4_1.setBounds(777, 819, 234, 65);
		panel.add(lblanh4_1);

		RoundedLabel nen5 = new RoundedLabel("<html>" + "<div style='text-align:left; font-size:11px; padding:10px;'>"
				+ "<h2 style='text-align:center;'></h2>" + "</div></html>", 40);

		panel.add(nen5);
		nen5.setBackground(new Color(255, 250, 205));
		nen5.setFont(new Font("Tahoma", Font.PLAIN, 13));
		nen5.setBounds(524, 568, 487, 329);
		nen5.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		JLabel lbldanhgia = new JLabel("<html>Đánh giá từ những <br>người đã trải nghiệm</html>");
		lbldanhgia.setFont(new Font("Times New Roman", Font.BOLD, 27));
		lbldanhgia.setBounds(42, 928, 279, 69);
		panel.add(lbldanhgia);

		JLabel lbldanhgia1 = new JLabel(
				"<html>Khách hàng chia sẽ về những kỉ niệm tuyệt với trên chuyến <br> du lịch với chúng tôi</html>");
		lbldanhgia1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lbldanhgia1.setBounds(524, 907, 487, 106);
		panel.add(lbldanhgia1);

		JLabel lblReviewLeThi = new JLabel("<html>"
				+ "<p style='margin:5px'><strong>Lê Thị H. – Nhân viên văn phòng</strong> (5/5 sao)</p>"
				+ "<p style='margin:5px'>" + "Mình khá bất ngờ với sự đơn giản nhưng hiệu quả của ứng dụng.<br>"
				+ "Phần tìm chuyến bay hiển thị rõ thông tin giờ đi – giờ đến, giá vé và hãng bay.<br>"
				+ "Giao diện thanh toán cũng rất trực quan, có cảnh báo khi tài khoản không đủ tiền hoặc nhập sai thông tin.<br>"
				+ "Mình cảm thấy yên tâm khi thao tác." + "</p></html>");
		lblReviewLeThi.setFont(new Font("Times New Roman", Font.PLAIN, 17));
		lblReviewLeThi.setOpaque(true);
		lblReviewLeThi.setBackground(new Color(240, 248, 255));
		lblReviewLeThi.setForeground(new Color(0, 51, 102));
		lblReviewLeThi.setIconTextGap(15);
		lblReviewLeThi.setBorder(
				BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 2, true),
						BorderFactory.createEmptyBorder(10, 10, 10, 10)));
		lblReviewLeThi.setBounds(62, 1188, 736, 148);
		panel.add(lblReviewLeThi);

		JLabel lblAvatarLeThi = new JLabel("");
		lblAvatarLeThi.setHorizontalAlignment(SwingConstants.LEFT);
		lblAvatarLeThi.setIcon(new ImageIcon(
				DACS1.class.getResource("/View/Icons-Land-Vista-People-Office-Customer-Male-Light.96.png")));
		lblAvatarLeThi.setBounds(52, 1007, 121, 148);
		panel.add(lblAvatarLeThi);

		JLabel lblReviewNguyenMinh = new JLabel("<html>"
				+ "<p style='margin:5px'><strong>Nguyễn Minh T. – Sinh viên đại học CNTT</strong> (5/5 sao)</p>"
				+ "<p style='margin:5px'>" + "Ứng dụng đặt vé máy bay hoạt động mượt mà và rất dễ sử dụng.<br>"
				+ "Giao diện thân thiện, bố cục rõ ràng, chỉ cần vài cú click là đã tìm được chuyến bay phù hợp.<br>"
				+ "Điều mình thích nhất là không cần đăng nhập, thao tác nhanh và tiện lợi.<br>"
				+ "Rất phù hợp với người bận rộn hoặc không muốn đăng ký tài khoản." + "</p></html>");
		lblReviewNguyenMinh.setFont(new Font("Times New Roman", Font.PLAIN, 17));
		lblReviewNguyenMinh.setOpaque(true);
		lblReviewNguyenMinh.setBackground(new Color(240, 248, 255));
		lblReviewNguyenMinh.setForeground(new Color(0, 51, 102));
		lblReviewNguyenMinh.setIconTextGap(15);
		lblReviewNguyenMinh.setBorder(
				BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 2, true),
						BorderFactory.createEmptyBorder(10, 10, 10, 10)));
		lblReviewNguyenMinh.setBounds(193, 1023, 670, 131);
		panel.add(lblReviewNguyenMinh);

		JLabel lblAvatarNguyenMinh = new JLabel("");
		lblAvatarNguyenMinh.setHorizontalAlignment(SwingConstants.LEFT);
		lblAvatarNguyenMinh.setIcon(new ImageIcon(
				DACS1.class.getResource("/View/Icons-Land-Vista-People-Office-Client-Female-Light.96.png")));
		lblAvatarNguyenMinh.setBounds(834, 1188, 121, 148);
		panel.add(lblAvatarNguyenMinh);

		RoundedLabel nen2 = new RoundedLabel(
				"<html><div style='text-align:left; font-size:11px; padding:10px;'><h2 style='text-align:center;'></h2></div></html>",
				40);
		nen2.setFont(new Font("Tahoma", Font.PLAIN, 13));
		nen2.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		nen2.setBackground(new Color(240, 255, 255));
		nen2.setBounds(10, 907, 1001, 489);
		panel.add(nen2);

		scrollPane.setPreferredSize(new Dimension(1049, 1400));
		panel.revalidate();
		panel.repaint();

		JPanel Paneltrangchu = new JPanel();
		Paneltrangchu.setLayout(new BorderLayout(0, 0));
		Paneltrangchu.add(scrollPane, BorderLayout.CENTER);

		return Paneltrangchu;
	}

	public JPanel danhSachDatVePanel() {
		JPanel mainPanel = new JPanel(null);
		mainPanel.setBackground(new Color(242, 249, 255));

		Font labelFont = new Font("Times New Roman", Font.BOLD, 16);
		Font inputFont = new Font("Times New Roman", Font.PLAIN, 15);

		JPanel searchPanel = new JPanel(null);
		searchPanel.setBackground(new Color(220, 235, 250));
		searchPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(180, 200, 255)),
				"Tìm kiếm hành khách", 0, 0, labelFont));
		searchPanel.setBounds(340, 10, 690, 70);
		mainPanel.add(searchPanel);

		JLabel lblSearchCMND = new JLabel("CCCD:");
		lblSearchCMND.setFont(labelFont);
		lblSearchCMND.setBounds(20, 28, 60, 25);
		searchPanel.add(lblSearchCMND);

		tfSearchCMND = new JTextField();
		tfSearchCMND.setFont(inputFont);
		tfSearchCMND.setBounds(80, 28, 400, 25);
		tfSearchCMND.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
		searchPanel.add(tfSearchCMND);

		ActionListener sc = new controller(this);
		JButton btnSearch = new JButton("Tìm Kiếm");
		btnSearch.setFont(labelFont);
		btnSearch.setActionCommand("TIMKIEM");
		btnSearch.addActionListener(sc);
		btnSearch.setBounds(500, 25, 140, 30);
		btnSearch.setFocusPainted(false);
		btnSearch.setBackground(new Color(179, 217, 255));
		btnSearch.setBorder(BorderFactory.createLineBorder(new Color(130, 180, 255), 1));
		searchPanel.add(btnSearch);

		int fieldX = 30, labelWidth = 90, fieldWidth = 210, height = 30;
		int y = 90;

		String[] labels = { "CCCD:", "Họ và tên:", "SĐT:", "Giới Tính:", "Ngày sinh:" };
		JLabel[] lbls = new JLabel[labels.length];
		JTextField[] tfs = { tfCMND = new JTextField(), tfHoTen = new JTextField(), tfSDT = new JTextField() };

		for (int i = 0; i < 3; i++) {
			lbls[i] = new JLabel(labels[i]);
			lbls[i].setFont(labelFont);
			lbls[i].setBounds(fieldX, y, labelWidth, height);
			mainPanel.add(lbls[i]);

			tfs[i].setFont(inputFont);
			tfs[i].setBounds(fieldX + labelWidth, y, fieldWidth, height);
			tfs[i].setBorder(BorderFactory.createLineBorder(new Color(160, 160, 160)));
			mainPanel.add(tfs[i]);
			y += 45;
		}

		lbls[3] = new JLabel(labels[3]);
		lbls[3].setFont(labelFont);
		lbls[3].setBounds(fieldX, y, labelWidth, height);
		mainPanel.add(lbls[3]);

		rbNam = new JRadioButton("Nam");
		rbNam.setFont(inputFont);
		rbNam.setBackground(mainPanel.getBackground());
		rbNam.setBounds(fieldX + labelWidth, y, 70, height);
		mainPanel.add(rbNam);

		rbNu = new JRadioButton("Nữ");
		rbNu.setFont(inputFont);
		rbNu.setBackground(mainPanel.getBackground());
		rbNu.setBounds(fieldX + labelWidth + 80, y, 70, height);
		mainPanel.add(rbNu);

		ButtonGroup bgGender = new ButtonGroup();
		bgGender.add(rbNam);
		bgGender.add(rbNu);
		y += 45;

		lbls[4] = new JLabel(labels[4]);
		lbls[4].setFont(labelFont);
		lbls[4].setBounds(fieldX, y, labelWidth, height);
		mainPanel.add(lbls[4]);

		DatePickerSettings dateSettings = new DatePickerSettings();
		dateSettings.setFormatForDatesCommonEra("dd/MM/yyyy");
		dateSettings.setAllowEmptyDates(false);
		datePickerNgaySinh = new DatePicker(dateSettings);
		datePickerNgaySinh.setFont(inputFont);
		datePickerNgaySinh.setBounds(fieldX + labelWidth, y, fieldWidth, height);
		datePickerNgaySinh.getComponentDateTextField().setFont(new Font("Times New Roman", Font.PLAIN, 16));
		mainPanel.add(datePickerNgaySinh);

		String[] buttonTexts = { "Xóa", "Cập nhật", "Chi tiết", "Thanh toán" };
		String[] actions = { "XOA", "CAPNHAT", "CHITIET", "THANHTOAN" };
		Color[] colors = { new Color(255, 102, 102), new Color(255, 204, 102), new Color(153, 204, 255),
				new Color(153, 255, 204) };

		for (int i = 0; i < buttonTexts.length; i++) {
			JButton btn = new JButton(buttonTexts[i]);
			btn.setFont(labelFont);
			setIconImage(new ImageIcon(getClass().getResource("/View/maybay.png")).getImage());
			btn.setActionCommand(actions[i]);
			btn.addActionListener(sc);
			btn.setBounds(fieldX + 15 + (i % 2) * 130, y + 50 + (i / 2) * 45, 120, 35);
			btn.setFocusPainted(false);
			btn.setBackground(colors[i]);
			btn.setBorder(BorderFactory.createLineBorder(colors[i].darker(), 1, true));
			btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

			mainPanel.add(btn);
		}

		String[] columns = { "CCCD", "Họ và tên", "SĐT", "Ngày sinh", "Giới tính", "Ngày bay", "Giờ bay",
				"Giá tiền" };
		model = new DefaultTableModel(columns, 0);
		table = new JTable(model) {
			@Override
			public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
				Component comp = super.prepareRenderer(renderer, row, column);
				if (!isRowSelected(row)) {
					comp.setBackground(row % 2 == 0 ? Color.WHITE : new Color(235, 245, 255)); 
				} else {
					comp.setBackground(new Color(204, 229, 255)); 
					comp.setForeground(Color.BLACK);
				}
				if (comp instanceof JComponent) {
					((JComponent) comp)
							.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(220, 220, 220)));
				}
				return comp;
			}
		};
		table.setRowHeight(28);
		table.setFont(inputFont);
		table.setSelectionBackground(new Color(204, 229, 255));
		table.setGridColor(new Color(220, 220, 220));
		table.setShowGrid(true);
		table.getTableHeader().setFont(labelFont);
		table.getTableHeader().setBackground(new Color(200, 220, 255));
		table.getTableHeader().setReorderingAllowed(false);

		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(340, 90, 690, 450);
		scrollPane.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(180, 200, 255)),
				"Danh sách vé đã đặt", 0, 0, labelFont));
		mainPanel.add(scrollPane);

		table.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
				int row = table.getSelectedRow();
				tfCMND.setText(model.getValueAt(row, 0).toString());
				tfCMND.setEditable(false);
				tfHoTen.setText(model.getValueAt(row, 1).toString());
				tfSDT.setText(model.getValueAt(row, 2).toString());

				String ngaySinhStr = model.getValueAt(row, 3).toString();
				try {
					LocalDate ngaySinh = LocalDate.parse(ngaySinhStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
					datePickerNgaySinh.setDate(ngaySinh);
				} catch (Exception ex) {
					datePickerNgaySinh.clear();
				}

				String gioiTinh = model.getValueAt(row, 4).toString();
				if (gioiTinh.equalsIgnoreCase("Nam")) {
					rbNam.setSelected(true);
				} else if (gioiTinh.equalsIgnoreCase("Nữ")) {
					rbNu.setSelected(true);
				}
			}
		});

		return mainPanel;
	}

	public JPanel hienthilichsudatve() {
		JPanel panelLichSu = new JPanel(new BorderLayout());
		panelLichSu.setBackground(new Color(242, 249, 255));

		JLabel lblTitle = new JLabel("LỊCH SỬ ĐẶT VÉ", SwingConstants.CENTER);
		lblTitle.setFont(new Font("Times New Roman", Font.BOLD, 28));
		lblTitle.setForeground(new Color(0, 102, 204));
		lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
		panelLichSu.add(lblTitle, BorderLayout.NORTH);

		String[] columnNames = { "CCCD", "Họ tên", "SĐT", "Ngày sinh", "Giới tính", "Điểm đi", "Điểm đến", "Ngày bay",
				"Ngày về", "Giờ bay", "Giờ hạ cánh", "Số ghế", "Giá vé", "Ngày đặt" };

		DefaultTableModel historyModel = new DefaultTableModel(columnNames, 0);
		JTable tblHistory = new JTable(historyModel) {
			@Override
			public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
				Component comp = super.prepareRenderer(renderer, row, column);
				if (!isRowSelected(row)) {
					comp.setBackground(row % 2 == 0 ? Color.WHITE : new Color(235, 245, 255));
				} else {
					comp.setBackground(new Color(204, 229, 255));
					comp.setForeground(Color.BLACK);
				}
				if (comp instanceof JComponent) {
					((JComponent) comp)
							.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(220, 220, 220)));
				}
				return comp;
			}
		};

		tblHistory.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		tblHistory.setRowHeight(26);
		tblHistory.setSelectionBackground(new Color(204, 229, 255));
		tblHistory.setSelectionForeground(Color.BLACK);
		tblHistory.setShowHorizontalLines(false);
		tblHistory.setShowVerticalLines(false);
		tblHistory.setGridColor(new Color(220, 220, 220));
		tblHistory.setBackground(Color.WHITE);

		JTableHeader header = tblHistory.getTableHeader();
		header.setFont(new Font("Times New Roman", Font.BOLD, 14));
		header.setBackground(new Color(200, 220, 255));
		header.setForeground(new Color(0, 51, 102));
		header.setPreferredSize(new Dimension(header.getWidth(), 32));
		header.setReorderingAllowed(false);
		header.setOpaque(true);

		JScrollPane scrollPane = new JScrollPane(tblHistory, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1),
				"Danh sách vé đã đặt", TitledBorder.LEADING, TitledBorder.TOP,
				new Font("Times New Roman", Font.BOLD, 14), new Color(0, 102, 204)));
		scrollPane.getViewport().setBackground(Color.WHITE);

		panelLichSu.add(scrollPane, BorderLayout.CENTER);

		try {
			List<LichSuDatVe> danhSachVe = lichsudatveDAO.getInstance().selectByUserId(userId);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

			for (LichSuDatVe ve : danhSachVe) {
				Object[] row = ve.toObjectArray();

				int[] dateIndexes = { 7, 8, 13 };
				for (int index : dateIndexes) {
					if (index < row.length && row[index] != null) {
						try {
							if (row[index] instanceof LocalDate) {
								row[index] = ((LocalDate) row[index]).format(formatter);
							} else if (row[index] instanceof Date) {
								row[index] = new SimpleDateFormat("dd/MM/yyyy").format((Date) row[index]);
							} else if (row[index] instanceof String) {
								LocalDate parsed = LocalDate.parse((String) row[index]);
								row[index] = parsed.format(formatter);
							}
						} catch (Exception e) {
						}
					}
				}

				historyModel.addRow(row);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(null, "Không thể tải dữ liệu lịch sử đặt vé từ CSDL!", "Lỗi",
					JOptionPane.ERROR_MESSAGE);
		}

		return panelLichSu;
	}

	public void lichsudatve() {
		if (leftFields == null || rightFields == null) {
			JOptionPane.showMessageDialog(this, "Bạn cần xác nhận vé trước khi xem lịch sử đặt vé!");
			return;
		}

		int selectedRow = table.getSelectedRow();
		if (selectedRow == -1)
			return;

		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

			String cmnd = model.getValueAt(selectedRow, 0).toString();
			String hoten = model.getValueAt(selectedRow, 1).toString();
			String sdt = model.getValueAt(selectedRow, 2).toString();

			LocalDate ngaysinh = LocalDate.parse(model.getValueAt(selectedRow, 3).toString(), formatter);
			String gioitinh = model.getValueAt(selectedRow, 4).toString();

			String Diemdi = diemdi.getText().trim();
			String Diemden = diemden.getText().trim();
			LocalDate ngaybay = LocalDate.parse(model.getValueAt(selectedRow, 5).toString(), formatter);

			LocalDate ngayve = null;
			if (rdbKhuHoi.isSelected() && datePickerVe.getDate() != null) {
				ngayve = datePickerVe.getDate();
			}

			String giobay = model.getValueAt(selectedRow, 6).toString();
			String giohacanh = leftFields[4].getText().trim();
			String soghe = leftFields[5].getText().trim();
			String giaStr = model.getValueAt(selectedRow, 7).toString();
			giaStr = giaStr.replace(",", "").replace(" VND", "").trim();
			double giave = Double.parseDouble(giaStr);
			LocalDate ngaydat = LocalDate.now();

			LichSuDatVe ve = new LichSuDatVe(cmnd, hoten, sdt, ngaysinh, gioitinh, Diemdi, Diemden, ngaybay, ngayve,
					giobay, giohacanh, soghe, giave, ngaydat, userId);
			int kq = lichsudatveDAO.getInstance().them(ve);
			if (kq <= 0) {
				JOptionPane.showMessageDialog(null, "Không thể lưu lịch sử vé!");
			}

		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi lưu lịch sử vé!");
		}
	}

	public JPanel createHuongDanPanel() {
		JPanel panel = new JPanel();
		panel.setBackground(new Color(230, 245, 255));
		panel.setLayout(null);

		JLabel lblTitle = new JLabel("HƯỚNG DẪN SỬ DỤNG", SwingConstants.CENTER);
		lblTitle.setBounds(0, 10, 1051, 33);
		lblTitle.setFont(new Font("Times New Roman", Font.BOLD, 28));
		lblTitle.setForeground(new Color(0, 102, 204));
		panel.add(lblTitle);

		RoundedLabel huongdan = new RoundedLabel(
				"<html><div style='padding: 10px; width: 870px; font-family: Times New Roman; font-size: 14px;'>"
						+ "Để đặt vé máy bay trực tuyến nhanh chóng, Quý khách cần truy cập hệ thống đặt vé máy bay trực tuyến – <b>VivuBay</b>.<br><br>"

						+ "<b>✈️ Bước 1: Tìm kiếm chuyến bay</b><br>"
						+ "- Nhấn vào nút <b>“Vé máy bay”</b> và điền thông tin vào Form tìm kiếm:<br>"
						+ "&emsp;• Tick chọn <b>“một chiều”</b> hoặc <b>“khứ hồi”</b>.<br>"
						+ "&emsp;• Chọn <b>“Điểm đi”</b> và <b>“Điểm đến”</b> bằng gợi ý hoặc nhập tay.<br>"
						+ "&emsp;• Chọn ngày đi hoặc ngày về phù hợp.<br>"
						+ "&emsp;• Bấm nút <b>“Tìm chuyến bay”</b>.<br><br>"

						+ "<b>🛫 Bước 2: So sánh và lựa chọn chuyến bay</b><br>"
						+ "- Danh sách các chuyến bay sẽ hiển thị.<br>"
						+ "- Click <b>“Chọn”</b> chuyến bay và nhấn <b>“Tiếp tục”</b>.<br><br>"

						+ "<b>👤 Bước 3: Nhập thông tin cá nhân</b><br>"
						+ "- Nhập thông tin hành khách và liên hệ đầy đủ, chính xác.<br>"
						+ "- Đọc lại toàn bộ thông tin trước khi thanh toán: Tổng tiền, thông tin khách, điều kiện vé,...<br>"
						+ "- Nhấn <b>“Tiếp tục”</b> để tới bước thanh toán.<br><br>"

						+ "<b>💳 Bước 4: Thanh toán qua mã QR</b><br>"
						+ "- Quét mã QR ngân hàng và nhập Gmail để nhận xác nhận.<br>"
						+ "- Sau thanh toán, xem vé tại mục <b>“Lịch sử đặt vé”</b>.<br><br>"

						+ "<b>📞 Chú ý:</b> Nếu gặp khó khăn, hãy gọi <b>0826 778 435</b> để được hỗ trợ!"
						+ "</div></html>",
				60);

		huongdan.setBackground(new Color(204, 255, 255));
		huongdan.setFont(new Font("Tahoma", Font.PLAIN, 12));
		huongdan.setBounds(45, 43, 958, 515);
		huongdan.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		panel.add(huongdan);

		return panel;
	}

	public JLabel getLblTrangChu() {
		return lblTrangChu;
	}

	public JLabel getLblVeMayBay() {
		return lblVeMayBay;
	}

	public JLabel getLblDanhSachDatVe() {
		return lblDanhSachDatVe;
	}

	public JLabel getHuongDandatve() {
		return lblLichSuDatVe;
	}

	public void showPanel(String panelName) {
		CardLayout cardLayout = (CardLayout) panel_2.getLayout();
		cardLayout.show(panel_2, panelName);
	}

	public void giaodientimchuyenbay(String diemdi, String diemden, String ngaydiStr, String ngayveStr,
			LocalDate ngayDi, LocalDate ngayVe) {
		setIconImage(new ImageIcon(getClass().getResource("/View/maybay.png")).getImage());
		JFrame jftimchuyenbay = new JFrame("Tìm chuyến bay");
		jftimchuyenbay.setSize(1063, 737);
		jftimchuyenbay.setResizable(false);
		jftimchuyenbay.setIconImage(new ImageIcon(getClass().getResource("/View/maybay.png")).getImage());
		jftimchuyenbay.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		jftimchuyenbay.setLocationRelativeTo(null);

		JPanel panel = new JPanel(null);
		panel.setBackground(new Color(242, 249, 255));
		jftimchuyenbay.setContentPane(panel);

		JLabel lblTitle = new JLabel("DANH SÁCH CHUYẾN BAY", SwingConstants.CENTER);
		lblTitle.setBounds(0, 27, 1100, 40);
		lblTitle.setFont(new Font("Times New Roman", Font.BOLD, 33));
		lblTitle.setForeground(new Color(0, 102, 204));
		panel.add(lblTitle);

		Font labelFont = new Font("Times New Roman", Font.PLAIN, 18);

		JLabel lblDiemDi = new JLabel("Điểm đi:");
		lblDiemDi.setBounds(80, 95, 80, 30);
		lblDiemDi.setFont(labelFont);
		lblDiemDi.setForeground(new Color(0, 102, 204));
		panel.add(lblDiemDi);

		JTextField tfDiemDi = new JTextField(diemdi);
		tfDiemDi.setBounds(180, 95, 224, 30);
		tfDiemDi.setFont(labelFont);
		tfDiemDi.setEditable(false);
		tfDiemDi.setBackground(Color.WHITE);
		panel.add(tfDiemDi);

		JLabel lblDiemDen = new JLabel("Điểm đến:");
		lblDiemDen.setBounds(600, 95, 100, 30);
		lblDiemDen.setFont(labelFont);
		lblDiemDen.setForeground(new Color(0, 102, 204));
		panel.add(lblDiemDen);

		JTextField tfDiemDen = new JTextField(diemden);
		tfDiemDen.setBounds(710, 95, 224, 30);
		tfDiemDen.setFont(labelFont);
		tfDiemDen.setEditable(false);
		tfDiemDen.setBackground(Color.WHITE);
		panel.add(tfDiemDen);

		JLabel lblNgayDi = new JLabel("Ngày đi:");
		lblNgayDi.setBounds(80, 140, 80, 30);
		lblNgayDi.setFont(labelFont);
		lblNgayDi.setForeground(new Color(0, 102, 204));
		panel.add(lblNgayDi);

		JTextField tfNgayDi = new JTextField(ngaydiStr);
		tfNgayDi.setBounds(180, 140, 224, 30);
		tfNgayDi.setFont(labelFont);
		tfNgayDi.setEditable(false);
		tfNgayDi.setBackground(Color.WHITE);
		panel.add(tfNgayDi);

		if (ngayveStr != null && !ngayveStr.equals("Chưa có ngày về")) {
			JLabel lblNgayVe = new JLabel("Ngày về:");
			lblNgayVe.setBounds(600, 140, 100, 30);
			lblNgayVe.setFont(labelFont);
			lblNgayVe.setForeground(new Color(0, 102, 204));
			panel.add(lblNgayVe);

			JTextField tfNgayVe = new JTextField(ngayveStr);
			tfNgayVe.setBounds(710, 140, 224, 30);
			tfNgayVe.setFont(labelFont);
			tfNgayVe.setEditable(false);
			tfNgayVe.setBackground(Color.WHITE);
			panel.add(tfNgayVe);
		}

		String[] columnNames = { "Mã", "Hãng", "Điểm đi", "Điểm đến", "Khởi hành", "Hạ cánh", "Ngày đi", "Ngày về",
				"Giá", "Chọn" };
		DefaultTableModel model = new DefaultTableModel(null, columnNames) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return column == 9;
			}
		};

		JTable table = new JTable(model) {
			@Override
			public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
				if (getColumnName(column).equals("Chọn")) {
					return super.prepareRenderer(renderer, row, column);
				}

				Component comp = super.prepareRenderer(renderer, row, column);
				if (!isRowSelected(row)) {
					comp.setBackground(row % 2 == 0 ? Color.WHITE : new Color(235, 245, 255));
				} else {
					comp.setBackground(new Color(204, 229, 255));
					comp.setForeground(Color.BLACK);
				}
				if (comp instanceof JComponent) {
					((JComponent) comp)
							.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(220, 220, 220)));
				}
				return comp;
			}
		};
		table.setRowHeight(28);
		table.setFont(new Font("Times New Roman", Font.PLAIN, 16));

		table.setGridColor(new Color(200, 220, 240));
		table.setSelectionBackground(new Color(204, 229, 255));
		table.setSelectionForeground(Color.BLACK);
		table.setShowHorizontalLines(true);
		table.setShowVerticalLines(true);

		JTableHeader header = table.getTableHeader();
		header.setFont(new Font("Times New Roman", Font.BOLD, 16));
		header.setBackground(new Color(220, 230, 250));
		header.setForeground(new Color(0, 102, 204));
		header.setOpaque(true);

		table.getColumn("Chọn").setCellRenderer(new ButtonRenderer());
		table.getColumn("Chọn").setCellEditor(new ButtonEditor(new JCheckBox(), jftimchuyenbay));

		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(40, 190, 980, 500);
		scrollPane.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
		panel.add(scrollPane);

		danhsachchuyenbay(diemdi, diemden, ngayDi,
				(ngayveStr != null && !ngayveStr.equals("Chưa có ngày về")
						? LocalDate.parse(ngayveStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"))
						: null),
				table);

		jftimchuyenbay.setVisible(true);
	}

	class ButtonRenderer extends JButton implements TableCellRenderer {
		public ButtonRenderer() {
			setOpaque(true);
		}

		public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,
				int row, int column) {
			setText("Chọn");
			return this;
		}
	}

	public class ButtonEditor extends DefaultCellEditor {
		protected JButton button;
		private boolean clicked;
		private JTable table;
		private JFrame mainFrame;

		public ButtonEditor(JCheckBox checkBox, JFrame mainFrame) {
			super(checkBox);
			this.mainFrame = mainFrame;

			button = new JButton("Chọn");
			button.setOpaque(true);

			button.addActionListener(e -> {
				fireEditingStopped();
				int row = table.getSelectedRow();
				if (row >= 0) {
					String diemDi = table.getValueAt(row, 2).toString();
					String diemDen = table.getValueAt(row, 3).toString();
					String gioKhoiHanh = table.getValueAt(row, 4).toString();
					String gioHaCanh = table.getValueAt(row, 5).toString();
					String ngayBay = table.getValueAt(row, 6).toString();
					String ngayVe = table.getValueAt(row, 7).toString();

					if (ngayVe == null || ngayVe.isBlank()) {
						ngayVe = "Chưa có ngày về";
					}

					Component[] components = mainFrame.getContentPane().getComponents();
					for (Component comp : components) {
						if (comp instanceof JPanel panel) {
							for (Component c : panel.getComponents()) {
								if (c instanceof JTextField tf && tf.getBounds().x == 600 && tf.getBounds().y == 90) {
									ngayBay = tf.getText();
									break;
								}
							}
						}
					}

					String giaVeStr = table.getValueAt(row, 8).toString();
					giaVeStr = giaVeStr.replace(",", "").replace(" VND", "");
					double giaVeDouble = Double.parseDouble(giaVeStr);

					DecimalFormat df = new DecimalFormat("#,###");
					String giaVeFormatted = df.format(giaVeDouble) + " VND";

					giaodiendangnhapthongtin(mainFrame, diemDi, diemDen, ngayBay, gioKhoiHanh, gioHaCanh,
							giaVeFormatted, ngayVe);

				}
			});
		}

		@Override
		public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row,
				int column) {
			this.table = table;
			clicked = true;
			return button;
		}

		@Override
		public Object getCellEditorValue() {
			return "";
		}

		@Override
		public boolean stopCellEditing() {
			clicked = false;
			return super.stopCellEditing();
		}
	}

	public void giaodiendangnhapthongtin(JFrame frame, String diemDi, String diemDen, String ngayBay,
			String gioKhoiHanh, String gioHaCanh, String giave, String ngayVe) {
		JPanel panel = new JPanel(null);
		panel.setBackground(new Color(242, 249, 255));
		this.setResizable(false);
		setIconImage(new ImageIcon(getClass().getResource("/View/maybay.png")).getImage());
		JLabel lblTitle = new JLabel("XÁC NHẬN ĐẶT VÉ", JLabel.CENTER);
		lblTitle.setFont(new Font("Times New Roman", Font.BOLD, 28));
		lblTitle.setForeground(new Color(0, 102, 204));
		lblTitle.setOpaque(true);
		lblTitle.setBackground(new Color(200, 220, 255));
		lblTitle.setBounds(0, 0, 1024, 60);
		panel.add(lblTitle);

		String[] leftLabels = { "Điểm đi", "Điểm đến", "Ngày bay", "Giờ khởi hành", "Giờ hạ cánh", "Số ghế", "Hạng ghế",
				"Giới tính", "Trẻ em" };

		String[] rightLabels = { "CCCD", "Họ và tên", "Ngày sinh", "SĐT", "Giá vé", "Thuế", "Tổng tiền", "Ngày về" };

		boolean isKhuHoi = ngayVe != null && !ngayVe.isBlank() && !ngayVe.equals("Chưa có ngày về");

		this.leftFields = new JTextField[leftLabels.length];
		this.rightFields = new JTextField[rightLabels.length];

		int startY = 80, spacingY = 50, labelW = 130, fieldW = 220, labelH = 28;

		Font labelFont = new Font("Times New Roman", Font.PLAIN, 16);
		Font inputFont = new Font("Times New Roman", Font.PLAIN, 16);

		for (int i = 0; i < leftLabels.length; i++) {
			JLabel lbl = new JLabel(leftLabels[i]);
			lbl.setFont(labelFont);
			lbl.setBounds(60, startY + i * spacingY, labelW, labelH);
			panel.add(lbl);

			if (i == 7) {
				JRadioButton rbNam = new JRadioButton("Nam");
				JRadioButton rbNu = new JRadioButton("Nữ");
				rbNam.setFont(inputFont);
				rbNu.setFont(inputFont);
				rbNam.setBackground(panel.getBackground());
				rbNu.setBackground(panel.getBackground());
				rbNam.setBounds(190, startY + i * spacingY, 70, labelH);
				rbNu.setBounds(270, startY + i * spacingY, 70, labelH);
				panel.add(rbNam);
				panel.add(rbNu);

				ButtonGroup bg = new ButtonGroup();
				bg.add(rbNam);
				bg.add(rbNu);

				JTextField tfGender = new JTextField();
				tfGender.setVisible(false);
				panel.add(tfGender);
				leftFields[i] = tfGender;

				rbNam.addActionListener(e -> tfGender.setText("Nam"));
				rbNu.addActionListener(e -> tfGender.setText("Nữ"));
			} else if (i == 8) {
				JCheckBox cbTreEm = new JCheckBox("Dưới 12 tuổi");
				cbTreEm.setFont(inputFont);
				cbTreEm.setBackground(panel.getBackground());
				cbTreEm.setBounds(190, startY + i * spacingY, 200, labelH);
				panel.add(cbTreEm);

				JTextField tfTreEm = new JTextField("false");
				tfTreEm.setVisible(false);
				panel.add(tfTreEm);
				leftFields[i] = tfTreEm;

				cbTreEm.addActionListener(e -> {
					boolean isTreEm = cbTreEm.isSelected();
					tfTreEm.setText(String.valueOf(isTreEm));

					rightFields[0].setEnabled(!isTreEm);
					rightFields[1].setEnabled(true);
					rightFields[3].setEnabled(!isTreEm);

					if (isTreEm) {
						rightFields[0].setText("Trẻ em");
						rightFields[3].setText("Trẻ em");
					} else {
						rightFields[0].setText("");
						rightFields[3].setText("");
					}
				});
			} else {
				JTextField tf = new JTextField();
				tf.setFont(inputFont);
				tf.setEditable(false);
				tf.setBounds(190, startY + i * spacingY, fieldW, labelH);
				panel.add(tf);
				leftFields[i] = tf;
			}
		}

		DatePickerSettings settings = new DatePickerSettings();
		settings.setFormatForDatesCommonEra("dd/MM/yyyy");
		settings.setAllowEmptyDates(false);

		for (int i = 0; i < rightLabels.length; i++) {
			JLabel lbl = new JLabel(rightLabels[i]);
			lbl.setFont(labelFont);
			lbl.setBounds(520, startY + i * spacingY, labelW, labelH);
			panel.add(lbl);

			if (i == 2) {
				DatePicker datePicker = new DatePicker(settings);
				datePicker.setBounds(660, startY + i * spacingY, fieldW, labelH);
				panel.add(datePicker);

				JTextField tfNgaySinh = new JTextField();
				tfNgaySinh.setVisible(false);
				panel.add(tfNgaySinh);
				rightFields[i] = tfNgaySinh;

				datePicker.addDateChangeListener(e -> {
					if (e.getNewDate() != null) {
						tfNgaySinh.setText(e.getNewDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
					}
				});
			} else if (i == 7) {
				JTextField tfNgayVe = new JTextField(ngayVe != null ? ngayVe : "Chưa có");
				tfNgayVe.setFont(inputFont);
				tfNgayVe.setEditable(false);
				tfNgayVe.setBounds(660, startY + i * spacingY, fieldW, labelH);
				panel.add(tfNgayVe);
				rightFields[i] = tfNgayVe;

				lbl.setVisible(isKhuHoi);
				tfNgayVe.setVisible(isKhuHoi);
			} else {
				JTextField tf = new JTextField();
				tf.setFont(inputFont);
				tf.setEditable(i == 0 || i == 1 || i == 3);
				tf.setBounds(660, startY + i * spacingY, fieldW, labelH);
				panel.add(tf);
				rightFields[i] = tf;
			}
		}

		JButton btnChonGhe = new JButton("Chọn");
		btnChonGhe.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		leftFields[5].setBounds(190, startY + 5 * spacingY, 130, labelH);
		btnChonGhe.setBounds(330, startY + 5 * spacingY, 80, labelH);
		int gia = Integer.parseInt(giave.replaceAll("\\D", ""));
		final int giaGoc = gia;
		btnChonGhe.addActionListener(e -> showSeatSelectionDialog(leftFields[5], rightFields[5], leftFields[6],
				rightFields[4], rightFields[6], isKhuHoi, giaGoc));

		panel.add(btnChonGhe);

		JButton btnXacNhan = new JButton("Xác nhận");
		btnXacNhan.setFont(new Font("Times New Roman", Font.BOLD, 18));
		btnXacNhan.setBounds(660, 550, 150, 40);
		btnXacNhan.setBackground(new Color(0, 153, 255));
		btnXacNhan.setForeground(Color.WHITE);
		btnXacNhan.setFocusPainted(false);
		btnXacNhan.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
		btnXacNhan.setActionCommand("XAC_NHAN");
		btnXacNhan.addActionListener(new controller(this));
		panel.add(btnXacNhan);

		JButton btnDong = new JButton("Đóng");
		btnDong.setFont(new Font("Times New Roman", Font.BOLD, 18));
		btnDong.setBounds(830, 550, 120, 40);
		btnDong.setBackground(new Color(220, 53, 69));
		btnDong.setForeground(Color.WHITE);
		btnDong.setFocusPainted(false);
		btnDong.setBorder(BorderFactory.createLineBorder(new Color(200, 50, 60), 1));
		btnDong.addActionListener(e -> frame.dispose());
		panel.add(btnDong);

		leftFields[0].setText(diemDi);
		leftFields[1].setText(diemDen);
		leftFields[2].setText(ngayBay);
		leftFields[3].setText(gioKhoiHanh);
		leftFields[4].setText(gioHaCanh);
		leftFields[5].setText("");
		leftFields[6].setText("Thường");

		rightFields[0].setText("");
		rightFields[1].setText("");
		rightFields[3].setText("");
		rightFields[4].setText(giave);
		rightFields[5].setText("0 VND");

		rightFields[4].setText(formatCurrency(giaGoc));
		rightFields[6].setText(formatCurrency(isKhuHoi ? giaGoc * 2 : giaGoc));

		frame.setContentPane(panel);
		frame.setSize(1024, 650);
		frame.setResizable(false);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}

	private void showSeatSelectionDialog(JTextField seatField, JTextField thueField, JTextField hangGheField,
			JTextField giaVeField, JTextField tongTienField, boolean isKhuHoi, int giaGoc) {
		JDialog dialog = new JDialog();
		dialog.setTitle("Chọn ghế");
		dialog.setSize(360, 480);
		dialog.setResizable(false);
		dialog.getContentPane().setLayout(null);
		dialog.setLocationRelativeTo(null);
		dialog.setModal(true);

		JPanel panel = new JPanel(null);
		panel.setBackground(new Color(230, 230, 230));

		JLabel lblTitle = new JLabel("\uD83D\uDD22 Chọn ghế", JLabel.CENTER);
		lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitle.setOpaque(true);
		lblTitle.setBackground(new Color(0, 204, 204));
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setBounds(0, 0, 360, 50);
		panel.add(lblTitle);

		String[] cot = { "A", "B", "C", "D" };
		int yStart = 60;
		int buttonWidth = 60;
		int buttonHeight = 30;
		int spacingX = 10;
		int spacingY = 10;

		final String[] selectedSeat = { seatField.getText().isEmpty() ? null : seatField.getText() };
		final JButton[] selectedButton = { null };

		gheButtons.clear();

		for (int row = 0; row < 7; row++) {
			for (int col = 0; col < cot.length; col++) {
				String ghe = cot[col] + (row + 1);
				JButton btnGhe = new JButton(ghe);
				btnGhe.setBounds(30 + col * (buttonWidth + spacingX), yStart + row * (buttonHeight + spacingY),
						buttonWidth, buttonHeight);

				if (gheDaDat.contains(ghe)) {
					btnGhe.setEnabled(false);
					btnGhe.setBackground(Color.GRAY);
				} else {
					if (row < 2)
						btnGhe.setBackground(new Color(255, 215, 0));
					else
						btnGhe.setBackground(Color.WHITE);

					btnGhe.addActionListener(e -> {
						if (selectedButton[0] != null) {
							if (selectedSeat[0].matches("[A-D][1-2]"))
								selectedButton[0].setBackground(new Color(255, 215, 0));
							else
								selectedButton[0].setBackground(Color.WHITE);
						}
						selectedSeat[0] = ghe;
						selectedButton[0] = btnGhe;
						btnGhe.setBackground(new Color(135, 206, 250));
					});
				}

				gheButtons.put(ghe, btnGhe);
				panel.add(btnGhe);
			}
		}

		JButton btnxacnhanghe = new JButton("Xác nhận");
		btnxacnhanghe.setBounds(60, yStart + 7 * (buttonHeight + spacingY) + 10, 110, 35);
		btnxacnhanghe.addActionListener(e -> {
			if (selectedSeat[0] != null) {
				String gheMoi = selectedSeat[0];
				String gheCu = seatField.getText();

				if (!gheCu.isEmpty() && !gheCu.equals(gheMoi)) {
					JButton btnCu = gheButtons.get(gheCu);
					if (btnCu != null) {
						btnCu.setEnabled(true);
						if (gheCu.matches("[A-D][1-2]"))
							btnCu.setBackground(new Color(255, 215, 0));
						else
							btnCu.setBackground(Color.WHITE);
					}
				}

				seatField.setText(gheMoi);

				int thue = 0;
				if (gheMoi.matches("[A-D][1-2]")) {
					hangGheField.setText("Thương gia");
					thue = 2_000_000;
					thueField.setText("2,000,000 VND");
				} else {
					hangGheField.setText("Thường");
					thue = 500_000;
					thueField.setText("500,000 VND");
				}

				try {
					int giaVe = giaGoc;
					int thueTong = isKhuHoi ? thue * 2 : thue;
					int giaTong = isKhuHoi ? giaVe * 2 : giaVe;

					tongTienField.setText(formatCurrency(giaTong + thueTong));
					giaVeField.setText(formatCurrency(isKhuHoi ? giaGoc * 2 : giaGoc));
					thueField.setText(formatCurrency(thueTong));

				} catch (Exception ex) {
					JOptionPane.showMessageDialog(dialog, "Lỗi tính tiền. Vui lòng kiểm tra lại giá vé.");
				}

				dialog.dispose();
			} else {
				JOptionPane.showMessageDialog(dialog, "Vui lòng chọn ghế trước khi xác nhận.");
			}
		});
		panel.add(btnxacnhanghe);

		JButton btnThoat = new JButton("Thoát");
		btnThoat.setBounds(190, yStart + 7 * (buttonHeight + spacingY) + 10, 100, 35);
		btnThoat.addActionListener(e -> dialog.dispose());
		panel.add(btnThoat);

		dialog.setContentPane(panel);
		dialog.setResizable(false);
		dialog.setVisible(true);
	}

	private int parseCurrency(String s) {
		return Integer.parseInt(s.replace(",", "").replace(" VND", "").trim());
	}

	public void xacnhanve() {
		String cmnd = rightFields[0].getText().trim();
		String ten = rightFields[1].getText().trim();
		String ngaysinhStr = rightFields[2].getText().trim();
		String sdt = rightFields[3].getText().trim();
		String ghe = leftFields[5].getText().trim();
		String giaStr = rightFields[6].getText().trim();
		String gioiTinh = leftFields[7].getText().trim();
		String ngayBayStr = leftFields[2].getText().trim();
		String gioBayStr = leftFields[3].getText().trim();
		String gioHaCanhStr = leftFields[4].getText().trim();
		String diemDi = diemdi.getText().trim();
		String diemDen = diemden.getText().trim();
		LocalDate ngayVe = (rdbKhuHoi.isSelected() && datePickerVe.getDate() != null) ? datePickerVe.getDate() : null;
		String isTreEm = leftFields[8].getText().trim();

		if (ten.isEmpty() || ngaysinhStr.isEmpty() || ngayBayStr.isEmpty() || gioBayStr.isEmpty()
				|| gioHaCanhStr.isEmpty() || gioiTinh.isEmpty() || giaStr.isEmpty() || ghe.isEmpty() || diemDi.isEmpty()
				|| diemDen.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Vui lòng điền đầy đủ thông tin!", "Thiếu thông tin",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (!isTreEm.equals("true") && (cmnd.isEmpty() || sdt.isEmpty())) {
			JOptionPane.showMessageDialog(null, "Người lớn phải nhập CMND và SĐT!", "Thiếu thông tin",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (gheDaDat.contains(ghe)) {
			JOptionPane.showMessageDialog(null, "Ghế này đã được đặt!", "Lỗi", JOptionPane.ERROR_MESSAGE);
			return;
		}

		try {
			DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate ngaySinh = LocalDate.parse(ngaysinhStr, df);
			LocalDate ngayBay = LocalDate.parse(ngayBayStr, df);
			LocalTime gioBay = LocalTime.parse(gioBayStr);
			LocalTime gioHaCanh = LocalTime.parse(gioHaCanhStr);
			double giaTien = Double.parseDouble(giaStr.replace(" VND", "").replace(",", ""));

			if (danhsachdatveDAO.getInstance().daTonTaiCMND(cmnd)) {
				JOptionPane.showMessageDialog(null, "1 CCCD chỉ được đặt 1 vé!", "Trùng CMND",
						JOptionPane.ERROR_MESSAGE);
				return;
			}
			if (!isTreEm.equals("true")) {
				if (!cccdHopLe(cmnd)) {
					JOptionPane.showMessageDialog(null, "CCCD không hợp lệ! Phải gồm đúng 12 chữ số.", "Lỗi CCCD",
							JOptionPane.ERROR_MESSAGE);
					return;
				}

				if (!sdtHopLe(sdt)) {
					JOptionPane.showMessageDialog(null, "Số điện thoại không hợp lệ!", "Lỗi SĐT",
							JOptionPane.ERROR_MESSAGE);
					return;
				}
			}

			if (!tenHopLe(ten)) {
				JOptionPane.showMessageDialog(null, "Họ tên không hợp lệ! Không được chứa số hoặc ký tự đặc biệt.",
						"Lỗi Họ tên", JOptionPane.ERROR_MESSAGE);
				return;
			}

			danhsachdatve ve = new danhsachdatve(cmnd, ten, sdt, diemDi, diemDen, ngaySinh, gioiTinh, ngayBay, ngayVe,
					ghe, gioBay, gioHaCanh, giaTien);

			ve.setUserId(userId);
			int kq = danhsachdatveDAO.getInstance().them(ve);

			if (kq > 0) {
				System.out.println(">> Đã lưu vào SQL: " + cmnd);
			} else {
				JOptionPane.showMessageDialog(null, "Không thể lưu vé vào hệ thống!", "Lỗi", JOptionPane.ERROR_MESSAGE);
				return;
			}

			model.addRow(new Object[] { cmnd, ten, sdt, ngaysinhStr, gioiTinh, ngayBayStr, gioBayStr, giaStr });

			JOptionPane.showMessageDialog(null, "Đã xác nhận vé thành công!");

			gheDaDat.add(ghe);
			if (gheButtons.containsKey(ghe)) {
				JButton btn = gheButtons.get(ghe);
				btn.setEnabled(false);
				btn.setBackground(Color.GRAY);
			}

		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi xử lý vé: " + ex.getMessage(), "Lỗi",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	public void timchuyenbay() {
		String diemDiStr = diemdi.getText().trim();
		String diemDenStr = diemden.getText().trim();
		String ngayDiStr = "";
		String ngayVeStr = "Chưa có ngày về";

		boolean isMotChieu = rdbMotChieu.isSelected();
		boolean isKhuHoi = rdbKhuHoi.isSelected();

		LocalDate ngayDi = null;
		LocalDate ngayVe = null;

		if (datePicker != null && datePicker.getDate() != null) {
			ngayDi = datePicker.getDate();
			ngayDiStr = ngayDi.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		}

		if (isKhuHoi && datePickerVe != null && datePickerVe.getDate() != null) {
			ngayVe = datePickerVe.getDate();
			ngayVeStr = ngayVe.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		}

		if (diemDiStr.isEmpty() || diemDenStr.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Vui lòng nhập điểm đi và điểm đến!", "Thiếu thông tin",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (ngayDi == null) {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày đi!", "Thiếu thông tin",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (isKhuHoi) {
			if (ngayVe == null) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày về cho chuyến khứ hồi!", "Thiếu thông tin",
						JOptionPane.WARNING_MESSAGE);
				return;
			}

			if (ngayDi.isAfter(ngayVe)) {
				JOptionPane.showMessageDialog(this, "Ngày đi không được sau ngày về!", "Lỗi ngày",
						JOptionPane.ERROR_MESSAGE);
				return;
			}
		}

		giaodientimchuyenbay(diemDiStr, diemDenStr, ngayDiStr, ngayVeStr, ngayDi, ngayVe);
	}

	public void danhsachchuyenbay(String diemDi, String diemDen, LocalDate ngayDi, LocalDate ngayVe, JTable table) {
		try {
			List<ChuyenBay> ds;

			if (ngayVe != null) {
				ds = chuyenbayDAO.getInstance().selectByCondition(diemDi, diemDen, ngayDi, ngayVe);
			} else {
				ds = chuyenbayDAO.getInstance().selectByCondition(diemDi, diemDen, ngayDi, null);
			}

			DefaultTableModel model = (DefaultTableModel) table.getModel();
			model.setRowCount(0);

			for (ChuyenBay cb : ds) {
				model.addRow(new Object[] { cb.getMaChuyenBay(), cb.getHangBay(), cb.getDiemDi(), cb.getDiemDen(),
						cb.getGioKhoiHanh().toString(), cb.getGioHaCanh().toString(),
						cb.getNgayDi().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
						cb.getNgayVe() != null ? cb.getNgayVe().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "",
						String.format("%,.0f", cb.getGiaVe()) + " VND", "Chọn" });
			}
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi tải dữ liệu chuyến bay: " + e.getMessage());
		}
	}

	public void setActiveLabel(JLabel label) {
		if (selectedLabel != null) {
			selectedLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
			selectedLabel.setForeground(new Color(0, 153, 255));
		}

		selectedLabel = label;

		selectedLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		selectedLabel.setForeground(Color.RED);
	}

	public void buttonxoa() {
		int selectedRow = table.getSelectedRow();
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(null, "Vui lòng chọn dòng cần xóa!", "Chưa chọn dòng",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String cmnd = model.getValueAt(selectedRow, 0).toString();

		int confirm = JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn xóa dòng này?", "Xác nhận",
				JOptionPane.YES_NO_OPTION);
		if (confirm == JOptionPane.YES_OPTION) {
			int ketqua = danhsachdatveDAO.getInstance().xoa(cmnd);

			if (ketqua > 0) {
				model.removeRow(selectedRow);
				JOptionPane.showMessageDialog(null, "Đã xóa thành công khỏi cơ sở dữ liệu!");
			} else {
				JOptionPane.showMessageDialog(null, "Không thể xóa dữ liệu từ cơ sở dữ liệu!", "Lỗi",
						JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	public void buttoncapnhat() {
		int selectedRow = table.getSelectedRow();
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(null, "Vui lòng chọn dòng cần cập nhật!", "Chưa chọn dòng",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String cmnd = tfCMND.getText().trim();
		tfCMND.setEnabled(false);
		String ten = tfHoTen.getText().trim();
		String sdt = tfSDT.getText().trim();
		String gioiTinh = rbNam.isSelected() ? "Nam" : (rbNu.isSelected() ? "Nữ" : "");
		LocalDate ngaySinh = datePickerNgaySinh.getDate();

		if (cmnd.isEmpty() || ten.isEmpty() || sdt.isEmpty() || ngaySinh == null || gioiTinh.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Vui lòng nhập đầy đủ thông tin!", "Thiếu thông tin",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		try {
			danhsachdatve kh = new danhsachdatve(cmnd, ten, sdt, null, null, ngaySinh, gioiTinh, null, null, null, null,
					null, 0);

			int ketqua = danhsachdatveDAO.getInstance().capNhat(kh);

			if (ketqua > 0) {
				DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				model.setValueAt(cmnd, selectedRow, 0);
				model.setValueAt(ten, selectedRow, 1);
				model.setValueAt(sdt, selectedRow, 2);
				model.setValueAt(ngaySinh.format(df), selectedRow, 3);
				model.setValueAt(gioiTinh, selectedRow, 4);

				JOptionPane.showMessageDialog(null, "Đã cập nhật thông tin thành công!");
			} else {
				JOptionPane.showMessageDialog(null, "Cập nhật thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
			}

		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi khi cập nhật: " + ex.getMessage(), "Lỗi",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	public void buttontimkiem() {
		String cmndCanTim = tfSearchCMND.getText().trim();
		if (cmndCanTim.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Vui lòng nhập số CCCD cần tìm!", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		boolean timThay = false;

		for (int i = 0; i < model.getRowCount(); i++) {
			Object obj = model.getValueAt(i, 0);
			String cmndTrongBang = obj != null ? obj.toString() : "";
			if (cmndTrongBang.equalsIgnoreCase(cmndCanTim)) {
				tfCMND.setText(model.getValueAt(i, 0).toString());
				tfHoTen.setText(model.getValueAt(i, 1).toString());
				tfSDT.setText(model.getValueAt(i, 2).toString());

				String ngaySinhStr = model.getValueAt(i, 3).toString();
				try {
					LocalDate ngaySinh = LocalDate.parse(ngaySinhStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
					datePickerNgaySinh.setDate(ngaySinh);
				} catch (Exception ex) {
					datePickerNgaySinh.clear();
				}

				String gioiTinh = model.getValueAt(i, 4).toString();
				if (gioiTinh.equalsIgnoreCase("Nam")) {
					rbNam.setSelected(true);
				} else if (gioiTinh.equalsIgnoreCase("Nữ")) {
					rbNu.setSelected(true);
				}
				JOptionPane.showMessageDialog(null, "Đã tìm thấy hành khách!", "Tìm kiếm thành công",
						JOptionPane.INFORMATION_MESSAGE);

				table.setRowSelectionInterval(i, i);

				timThay = true;
				break;
			}
		}

		if (!timThay) {
			JOptionPane.showMessageDialog(null, "Không tìm thấy hành khách với CCCD: " + cmndCanTim, "Không tìm thấy",
					JOptionPane.INFORMATION_MESSAGE);
		}
	}

	public void buttonchitiet() {
		int selectedRow = table.getSelectedRow();
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(null, "Vui lòng chọn dòng cần xem chi tiết!", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String cmnd = model.getValueAt(selectedRow, 0).toString();

		danhsachdatve kh = danhsachdatveDAO.getInstance().selectByID(cmnd);
		if (kh == null) {
			JOptionPane.showMessageDialog(null, "Không tìm thấy thông tin chi tiết cho CMND: " + cmnd, "Lỗi",
					JOptionPane.ERROR_MESSAGE);
			return;
		}

		DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		String hoten = kh.getHoTen();
		String sdt = kh.getSdt();
		String diemdi = kh.getDiemDi();
		String diemden = kh.getDiemDen();
		String ngaysinh = kh.getNgaySinh().format(df);
		String gioitinh = kh.getGioiTinh();
		String ngaybay = kh.getNgayBay().format(df);
		String ngayve = kh.getNgayVe() != null ? kh.getNgayVe().format(df) : "";
		String soghe = kh.getSoGhe();
		String giobay = kh.getGioBay().toString();
		String giohacanh = kh.getGioHaCanh().toString();
		String giave = String.format("%,.0f VND", kh.getGiaTien());

		JFrame detailFrame = new JFrame("Chi tiết hành khách");
		detailFrame.setIconImage(new ImageIcon(getClass().getResource("/View/maybay.png")).getImage());
		detailFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(null);
		panel.setBackground(new Color(245, 245, 245));

		JLabel title = new JLabel("THÔNG TIN CHI TIẾT", JLabel.CENTER);
		title.setBounds(0, 0, 600, 50);
		setIconImage(new ImageIcon(getClass().getResource("/View/maybay.png")).getImage());
		title.setFont(new Font("Times New Roman", Font.BOLD, 24));
		title.setOpaque(true);
		title.setBackground(new Color(0, 153, 204));
		title.setForeground(Color.WHITE);
		panel.add(title);

		int startY = 70;
		int spacingY = 42;
		int labelX = 60, labelWidth = 130, fieldWidth = 280;

		String[] labels = { "CCCD", "Họ và tên", "SĐT", "Điểm đi", "Điểm đến", "Ngày sinh", "Giới tính", "Ngày bay",
				"Ngày về", "Số ghế", "Giờ bay", "Giờ hạ cánh", "Giá vé" };

		String[] values = { cmnd, hoten, sdt, diemdi, diemden, ngaysinh, gioitinh, ngaybay, ngayve, soghe, giobay,
				giohacanh, giave };

		for (int i = 0; i < labels.length; i++) {
			JLabel lbl = new JLabel(labels[i] + ":");
			lbl.setFont(new Font("Times New Roman", Font.PLAIN, 17));
			lbl.setBounds(labelX, startY + i * spacingY, labelWidth, 30);
			panel.add(lbl);

			JTextField tf = new JTextField(values[i]);
			tf.setFont(new Font("Times New Roman", Font.PLAIN, 17));
			tf.setBounds(labelX + labelWidth + 10, startY + i * spacingY, fieldWidth, 30);
			tf.setEditable(false);
			panel.add(tf);
		}

		JButton btnDong = new JButton("ĐÓNG");
		btnDong.setFont(new Font("Times New Roman", Font.BOLD, 17));
		btnDong.setBounds(labelX + 120, startY + labels.length * spacingY + 10, 140, 35);
		btnDong.addActionListener(e -> detailFrame.dispose());
		panel.add(btnDong);

		detailFrame.setContentPane(panel);
		detailFrame.setSize(560, 750);
		detailFrame.setLocationRelativeTo(null);
		detailFrame.setVisible(true);
	}

	public void buttonthanhtoan() {
		int selectedRow = table.getSelectedRow();
		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(null, "Vui lòng chọn vé để thanh toán!", "Chưa chọn vé",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		JFrame payFrame = new JFrame("Thanh toán vé máy bay");
		payFrame.setIconImage(new ImageIcon(getClass().getResource("/View/maybay.png")).getImage());
		payFrame.setSize(500, 550);
		payFrame.getContentPane().setLayout(null);
		payFrame.setLocationRelativeTo(null);

		JLabel lblQR = new JLabel("Vui lòng quét mã QR để thanh toán!", JLabel.CENTER);
		lblQR.setBounds(50, 20, 400, 30);
		lblQR.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblQR.setForeground(new Color(0, 102, 204));
		payFrame.getContentPane().add(lblQR);

		String maDonHang = "ORD" + System.currentTimeMillis();
		String userId = model.getValueAt(selectedRow, 0).toString();

		String rawGia = model.getValueAt(selectedRow, 7).toString();
		String soTien = rawGia.replaceAll("[^0-9]", "");

		try {
			String ip = "192.168.31.237";
			String link = "http://" + ip + "/fakebank/pay.html?orderId=" + URLEncoder.encode(maDonHang, "UTF-8")
					+ "&amount=" + URLEncoder.encode(soTien, "UTF-8") + "&userId=" + URLEncoder.encode(userId, "UTF-8");

			BitMatrix matrix = new QRCodeWriter().encode(link, BarcodeFormat.QR_CODE, 250, 250);
			BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(matrix);

			JLabel qrLabel = new JLabel(new ImageIcon(qrImage));
			qrLabel.setBounds(125, 60, 250, 250);
			payFrame.getContentPane().add(qrLabel);
		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi tạo mã QR!");
			return;
		}

		JLabel lblEmail = new JLabel("Gửi xác nhận tới Gmail:");
		lblEmail.setFont(new Font("Times New Roman", Font.PLAIN, 17));
		lblEmail.setBounds(100, 340, 300, 25);
		payFrame.getContentPane().add(lblEmail);

		JTextField tfEmail = new JTextField();
		tfEmail.setFont(new Font("Times New Roman", Font.PLAIN, 17));
		tfEmail.setBounds(100, 370, 300, 30);
		tfEmail.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
		payFrame.getContentPane().add(tfEmail);

		JButton btnXacNhan = new JButton(" Thanh toán");
		btnXacNhan.setFont(new Font("Times New Roman", Font.BOLD, 18));
		btnXacNhan.setBackground(new Color(0, 153, 255));
		btnXacNhan.setForeground(Color.WHITE);
		btnXacNhan.setFocusPainted(false);
		btnXacNhan.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 1));
		btnXacNhan.setBounds(150, 420, 200, 40);

		btnXacNhan.addActionListener(e -> {
			String email = tfEmail.getText().trim();
			if (email.isEmpty()) {
				JOptionPane.showMessageDialog(payFrame, "Vui lòng nhập Gmail người nhận!");
				return;
			}

			try {
				String checkUrl = "http://192.168.31.237/fakebank/paid_orders.txt";
				String response = new Scanner(new URL(checkUrl).openStream(), "UTF-8").useDelimiter("\\A").next();

				if (!response.contains(maDonHang)) {
					JOptionPane.showMessageDialog(payFrame,
							"Đơn hàng chưa được thanh toán! Vui lòng quét QR và thanh toán trước.");
					return;
				}

				try (FileWriter fw = new FileWriter("vesaved.txt", true)) {
					fw.write(maDonHang + "\n");
				}

				File qrFile = null;
				try {
					BitMatrix matrix = new QRCodeWriter().encode("Mã vé: " + maDonHang, BarcodeFormat.QR_CODE, 250,
							250);
					BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(matrix);
					qrFile = new File("qr_" + maDonHang + ".png");
					ImageIO.write(qrImage, "png", qrFile);
				} catch (Exception ex) {
					ex.printStackTrace();
				}
				String cmnd = model.getValueAt(selectedRow, 0).toString();
				danhsachdatve veDat = danhsachdatveDAO.getInstance().selectByID(cmnd);

				String subject = "[ViVuBay] Xác nhận thanh toán vé máy bay";
				String body = "Xin chào,\n\nCảm ơn bạn đã đặt vé máy bay với ViVuBay!\n\nThông tin thanh toán:\n"
						+ "- CMND: " + model.getValueAt(selectedRow, 0).toString() + "\n" + "- Họ tên: "
						+ model.getValueAt(selectedRow, 1).toString() + "\n" + "- SĐT: "
						+ model.getValueAt(selectedRow, 2).toString() + "\n" + "- Ngày sinh: "
						+ model.getValueAt(selectedRow, 3).toString() + "\n" + "- Giới tính: "
						+ model.getValueAt(selectedRow, 4).toString() + "\n" + "- Ngày bay: "
						+ model.getValueAt(selectedRow, 5).toString() + "\n" + "- Giờ bay: "
						+ model.getValueAt(selectedRow, 6).toString() + "\n- Số ghế: " + veDat.getSoGhe() + "\n"
						+ "- Giá vé: " + model.getValueAt(selectedRow, 7).toString() + " VNĐ\n" + "- Mã vé: "
						+ maDonHang + "\n\n" + "📎 Mã QR vé được đính kèm trong email này.\n\n"
						+ "Trân trọng,\nĐội ngũ ViVuBay.";
				if (qrFile != null && qrFile.exists()) {
					util.Email.sendEmailWithAttachment(email, subject, body, qrFile);
					qrFile.delete();
				}
				if (leftFields != null && rightFields != null && diemdi != null && diemden != null) {
					lichsudatve();
				} else {
					try {

						veDat = danhsachdatveDAO.getInstance().selectByID(cmnd);

						if (veDat == null) {
							JOptionPane.showMessageDialog(null, "Không tìm thấy vé trong cơ sở dữ liệu!", "Lỗi",
									JOptionPane.ERROR_MESSAGE);
							return;
						}

						LichSuDatVe ve = new LichSuDatVe(veDat.getCmnd(), veDat.getHoTen(), veDat.getSdt(),
								veDat.getNgaySinh(), veDat.getGioiTinh(), veDat.getDiemDi(), veDat.getDiemDen(),
								veDat.getNgayBay(), veDat.getNgayVe(), veDat.getGioBay().toString(),
								veDat.getGioHaCanh().toString(), veDat.getSoGhe(), veDat.getGiaTien(), LocalDate.now(), 
																														
								this.userId);

						int kq = lichsudatveDAO.getInstance().them(ve);
						if (kq <= 0) {
							JOptionPane.showMessageDialog(null, "Không thể lưu lịch sử vé!");
						}

					} catch (Exception exx) {
						exx.printStackTrace();
						JOptionPane.showMessageDialog(null, "Lỗi khi lưu lịch sử vé từ dữ liệu SQL!");
					}
				}
				int ketquaXoa = danhsachdatveDAO.getInstance().xoa(cmnd);

				if (ketquaXoa > 0) {
					model.removeRow(selectedRow);
					hienthilichsudatve();
					JOptionPane.showMessageDialog(payFrame, "Thanh toán và gửi gmail thành công. Vui lòng kiểm tra!");

					Component[] components = panel_2.getComponents();
					for (Component comp : components) {
						if (comp instanceof JPanel panel && "LichSuDatVe".equals(panel.getName())) {
							panel_2.remove(panel);
							break;
						}
					}
					JPanel newLichSu = hienthilichsudatve();
					newLichSu.setName("LichSuDatVe");
					panel_2.add(newLichSu, "LichSuDatVe");
					panel_2.revalidate();
					panel_2.repaint();

				} else {
					JOptionPane.showMessageDialog(payFrame, "Không thể xoá vé trong cơ sở dữ liệu!", "Lỗi",
							JOptionPane.ERROR_MESSAGE);
				}

				payFrame.dispose();

			} catch (Exception ex) {
				ex.printStackTrace();
				JOptionPane.showMessageDialog(payFrame, "Kiểm tra thanh toán thất bại hoặc không kết nối được!");
			}
		});

		payFrame.getContentPane().add(btnXacNhan);
		payFrame.setVisible(true);
	}

	public void setCurrentUserId(int userId) {
		this.userId = userId;
	}

	public void hienthidanhsachdatve() {
		model.setRowCount(0);

		DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		if (userId == 0) {
			JOptionPane.showMessageDialog(null, "Không xác định được người dùng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
			return;
		}

		List<danhsachdatve> danhSach = danhsachdatveDAO.getInstance().selectByUserId(userId);

		for (danhsachdatve ve : danhSach) {
			model.addRow(new Object[] { ve.getCmnd(), ve.getHoTen(), ve.getSdt(),
					ve.getNgaySinh() != null ? ve.getNgaySinh().format(df) : "", ve.getGioiTinh(),
					ve.getNgayBay() != null ? ve.getNgayBay().format(df) : "",
					ve.getGioBay() != null ? ve.getGioBay().toString() : "",
					String.format("%,.0f VND", ve.getGiaTien()) });
		}
	}

	public boolean cccdHopLe(String cccd) {
		return cccd != null && cccd.matches("^\\d{12}$");
	}

	public boolean sdtHopLe(String sdt) {
		return sdt != null && sdt.matches("^(0|\\+84)[3|5|7|8|9]\\d{8}$");
	}

	public boolean tenHopLe(String ten) {
		return ten != null && ten.matches("^[a-zA-ZÀ-Ỷà-ỹĂăÂâÊêÔôƠơƯưĐđ\\s]+$");
	}

	private String formatCurrency(int value) {
		return String.format("%,d VND", value);
	}

}