package controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebFilter("/*")
public class FiltroAutenticacao implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession();
        String url = req.getRequestURI();
        String tokenId = (String) session.getAttribute("tokenId");

        if (tokenId != null)
            chain.doFilter(request, response);
        else if (url.equals("/legado_plantex/index.jsp")
                || url.equals("/legado_plantex/login.jsp")
                || url.equals("/legado_plantex/login")
                || url.equals("/legado_plantex/usuario")
                || url.equals("/legado_plantex/registrar.jsp"))
            chain.doFilter(request, response);
        else
            res.sendRedirect("/legado_plantex/index.jsp");
    }

    @Override
    public void init(FilterConfig filterConfig) {
    }

    @Override
    public void destroy() {
    }
}
