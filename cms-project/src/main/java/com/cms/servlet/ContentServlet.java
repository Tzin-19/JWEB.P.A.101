package com.cms.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cms.dao.ContentDAO;
import com.cms.dao.MemberDAO;
import com.cms.model.Content;
import com.cms.model.Member;
import com.cms.util.ValidationUtil;
import com.google.gson.Gson;

@WebServlet("/content")
public class ContentServlet extends HttpServlet {

    private final ContentDAO contentDAO = new ContentDAO();
    private final MemberDAO memberDAO   = new MemberDAO();
    private final Gson gson             = new Gson();

    /**
     * GET /content?action=list&keyword=...  -> JSON (Ajax)
     * GET /content?action=form              -> form-content.jsp (thêm mới)
     * GET /content?action=edit&id=...       -> form-content.jsp (sửa)
     * GET /content?action=delete&id=...     -> xóa rồi redirect
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Member loggedUser = requireLogin(req, resp);
        if (loggedUser == null) return;

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "list":
                handleList(req, resp);
                break;
            case "form":
                req.getRequestDispatcher("/content-form.jsp").forward(req, resp);
                break;
            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                Content c = contentDAO.findById(id);
                req.setAttribute("content", c);
                req.getRequestDispatcher("/content-form.jsp").forward(req, resp);
                break;
            case "delete":
                int delId = Integer.parseInt(req.getParameter("id"));
                contentDAO.delete(delId);
                resp.sendRedirect(req.getContextPath() + "/index");
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/index");
        }
    }

    /** POST /content -> thêm hoặc sửa bài viết */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Member loggedUser = requireLogin(req, resp);
        if (loggedUser == null) return;

        String idParam = req.getParameter("id");
        String title   = req.getParameter("title");
        String brief   = req.getParameter("brief");
        String body    = req.getParameter("content");
        String sortStr = req.getParameter("sort");

        // Server-side validation
        if (ValidationUtil.isNullOrEmpty(title)) {
            req.setAttribute("error", "Tiêu đề không được để trống.");
            req.getRequestDispatcher("/content-form.jsp").forward(req, resp);
            return;
        }
        if (ValidationUtil.isNullOrEmpty(brief)) {
            req.setAttribute("error", "Mô tả ngắn không được để trống.");
            req.getRequestDispatcher("/content-form.jsp").forward(req, resp);
            return;
        }
        if (ValidationUtil.isNullOrEmpty(body)) {
            req.setAttribute("error", "Nội dung không được để trống.");
            req.getRequestDispatcher("/content-form.jsp").forward(req, resp);
            return;
        }

        int sort = 0;
        try { sort = Integer.parseInt(sortStr); } catch (Exception ignored) {}

        boolean isEdit = idParam != null && !idParam.isEmpty();
        Content content;

        if (isEdit) {
            content = contentDAO.findById(Integer.parseInt(idParam));
            if (content == null) { resp.sendRedirect(req.getContextPath() + "/index"); return; }
        } else {
            content = new Content();
            content.setAuthorId(loggedUser.getId());
        }

        content.setTitle(title);
        content.setBrief(brief);
        content.setContent(body);
        content.setSort(sort);

        boolean ok = isEdit ? contentDAO.update(content) : contentDAO.save(content);
        if (ok) {
            resp.sendRedirect(req.getContextPath() + "/index");
        } else {
            req.setAttribute("error", "Lưu bài viết thất bại.");
            req.getRequestDispatcher("/content-form.jsp").forward(req, resp);
        }
    }

    /** Trả về JSON cho Ajax call từ index.jsp */
    private void handleList(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String keyword = req.getParameter("keyword");
        List<Content> list;

        if (keyword != null && !keyword.trim().isEmpty()) {
            list = contentDAO.search(keyword.trim());
        } else {
            list = contentDAO.findAll();
        }

        // Gắn tên tác giả
        for (Content c : list) {
            Member author = memberDAO.findById(c.getAuthorId());
            if (author != null) c.setAuthorName(author.getFullname());
        }

        resp.setContentType("application/json;charset=UTF-8");
        resp.getWriter().write(gson.toJson(list));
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
