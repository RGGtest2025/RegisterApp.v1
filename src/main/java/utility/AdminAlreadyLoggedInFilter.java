package utility;

import javax.servlet.Filter;

import java.io.IOException;


import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter({"/admin.jsp"})
public class AdminAlreadyLoggedInFilter implements Filter {
    public void doFilter(ServletRequest req,ServletResponse res,FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest request=(HttpServletRequest)req;
        HttpServletResponse response=(HttpServletResponse)res;
        HttpSession session=request.getSession(false);
        if(session!=null && session.getAttribute("currentAdmin")!=null)
        {
        	 
        	response.sendRedirect(request.getContextPath()+"/EmployeeServlet?action=welcomeAdmin");
        	
        }
        else{
           chain.doFilter(req, res);
        }
    }
}

