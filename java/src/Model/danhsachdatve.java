package Model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class danhsachdatve {
	private String cmnd;
	private String hoTen;
	private String sdt;
	private String diemDi;
	private String diemDen;
	private LocalDate ngaySinh;
	private String gioiTinh;
	private LocalDate ngayBay;
	private LocalDate ngayVe;
	private String soGhe;
	private LocalTime gioBay;
	private LocalTime gioHaCanh;
	private double giaTien;
	private int userId;

	public danhsachdatve(String cmnd, String hoTen, String sdt, String diemDi, String diemDen, LocalDate ngaySinh,
			String gioiTinh, LocalDate ngayBay, LocalDate ngayVe, String soGhe, LocalTime gioBay, LocalTime gioHaCanh,
			double giaTien) {
		this.cmnd = cmnd;
		this.hoTen = hoTen;
		this.sdt = sdt;
		this.diemDi = diemDi;
		this.diemDen = diemDen;
		this.ngaySinh = ngaySinh;
		this.gioiTinh = gioiTinh;
		this.ngayBay = ngayBay;
		this.ngayVe = ngayVe;
		this.soGhe = soGhe;
		this.gioBay = gioBay;
		this.gioHaCanh = gioHaCanh;
		this.giaTien = giaTien;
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

	public String getSoGhe() {
		return soGhe;
	}

	public void setSoGhe(String soGhe) {
		this.soGhe = soGhe;
	}

	public LocalTime getGioBay() {
		return gioBay;
	}

	public void setGioBay(LocalTime gioBay) {
		this.gioBay = gioBay;
	}

	public LocalTime getGioHaCanh() {
		return gioHaCanh;
	}

	public void setGioHaCanh(LocalTime gioHaCanh) {
		this.gioHaCanh = gioHaCanh;
	}

	public double getGiaTien() {
		return giaTien;
	}

	public void setGiaTien(double giaTien) {
		this.giaTien = giaTien;
	}

	public Object[] toObjectArray() {
		DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		return new Object[] { cmnd, hoTen, sdt, ngaySinh != null ? ngaySinh.format(df) : "", gioiTinh,
				ngayBay != null ? ngayBay.format(df) : "", gioBay != null ? gioBay.toString() : "",
				String.format("%,.0f VND", giaTien) };
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}
}
