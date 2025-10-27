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
        else
        if (url.equals("/pac04/index.jsp") 
            || url.equals("/pac04/login") 
            || url.equals("/pac04/usuario")  
            || url.equals("/pac04/registrar.jsp")) 
            chain.doFilter(request, response);
         else
              res.sendRedirect("/pac04/index.jsp");
    }

    @Override
    public void init(FilterConfig filterConfig) {}

    @Override
    public void destroy() {}
}
