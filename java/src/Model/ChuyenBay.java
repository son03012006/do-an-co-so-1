package Model;

import java.time.LocalDate;
import java.time.LocalTime;

public class ChuyenBay {
	private String maChuyenBay;
	private String hangBay;
	private String diemDi;
	private String diemDen;
	private LocalTime gioKhoiHanh;
	private LocalTime gioHaCanh;
	private LocalDate ngayDi;
	private LocalDate ngayVe;
	private double giaVe;

	public ChuyenBay(String maChuyenBay, String hangBay, String diemDi, String diemDen, LocalTime gioKhoiHanh,
			LocalTime gioHaCanh, LocalDate ngayDi, LocalDate ngayVe, double giaVe) {
		this.maChuyenBay = maChuyenBay;
		this.hangBay = hangBay;
		this.diemDi = diemDi;
		this.diemDen = diemDen;
		this.gioKhoiHanh = gioKhoiHanh;
		this.gioHaCanh = gioHaCanh;
		this.ngayDi = ngayDi;
		this.ngayVe = ngayVe;
		this.giaVe = giaVe;
	}

	public String getMaChuyenBay() {
		return maChuyenBay;
	}

	public void setMaChuyenBay(String maChuyenBay) {
		this.maChuyenBay = maChuyenBay;
	}

	public String getHangBay() {
		return hangBay;
	}

	public void setHangBay(String hangBay) {
		this.hangBay = hangBay;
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

	public LocalTime getGioKhoiHanh() {
		return gioKhoiHanh;
	}

	public void setGioKhoiHanh(LocalTime gioKhoiHanh) {
		this.gioKhoiHanh = gioKhoiHanh;
	}

	public LocalTime getGioHaCanh() {
		return gioHaCanh;
	}

	public void setGioHaCanh(LocalTime gioHaCanh) {
		this.gioHaCanh = gioHaCanh;
	}

	public LocalDate getNgayDi() {
		return ngayDi;
	}

	public void setNgayDi(LocalDate ngayDi) {
		this.ngayDi = ngayDi;
	}

	public LocalDate getNgayVe() {
		return ngayVe;
	}

	public void setNgayVe(LocalDate ngayVe) {
		this.ngayVe = ngayVe;
	}

	public double getGiaVe() {
		return giaVe;
	}

	public void setGiaVe(double giaVe) {
		this.giaVe = giaVe;
	}
}
