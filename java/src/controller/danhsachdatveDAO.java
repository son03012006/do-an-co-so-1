package controller;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import Main.sql;
import Model.danhsachdatve;

public class danhsachdatveDAO implements DAOInterface<danhsachdatve> {

	public static danhsachdatveDAO getInstance() {
		return new danhsachdatveDAO();
	}

	@Override
	public int them(danhsachdatve t) {
		int ketqua = 0;
		Connection con = sql.getConnection();

		String query = "INSERT INTO danhsachdatve " + "(CMND, HoTen, SDT, DiemDi, DiemDen, NgaySinh, GioiTinh, "
				+ "NgayBay, NgayVe, SoGhe, GioBay, GioHaCanh, GiaTien, user_id) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, t.getCmnd());
			ps.setString(2, t.getHoTen());
			ps.setString(3, t.getSdt());
			ps.setString(4, t.getDiemDi());
			ps.setString(5, t.getDiemDen());
			ps.setDate(6, t.getNgaySinh() != null ? Date.valueOf(t.getNgaySinh()) : null);
			ps.setString(7, t.getGioiTinh());
			ps.setDate(8, t.getNgayBay() != null ? Date.valueOf(t.getNgayBay()) : null);
			ps.setDate(9, t.getNgayVe() != null ? Date.valueOf(t.getNgayVe()) : null);
			ps.setString(10, t.getSoGhe());
			ps.setTime(11, t.getGioBay() != null ? Time.valueOf(t.getGioBay()) : null);
			ps.setTime(12, t.getGioHaCanh() != null ? Time.valueOf(t.getGioHaCanh()) : null);
			ps.setDouble(13, t.getGiaTien());
			ps.setInt(14, t.getUserId()); 

			ketqua = ps.executeUpdate();

			ps.close();
			con.close();
			System.out.println(">> Đã thêm khách hàng: " + t.getCmnd());

		} catch (Exception e) {
			e.printStackTrace();
		}

		return ketqua;
	}

	@Override
	public int capNhat(danhsachdatve t) {
		int ketqua = 0;
		Connection con = sql.getConnection();

		String query = "UPDATE danhsachdatve SET HoTen = ?, SDT = ?, NgaySinh = ?, GioiTinh = ? WHERE CMND = ?";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, t.getHoTen());
			ps.setString(2, t.getSdt());
			ps.setDate(3, Date.valueOf(t.getNgaySinh()));
			ps.setString(4, t.getGioiTinh());
			ps.setString(5, t.getCmnd());

			ketqua = ps.executeUpdate();

			ps.close();
			con.close();

			System.out.println(">> Đã cập nhật thông tin cơ bản: " + t.getCmnd());
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ketqua;
	}

	@Override
	public int xoa(String id) {
		int ketqua = 0;
		Connection con = sql.getConnection();
		String query = "DELETE FROM danhsachdatve WHERE CMND=?";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, id);
			ketqua = ps.executeUpdate();
			ps.close();
			con.close();
			System.out.println(">> Đã xóa: " + id);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ketqua;
	}

	@Override
	public danhsachdatve selectByID(String id) {
		danhsachdatve ve = null;
		Connection con = sql.getConnection();
		String query = "SELECT * FROM danhsachdatve WHERE CMND = ?";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				Date sqlNgayVe = rs.getDate("NgayVe");
				LocalDate ngayVe = (sqlNgayVe != null) ? sqlNgayVe.toLocalDate() : null;

				ve = new danhsachdatve(rs.getString("CMND"), rs.getString("HoTen"), rs.getString("SDT"),
						rs.getString("DiemDi"), rs.getString("DiemDen"), rs.getDate("NgaySinh").toLocalDate(),
						rs.getString("GioiTinh"), rs.getDate("NgayBay").toLocalDate(), ngayVe, rs.getString("SoGhe"),
						rs.getTime("GioBay").toLocalTime(), rs.getTime("GioHaCanh").toLocalTime(),
						rs.getDouble("GiaTien"));
			}

			rs.close();
			ps.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ve;
	}

	@Override
	public List<danhsachdatve> selectByCondition(String diemDi, String diemDen) {
		System.out.println("⚠Bảng danhsachdatve không có diemDi/diemDen.");
		return new ArrayList<>();
	}

	@Override
	public List<danhsachdatve> selectAll() {
		List<danhsachdatve> ds = new ArrayList<>();
		Connection con = sql.getConnection();

		String query = "SELECT * FROM danhsachdatve";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Date sqlNgayVe = rs.getDate("NgayVe");
				LocalDate ngayVe = (sqlNgayVe != null) ? sqlNgayVe.toLocalDate() : null;
				danhsachdatve ve = new danhsachdatve(rs.getString("CMND"), rs.getString("HoTen"), rs.getString("SDT"),
						rs.getString("DiemDi"), rs.getString("DiemDen"), rs.getDate("NgaySinh").toLocalDate(),
						rs.getString("GioiTinh"), rs.getDate("NgayBay").toLocalDate(), ngayVe, rs.getString("SoGhe"),
						rs.getTime("GioBay").toLocalTime(), rs.getTime("GioHaCanh").toLocalTime(),
						rs.getDouble("GiaTien"));
				ds.add(ve);
			}

			rs.close();
			ps.close();
			con.close();
			System.out.println(">> Đã load toàn bộ danh sách đặt vé.");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ds;
	}

	public boolean daTonTaiCMND(String cmnd) {
		boolean tonTai = false;
		Connection con = sql.getConnection();
		String query = "SELECT 1 FROM danhsachdatve WHERE CMND = ?";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, cmnd);
			ResultSet rs = ps.executeQuery();
			tonTai = rs.next(); 

			rs.close();
			ps.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return tonTai;
	}

	@Override
	public List<danhsachdatve> selectByCondition(String diemDi, String diemDen, LocalDate ngayDi, LocalDate ngayVe) {
		throw new UnsupportedOperationException("Unimplemented method 'selectByCondition'");
	}

	public List<danhsachdatve> selectByUserId(int userId) {
		List<danhsachdatve> ds = new ArrayList<>();
		Connection con = sql.getConnection();
		String query = "SELECT * FROM danhsachdatve WHERE user_id = ?";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, userId);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Date sqlNgayVe = rs.getDate("NgayVe");
				LocalDate ngayVe = (sqlNgayVe != null) ? sqlNgayVe.toLocalDate() : null;

				danhsachdatve ve = new danhsachdatve(rs.getString("CMND"), rs.getString("HoTen"), rs.getString("SDT"),
						rs.getString("DiemDi"), rs.getString("DiemDen"), rs.getDate("NgaySinh").toLocalDate(),
						rs.getString("GioiTinh"), rs.getDate("NgayBay").toLocalDate(), ngayVe, rs.getString("SoGhe"),
						rs.getTime("GioBay").toLocalTime(), rs.getTime("GioHaCanh").toLocalTime(),
						rs.getDouble("GiaTien"));
				ve.setUserId(userId);
				ds.add(ve);
			}

			rs.close();
			ps.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ds;
	}

}
