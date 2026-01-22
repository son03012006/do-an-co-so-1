package Login;

import javax.swing.*;
import java.awt.*;

public class RoundedButton extends JButton {
	private int radius;

	public RoundedButton(String text, int radius) {
		super(text);
		this.radius = radius;
		setOpaque(false);
		setFocusPainted(false);
		setContentAreaFilled(false);
		setBorderPainted(false);
		setForeground(Color.WHITE);
		setFont(new Font("Times New Roman", Font.BOLD, 16));
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setColor(getBackground());
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
		super.paintComponent(g);
		g2.dispose();
	}

	@Override
	public void paint(Graphics g) {
		super.paint(g);
	}

	@Override
	protected void paintBorder(Graphics g) {
	}
}
