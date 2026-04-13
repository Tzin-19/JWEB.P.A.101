package com.cms.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter({"/index", "/profile", "/content"})
public class AuthFilter implements Filter {

    @Override
    public void init(javax.servlet.FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest  httpReq  = (HttpServletRequest)  req;
        HttpServletResponse httpResp = (HttpServletResponse) resp;

        HttpSession session = httpReq.getSession(false);
        boolean loggedIn = session != null && session.getAttribute("loggedUser") != null;

        if (!loggedIn) {
            httpResp.sendRedirect(httpReq.getContextPath() + "/login");
        } else {
            chain.doFilter(req, resp);
        }
    }

    @Override
    public void destroy() {}
}
