package iuh.fit.quanlydt.servlet;

import iuh.fit.quanlydt.dao.DienThoaiDAO;
import iuh.fit.quanlydt.dao.NhaCungCapDAO;
import iuh.fit.quanlydt.model.DienThoai;
import iuh.fit.quanlydt.model.NhaCungCap;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/danh-sach")
public class DanhSachDienThoaiNCCServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            NhaCungCapDAO nccDAO = new NhaCungCapDAO();
            DienThoaiDAO dtDAO = new DienThoaiDAO();

            String search = req.getParameter("search");
            String mancc = req.getParameter("mancc");

            List<NhaCungCap> nccList;
            List<DienThoai> dienThoaiList = new ArrayList<>();

            if (search != null && !search.trim().isEmpty()) {
                // 🔎 tìm NCC theo MANCC, TENNHACC, DIACHI hoặc SODIENTHOAI
                nccList = nccDAO.search(search);
            } else {
                // mặc định lấy tất cả NCC để hiển thị trong dropdown
                nccList = nccDAO.findAll();
            }

            if (mancc != null && !mancc.trim().isEmpty()) {
                // lấy ĐT theo mã NCC được chọn
                dienThoaiList = dtDAO.findByNCC(mancc);
                req.setAttribute("selectedNCC", mancc);
            }

            req.setAttribute("nccList", nccList);
            req.setAttribute("dienThoaiList", dienThoaiList);

            req.getRequestDispatcher("/jsp/DanhSachDienThoaiNCC.jsp")
                    .forward(req, resp);

        } catch (Exception e) {
            throw new ServletException("Lỗi khi lấy danh sách NCC/Điện thoại", e);
        }
    }
}
