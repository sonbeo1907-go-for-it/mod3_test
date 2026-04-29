package com.tcomplex.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tcomplex.dao.MatBangDAO;
import com.tcomplex.model.MatBang;
import com.tcomplex.util.DBConnection;

public class MatBangDAOImpl implements MatBangDAO {

    @Override
    public boolean insert(MatBang mb) throws SQLException {
        String sql = "INSERT INTO mat_bang (ma_mb, trang_thai, dien_tich, tang, loai_mb, gia_tien, ngay_bat_dau, ngay_ket_thuc, is_deleted) VALUES (?, ?, ?, ?, ?, ?, ?, ?, 0)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, mb.getMaMB());
            stmt.setString(2, mb.getTrangThai());
            stmt.setDouble(3, mb.getDienTich());
            stmt.setInt(4, mb.getTang());
            stmt.setString(5, mb.getLoaiMB());
            stmt.setDouble(6, mb.getGiaTien());
            stmt.setDate(7, Date.valueOf(mb.getNgayBatDau()));
            stmt.setDate(8, Date.valueOf(mb.getNgayKetThuc()));
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean isMaMBExists(String maMB) throws SQLException {
        String sql = "SELECT 1 FROM mat_bang WHERE ma_mb = ? AND is_deleted = 0";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maMB);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public List<MatBang> getAllOrderByArea() throws SQLException {
        String sql = "SELECT * FROM mat_bang WHERE is_deleted = 0 ORDER BY dien_tich ASC";
        return executeQuery(sql);
    }

    @Override
    public List<MatBang> search(String loaiMB, Double giaTu, Double giaDen, Integer tang) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM mat_bang WHERE is_deleted = 0");
        List<Object> params = new ArrayList<>();

        if (loaiMB != null && !loaiMB.isEmpty()) {
            sql.append(" AND loai_mb = ?");
            params.add(loaiMB);
        }
        if (tang != null) {
            sql.append(" AND tang = ?");
            params.add(tang);
        }
        if (giaTu != null && giaDen != null) {
            sql.append(" AND gia_tien BETWEEN ? AND ?");
            params.add(giaTu);
            params.add(giaDen);
        } else if (giaTu != null) {
            sql.append(" AND gia_tien >= ?");
            params.add(giaTu);
        } else if (giaDen != null) {
            sql.append(" AND gia_tien <= ?");
            params.add(giaDen);
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = stmt.executeQuery()) {
                return mapResultSetToList(rs);
            }
        }
    }

    @Override
    public boolean deleteByMaMB(String maMB) throws SQLException {
        String sql = "UPDATE mat_bang SET is_deleted = 1 WHERE ma_mb = ? AND is_deleted = 0";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maMB);
            return stmt.executeUpdate() > 0;
        }
    }

    private List<MatBang> executeQuery(String sql) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            return mapResultSetToList(rs);
        }
    }

    private List<MatBang> mapResultSetToList(ResultSet rs) throws SQLException {
        List<MatBang> list = new ArrayList<>();
        while (rs.next()) {
            MatBang mb = new MatBang(
                rs.getString("ma_mb"),
                rs.getString("trang_thai"),
                rs.getDouble("dien_tich"),
                rs.getInt("tang"),
                rs.getString("loai_mb"),
                rs.getDouble("gia_tien"),
                rs.getDate("ngay_bat_dau").toLocalDate(),
                rs.getDate("ngay_ket_thuc").toLocalDate(),
                rs.getBoolean("is_deleted")
            );
            list.add(mb);
        }
        return list;
    }
}