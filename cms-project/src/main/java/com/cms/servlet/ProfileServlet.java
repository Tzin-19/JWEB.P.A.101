package com.cms.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.dao.MemberDAO;
import com.cms.model.Member;
import com.cms.util.ValidationUtil;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private final MemberDAO memberDAO = new MemberDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        requireLogin(req, resp);
        req.getRequestDispatcher("/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Member loggedUser = requireLogin(req, resp);
        if (loggedUser == null) return;

        String fullname = req.getParameter("fullname");
        String email    = req.getParameter("email");
        String phone    = req.getParameter("phone");

        // Server-side validation
        if (ValidationUtil.isNullOrEmpty(fullname)) {
            req.setAttribute("error", "Họ tên không được để trống.");
            req.getRequestDispatcher("/profile.jsp").forward(req, resp);
            return;
        }
        if (!ValidationUtil.isValidEmail(email)) {
            req.setAttribute("error", "Email không hợp lệ.");
            req.getRequestDispatcher("/profile.jsp").forward(req, resp);
            return;
        }
        if (!ValidationUtil.isValidPhone(phone)) {
            req.setAttribute("error", "Số điện thoại không hợp lệ.");
            req.getRequestDispatcher("/profile.jsp").forward(req, resp);
            return;
        }

        loggedUser.setFullname(fullname);
        loggedUser.setEmail(email);
        loggedUser.setPhone(phone);

        if (memberDAO.update(loggedUser)) {
            // Cập nhật lại session
            req.getSession().setAttribute("loggedUser", loggedUser);
            req.setAttribute("success", "Cập nhật thông tin thành công.");
        } else {
            req.setAttribute("error", "Cập nhật thất bại, vui lòng thử lại.");
        }
        req.getRequestDispatcher("/profile.jsp").forward(req, resp);
    }

    private Member requireLogin(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return null;
        }
        return (Member) session.getAttribute("loggedUser");
    }
}
