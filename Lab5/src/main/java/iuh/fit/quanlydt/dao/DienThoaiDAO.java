package iuh.fit.quanlydt.dao;
import iuh.fit.quanlydt.model.DienThoai;
import iuh.fit.quanlydt.util.DBUtil;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class DienThoaiDAO {


    public List<DienThoai> findAll() throws SQLException {
        List<DienThoai> list = new ArrayList<>();
        String sql = "SELECT * FROM DIENTHOAI";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {


            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }


    public List<DienThoai> findByNCC(String mancc) throws SQLException {
        List<DienThoai> list = new ArrayList<>();
        String sql = "SELECT * FROM DIENTHOAI WHERE MANCC = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {


            ps.setString(1, mancc);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }


    public void insert(DienThoai dt) throws SQLException {
        String sql = "INSERT INTO DIENTHOAI (MADT, TENDT, NAMSANXUAT, CAUHINH, MANCC, HINHANH) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {


            ps.setString(1, dt.getMaDT());
            ps.setString(2, dt.getTenDT());
            ps.setInt(3, dt.getNamSanXuat());
            ps.setString(4, dt.getCauHinh());
            ps.setString(5, dt.getMaNCC());
            ps.setString(6, dt.getHinhAnh());
            ps.executeUpdate();
        }
    }


    public void delete(String maDT) throws SQLException {
        String sql = "DELETE FROM DIENTHOAI WHERE MADT = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {


            ps.setString(1, maDT);
            ps.executeUpdate();
        }
    }


    private DienThoai mapRow(ResultSet rs) throws SQLException {
        return new DienThoai(
                rs.getString("MADT"),
                rs.getString("TENDT"),
                rs.getInt("NAMSANXUAT"),
                rs.getString("CAUHINH"),
                rs.getString("MANCC"),
                rs.getString("HINHANH")
        );
    }
}
