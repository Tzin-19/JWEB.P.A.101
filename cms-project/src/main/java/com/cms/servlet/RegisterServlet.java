package com.cms.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.cms.dao.MemberDAO;
import com.cms.model.Member;
import com.cms.util.ValidationUtil;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final MemberDAO memberDAO = new MemberDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String fullname = req.getParameter("fullname");
        String email    = req.getParameter("email");
        String phone    = req.getParameter("phone");

        // Server-side validation
        if (!ValidationUtil.isValidUsername(username)) {
            req.setAttribute("error", "Username phải 4-50 ký tự, chỉ chữ cái/số/gạch dưới.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }
        if (!ValidationUtil.isValidPassword(password)) {
            req.setAttribute("error", "Mật khẩu phải ít nhất 6 ký tự.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }
        if (ValidationUtil.isNullOrEmpty(fullname)) {
            req.setAttribute("error", "Họ tên không được để trống.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }
        if (!ValidationUtil.isValidEmail(email)) {
            req.setAttribute("error", "Email không hợp lệ.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }
        if (!ValidationUtil.isValidPhone(phone)) {
            req.setAttribute("error", "Số điện thoại không hợp lệ.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }
        if (memberDAO.existsByUsername(username)) {
            req.setAttribute("error", "Username đã tồn tại, vui lòng chọn tên khác.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }

        Member member = new Member();
        member.setUsername(username);
        member.setPassword(password); // DAO sẽ hash
        member.setFullname(fullname);
        member.setEmail(email);
        member.setPhone(phone);

        if (memberDAO.save(member)) {
            resp.sendRedirect(req.getContextPath() + "/login?registered=true");
        } else {
            req.setAttribute("error", "Đăng ký thất bại, vui lòng thử lại.");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
        }
    }
}
