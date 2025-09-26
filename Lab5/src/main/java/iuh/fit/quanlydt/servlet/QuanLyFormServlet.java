package iuh.fit.quanlydt.servlet;



import iuh.fit.quanlydt.dao.DienThoaiDAO;
import iuh.fit.quanlydt.dao.NhaCungCapDAO;
import iuh.fit.quanlydt.model.DienThoai;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/quan-ly")
public class QuanLyFormServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String action = req.getParameter("action");

            if ("delete".equals(action)) {
                String maDT = req.getParameter("madt");
                if (maDT != null && !maDT.isEmpty()) {
                    new DienThoaiDAO().delete(maDT);
                }
                // Quay lại trang quản lý sau khi xóa
                resp.sendRedirect(req.getContextPath() + "/quan-ly");
                return;
            }

            // Nếu không có action thì hiển thị danh sách
            List<DienThoai> list = new DienThoaiDAO().findAll();
            req.setAttribute("dienThoaiList", list);
            req.setAttribute("nccList", new NhaCungCapDAO().findAll());

            req.getRequestDispatcher("/jsp/QuanLyForm.jsp").forward(req, resp);

        } catch (Exception e) {
            throw new ServletException("Lỗi khi quản lý điện thoại", e);
        }
    }
}
