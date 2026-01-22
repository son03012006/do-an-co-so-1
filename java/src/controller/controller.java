package controller;

import View.DACS1;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

public class controller implements ActionListener {
	private DACS1 DACS1;

	public controller(View.DACS1 dACS1) {
		DACS1 = dACS1;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String str = e.getActionCommand();
		if (str.equals("TIMCHUYENBAY"))
			this.DACS1.timchuyenbay();
		else if (str.equals("XAC_NHAN")) {
			this.DACS1.xacnhanve();
		} else if (str.equals("XOA")) {
			this.DACS1.buttonxoa();
		} else if (str.equals("CAPNHAT")) {
			this.DACS1.buttoncapnhat();
		} else if (str.equals("TIMKIEM")) {
			this.DACS1.buttontimkiem();
		} else if (str.equals("CHITIET")) {
			this.DACS1.buttonchitiet();
		} else if (str.equals("THANHTOAN")) {
			this.DACS1.buttonthanhtoan();
		}

	}
}
