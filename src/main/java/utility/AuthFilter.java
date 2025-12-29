package utility;

import javax.servlet.annotation.WebFilter;
import java.io.IOException;
import javax.servlet.Filter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter({"/welcome.jsp","/employeeDetails.jsp","/dependentDetails.jsp","/allEmp.jsp"})
public class AuthFilter implements Filter {

    public void doFilter(ServletRequest req,ServletResponse res,FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request=(HttpServletRequest) req;
        HttpServletResponse response=(HttpServletResponse) res;
        HttpSession session=request.getSession(false);

        System.out.println(session.getAttribute("currentUser"));
        if(session==null||session.getAttribute("currentUser")==null) {
        	response.sendRedirect(request.getContextPath()+"/EmployeeServlet?action=loginPage");
            return;
        }
        chain.doFilter(req,res);
    }
}
