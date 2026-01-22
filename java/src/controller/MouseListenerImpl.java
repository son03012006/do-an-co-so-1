package controller;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import View.DACS1;

public class MouseListenerImpl implements MouseListener {

	private DACS1 dacs1;

	public MouseListenerImpl(DACS1 dacs1) {
		this.dacs1 = dacs1;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		Object src = e.getSource();

		if (src == dacs1.getLblTrangChu()) {
			dacs1.showPanel("TrangChu");
			dacs1.setActiveLabel(dacs1.getLblTrangChu());

		} else if (src == dacs1.getLblVeMayBay()) {
			dacs1.showPanel("ChuyenBay");
			dacs1.setActiveLabel(dacs1.getLblVeMayBay());

		} else if (src == dacs1.getLblDanhSachDatVe()) {
			dacs1.showPanel("DanhSachDatVe");
			dacs1.setActiveLabel(dacs1.getLblDanhSachDatVe());

		} else if (src == dacs1.getHuongDandatve()) {
			dacs1.showPanel("LichSuDatVe");
			dacs1.setActiveLabel(dacs1.getHuongDandatve());

		} else if (src instanceof javax.swing.JLabel label && label.getText().contains("Hướng dẫn")) {
			dacs1.showPanel("HuongDan");
			dacs1.setActiveLabel(label);
		}
	}

	@Override
	public void mousePressed(MouseEvent e) {
	}

	@Override
	public void mouseReleased(MouseEvent e) {
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
	}
}
