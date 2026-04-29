package com.tcomplex.dao;

import java.sql.SQLException;
import java.util.List;

import com.tcomplex.model.MatBang;

public interface MatBangDAO {
    boolean insert(MatBang mb) throws SQLException;
    boolean isMaMBExists(String maMB) throws SQLException;
    List<MatBang> getAllOrderByArea() throws SQLException;
    List<MatBang> search(String loaiMB, Double giaTu, Double giaDen, Integer tang) throws SQLException;
    boolean deleteByMaMB(String maMB) throws SQLException;
}