package controller;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import Main.sql;
import Model.ChuyenBay;

public class chuyenbayDAO {
	public static chuyenbayDAO getInstance() {
		return new chuyenbayDAO();
	}

	public List<ChuyenBay> selectByCondition(String diemDi, String diemDen, LocalDate ngayDi, LocalDate ngayVe) {
		List<ChuyenBay> ds = new ArrayList<>();
		Connection con = sql.getConnection();

		try {
			PreparedStatement ps;
			String query;

			if (ngayVe != null) {
				query = "SELECT * FROM chuyenbay WHERE diemdi = ? AND diemden = ? AND ngaydi = ? AND ngayve = ?";
				ps = con.prepareStatement(query);
				ps.setString(1, diemDi);
				ps.setString(2, diemDen);
				ps.setDate(3, Date.valueOf(ngayDi));
				ps.setDate(4, Date.valueOf(ngayVe));
			} else {
				query = "SELECT * FROM chuyenbay WHERE diemdi = ? AND diemden = ? AND ngaydi = ? AND ngayve IS NULL";
				ps = con.prepareStatement(query);
				ps.setString(1, diemDi);
				ps.setString(2, diemDen);
				ps.setDate(3, Date.valueOf(ngayDi));
			}

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				ChuyenBay cb = new ChuyenBay(rs.getString("id"), rs.getString("hang"), rs.getString("diemdi"),
						rs.getString("diemden"), rs.getTime("khoihanh").toLocalTime(),
						rs.getTime("hacanh").toLocalTime(), rs.getDate("ngaydi").toLocalDate(),
						rs.getDate("ngayve") != null ? rs.getDate("ngayve").toLocalDate() : null,
						rs.getDouble("giave"));
				ds.add(cb);
			}

			rs.close();
			ps.close();
			con.close();

			System.out.println(">> Đang tìm chuyến: " + diemDi + " → " + diemDen);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return ds;
	}

	public List<ChuyenBay> selectByCondition(String diemDi, String diemDen) {
		return selectByCondition(diemDi, diemDen, LocalDate.now(), null);
	}
}
