package controller;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import Main.sql;
import Model.ChuyenBay;
import Model.LichSuDatVe;

public class lichsudatveDAO implements DAOInterface<LichSuDatVe> {
	public static lichsudatveDAO getInstance() {
		return new lichsudatveDAO();
	}

	@Override
	public int them(LichSuDatVe t) {
		int ketqua = 0;
		Connection con = sql.getConnection();

		String query = "INSERT INTO lichsudatve (cmnd, hoten, sdt, ngaysinh, gioitinh, diemdi, diemden, ngaybay, ngayve, giobay, giohacanh, soghe, giave, ngaydat, user_id) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, t.getCmnd());
			ps.setString(2, t.getHoTen());
			ps.setString(3, t.getSdt());
			ps.setDate(4, Date.valueOf(t.getNgaySinh()));
			ps.setString(5, t.getGioiTinh());
			ps.setString(6, t.getDiemDi());
			ps.setString(7, t.getDiemDen());
			ps.setDate(8, Date.valueOf(t.getNgayBay()));

			if (t.getNgayVe() == null) {
				ps.setNull(9, java.sql.Types.DATE);
			} else {
				ps.setDate(9, Date.valueOf(t.getNgayVe()));
			}

			ps.setString(10, t.getGioBay());
			ps.setString(11, t.getGioHaCanh());
			ps.setString(12, t.getSoGhe());
			ps.setDouble(13, t.getGiaVe());
			ps.setDate(14, Date.valueOf(t.getNgayDat()));
			ps.setInt(15, t.getUserId());
			ketqua = ps.executeUpdate();

			ps.close();
			con.close();
			System.out.println(">> Đã thêm lịch sử đặt vé: " + t.getCmnd());

		} catch (Exception e) {
			e.printStackTrace();
		}

		return ketqua;
	}

	@Override
	public int capNhat(LichSuDatVe t) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'capNhat'");
	}

	@Override
	public int xoa(String id) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'xoa'");
	}

	@Override
	public List<LichSuDatVe> selectAll() {
		List<LichSuDatVe> ds = new ArrayList<>();
		Connection con = sql.getConnection();

		String query = "SELECT * FROM lichsudatve";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				LichSuDatVe ve = new LichSuDatVe(rs.getString("cmnd"), rs.getString("hoten"), rs.getString("sdt"),
						rs.getDate("ngaysinh").toLocalDate(), rs.getString("gioitinh"), rs.getString("diemdi"),
						rs.getString("diemden"), rs.getDate("ngaybay").toLocalDate(),
						rs.getDate("ngayve") == null ? null : rs.getDate("ngayve").toLocalDate(),
						rs.getString("giobay"), rs.getString("giohacanh"), rs.getString("soghe"), rs.getDouble("giave"),
						rs.getDate("ngaydat").toLocalDate(), rs.getInt("user_id"));

				ds.add(ve);
			}

			rs.close();
			ps.close();
			con.close();
			System.out.println(">> Đã load toàn bộ lịch sử đặt vé.");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ds;
	}

	@Override
	public LichSuDatVe selectByID(String id) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'selectByID'");
	}

	@Override
	public List<LichSuDatVe> selectByCondition(String diemDi, String diemDen) {
		List<LichSuDatVe> ds = new ArrayList<>();
		Connection con = sql.getConnection();

		String query = "SELECT * FROM lichsudatve WHERE diemdi = ? AND diemden = ?";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, diemDi);
			ps.setString(2, diemDen);

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				LichSuDatVe ve = new LichSuDatVe(rs.getString("cmnd"), rs.getString("hoten"), rs.getString("sdt"),
						rs.getDate("ngaysinh").toLocalDate(), rs.getString("gioitinh"), rs.getString("diemdi"),
						rs.getString("diemden"), rs.getDate("ngaybay").toLocalDate(),
						rs.getDate("ngayve") == null ? null : rs.getDate("ngayve").toLocalDate(),
						rs.getString("giobay"), rs.getString("giohacanh"), rs.getString("soghe"), rs.getDouble("giave"),
						rs.getDate("ngaydat").toLocalDate(), rs.getInt("user_id") 
				);

				ds.add(ve);
			}

			rs.close();
			ps.close();
			con.close();
			System.out.println(">> Tìm lịch sử đặt vé: " + diemDi + " -> " + diemDen);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ds;
	}

	@Override
	public List<LichSuDatVe> selectByCondition(String diemDi, String diemDen, LocalDate ngayDi, LocalDate ngayVe) {
		return new ArrayList<>();
	}

	public List<LichSuDatVe> selectByUserId(int userId) {
		List<LichSuDatVe> ds = new ArrayList<>();
		Connection con = sql.getConnection();

		String query = "SELECT * FROM lichsudatve WHERE user_id = ?";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, userId);

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				LichSuDatVe ve = new LichSuDatVe(rs.getString("cmnd"), rs.getString("hoten"), rs.getString("sdt"),
						rs.getDate("ngaysinh").toLocalDate(), rs.getString("gioitinh"), rs.getString("diemdi"),
						rs.getString("diemden"), rs.getDate("ngaybay").toLocalDate(),
						rs.getDate("ngayve") == null ? null : rs.getDate("ngayve").toLocalDate(),
						rs.getString("giobay"), rs.getString("giohacanh"), rs.getString("soghe"), rs.getDouble("giave"),
						rs.getDate("ngaydat").toLocalDate(), rs.getInt("user_id"));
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
