package controller;

import java.time.LocalDate;
import java.util.List;

public interface DAOInterface<T> {
	int them(T t);

	int capNhat(T t);

	int xoa(String id);

	List<T> selectAll();

	T selectByID(String id);

	List<T> selectByCondition(String diemDi, String diemDen);

	List<T> selectByCondition(String diemDi, String diemDen, LocalDate ngayDi, LocalDate ngayVe);
}
