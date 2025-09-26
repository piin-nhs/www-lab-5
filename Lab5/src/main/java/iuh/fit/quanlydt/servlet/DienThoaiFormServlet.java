package iuh.fit.quanlydt.servlet;


import iuh.fit.quanlydt.dao.DienThoaiDAO;
import iuh.fit.quanlydt.dao.NhaCungCapDAO;
import iuh.fit.quanlydt.model.DienThoai;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/them-dien-thoai")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,     // 1MB
        maxFileSize = 5 * 1024 * 1024,       // 5MB
        maxRequestSize = 20 * 1024 * 1024    // 20MB
)
public class DienThoaiFormServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("nccList", new NhaCungCapDAO().findAll());
            req.getRequestDispatcher("/jsp/DienThoaiForm.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Lỗi khi load form thêm điện thoại", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        List<String> errors = new ArrayList<>();

        String maDT = req.getParameter("madt");
        String tenDT = req.getParameter("tendt");
        String namStr = req.getParameter("namsx");
        String cauHinh = req.getParameter("cauhinh");
        String maNCC = req.getParameter("mancc");

        // Validate server-side
        if (maDT == null || maDT.trim().isEmpty()) errors.add("Mã ĐT bắt buộc");
        if (tenDT == null || tenDT.trim().isEmpty()) errors.add("Tên điện thoại bắt buộc");
        if (namStr == null || !namStr.matches("\\d{4}")) errors.add("Năm sản xuất phải là 4 chữ số");
        if (cauHinh == null || cauHinh.trim().isEmpty()) errors.add("Cấu hình bắt buộc");
        if (cauHinh != null && cauHinh.length() > 255) errors.add("Cấu hình không quá 255 ký tự");

        Part filePart = req.getPart("hinhanh");
        String fileName = filePart != null ? Paths.get(filePart.getSubmittedFileName()).getFileName().toString() : null;
        String savedFileName = null;

        if (fileName == null || fileName.isEmpty()) {
            errors.add("Hình ảnh bắt buộc");
        } else {
            String ext = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
            if (!(ext.equals("png") || ext.equals("jpg") || ext.equals("jpeg"))) {
                errors.add("Chỉ chấp nhận ảnh png/jpg/jpeg");
            }
        }

        // Nếu có lỗi thì quay lại form
        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            doGet(req, resp);
            return;
        }

        // Lưu file vào thư mục uploads
        String uploadsPath = getServletContext().getRealPath("") + File.separator + "uploads";
        File uploadsDir = new File(uploadsPath);
        if (!uploadsDir.exists()) uploadsDir.mkdirs();

        savedFileName = System.currentTimeMillis() + "_" + fileName;
        filePart.write(uploadsPath + File.separator + savedFileName);

        // Thêm vào DB
        try {
            DienThoai dt = new DienThoai(
                    maDT,
                    tenDT,
                    Integer.parseInt(namStr),
                    cauHinh,
                    maNCC,
                    savedFileName
            );
            new DienThoaiDAO().insert(dt);

            // Redirect về danh sách NCC vừa chọn
            resp.sendRedirect(req.getContextPath() + "/danh-sach?mancc=" + maNCC);
        } catch (Exception e) {
            throw new ServletException("Lỗi khi thêm điện thoại", e);
        }
    }
}
