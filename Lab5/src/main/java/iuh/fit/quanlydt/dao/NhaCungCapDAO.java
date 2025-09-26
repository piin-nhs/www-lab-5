package iuh.fit.quanlydt.dao;

import iuh.fit.quanlydt.model.NhaCungCap;
import iuh.fit.quanlydt.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NhaCungCapDAO {

    public List<NhaCungCap> findAll() {
        List<NhaCungCap> list = new ArrayList<>();
        String sql = "SELECT * FROM NHACUNGCAP";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet rs = p.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<NhaCungCap> search(String keyword) {
        List<NhaCungCap> list = new ArrayList<>();
        String sql = "SELECT * FROM NHACUNGCAP WHERE MANCC LIKE ? OR TENNHACC LIKE ? OR DIACHI LIKE ? OR SODIENTHOAI LIKE ?";
        String k = "%" + keyword + "%";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, k);
            p.setString(2, k);
            p.setString(3, k);
            p.setString(4, k);

            try (ResultSet rs = p.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public NhaCungCap findById(String mancc) {
        String sql = "SELECT * FROM NHACUNGCAP WHERE MANCC = ?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, mancc);
            try (ResultSet rs = p.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Hàm riêng để map ResultSet -> NhaCungCap
    private NhaCungCap mapRow(ResultSet rs) throws SQLException {
        return new NhaCungCap(
                rs.getString("MANCC"),
                rs.getString("TENNHACC"),
                rs.getString("DIACHI"),
                rs.getString("SODIENTHOAI")
        );
    }
}
