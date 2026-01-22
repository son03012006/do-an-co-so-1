package Model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LichSuDatVe {
	private String cmnd;
	private String hoTen;
	private String sdt;
	private LocalDate ngaySinh;
	private String gioiTinh;
	private String diemDi;
	private String diemDen;
	private LocalDate ngayBay;
	private LocalDate ngayVe;
	private String gioBay;
	private String gioHaCanh;
	private String soGhe;
	private double giaVe;
	private LocalDate ngayDat;
	private int userId;

	public LichSuDatVe(String cmnd, String hoTen, String sdt, LocalDate ngaySinh, String gioiTinh, String diemDi,
			String diemDen, LocalDate ngayBay, LocalDate ngayVe, String gioBay, String gioHaCanh, String soGhe,
			double giaVe, LocalDate ngayDat, int userId) {
		this.cmnd = cmnd;
		this.hoTen = hoTen;
		this.sdt = sdt;
		this.ngaySinh = ngaySinh;
		this.gioiTinh = gioiTinh;
		this.diemDi = diemDi;
		this.diemDen = diemDen;
		this.ngayBay = ngayBay;
		this.ngayVe = ngayVe;
		this.gioBay = gioBay;
		this.gioHaCanh = gioHaCanh;
		this.soGhe = soGhe;
		this.giaVe = giaVe;
		this.ngayDat = ngayDat;
		this.userId = userId;
	}

	public String getCmnd() {
		return cmnd;
	}

	public void setCmnd(String cmnd) {
		this.cmnd = cmnd;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getSdt() {
		return sdt;
	}

	public void setSdt(String sdt) {
		this.sdt = sdt;
	}

	public LocalDate getNgaySinh() {
		return ngaySinh;
	}

	public void setNgaySinh(LocalDate ngaySinh) {
		this.ngaySinh = ngaySinh;
	}

	public String getGioiTinh() {
		return gioiTinh;
	}

	public void setGioiTinh(String gioiTinh) {
		this.gioiTinh = gioiTinh;
	}

	public String getDiemDi() {
		return diemDi;
	}

	public void setDiemDi(String diemDi) {
		this.diemDi = diemDi;
	}

	public String getDiemDen() {
		return diemDen;
	}

	public void setDiemDen(String diemDen) {
		this.diemDen = diemDen;
	}

	public LocalDate getNgayBay() {
		return ngayBay;
	}

	public void setNgayBay(LocalDate ngayBay) {
		this.ngayBay = ngayBay;
	}

	public LocalDate getNgayVe() {
		return ngayVe;
	}

	public void setNgayVe(LocalDate ngayVe) {
		this.ngayVe = ngayVe;
	}

	public String getGioBay() {
		return gioBay;
	}

	public void setGioBay(String gioBay) {
		this.gioBay = gioBay;
	}

	public String getGioHaCanh() {
		return gioHaCanh;
	}

	public void setGioHaCanh(String gioHaCanh) {
		this.gioHaCanh = gioHaCanh;
	}

	public String getSoGhe() {
		return soGhe;
	}

	public void setSoGhe(String soGhe) {
		this.soGhe = soGhe;
	}

	public double getGiaVe() {
		return giaVe;
	}

	public void setGiaVe(double giaVe) {
		this.giaVe = giaVe;
	}

	public LocalDate getNgayDat() {
		return ngayDat;
	}

	public void setNgayDat(LocalDate ngayDat) {
		this.ngayDat = ngayDat;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public Object[] toObjectArray() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		String ngayVeFormatted = (ngayVe == null) ? "Chưa có" : ngayVe.format(formatter);

		return new Object[] { cmnd, hoTen, sdt, ngaySinh.format(formatter), gioiTinh, diemDi, diemDen,
				ngayBay.format(formatter), ngayVeFormatted, gioBay, gioHaCanh, soGhe, String.format("%,.0f VND", giaVe),
				ngayDat.format(formatter) };
	}

}