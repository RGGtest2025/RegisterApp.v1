package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;



import exception.HandleException;
import service.DependentService;
import service.GeneralService;
import utility.PasswordUtil;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws IOException, ServletException {
		try {
			processTask(request,response);
		} catch (ServletException | IOException | SQLException | HandleException e) {
		
			e.printStackTrace();
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws IOException, ServletException {
		try {
			processTask(request,response);
		} catch (ServletException | IOException | SQLException | HandleException e) {
			
			e.printStackTrace();
		}
	}
	
	public void processTask(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException, HandleException {
		String action=request.getParameter("action");
		
		String view=null;
		try {
		if("login".equals(action))
		{
			String email=request.getParameter("email");
			String pass=PasswordUtil.hashPassword(request.getParameter("pass"));
			
			HttpSession session=request.getSession(false);
			String currentUser=null;
			
			if(session!=null) {
			    currentUser=(String)session.getAttribute("currentUser");
			}
			if(currentUser!=null) {
				
				view="/employeeDetails.jsp";
			} 
			else {
				Map<String,Object> res=new GeneralService().checkEmployee(email,pass);
				if(res!=null) {
				String employeeName=(String)res.get("NAME");
				long empId=(Long)(res.get("EMPLOYEE_ID"));
				
				String employeeImg=(String)res.get("IMAGE_LINK");
				
				if(employeeName!=null) {
					if(new GeneralService().isApproved(email)) {
						session.setAttribute("currentUser", employeeName);
						session.setAttribute("currentUserEmail", email);
						session.setAttribute("userImage", employeeImg);
						session.setAttribute("userId", empId);
						
						if(session!=null && session.getAttribute("currentUserEmail")!=null) {
							Map<String,Object> result=new GeneralService().retrieveRecordsWithEmail((String)session.getAttribute("currentUserEmail")).get(0);
							request.setAttribute("employeeDetail", result);
							
							Map<Long,List<Map<String,Object>>> result2=new DependentService().displaySingleEmpDependentsWithEmail((String)session.getAttribute("currentUserEmail"));
							request.setAttribute("dependentDetail", result2);
						view="/employeeDetails.jsp";
					}}
					else {
						view="/pending.jsp";
					}
					
					
				}}
				else
				{
					request.setAttribute("loginError", "Invalid Login Credentials");
			        view="/login.jsp";
			        
			        
				}
			}
			
		}
		else if("loginPage".equals(action)) {
			if(request.getSession(false)==null) {
				view="/login.jsp";
				
			}
			else{
				if(request.getSession(false).getAttribute("currentUser")==null) {
					view="/login.jsp";
				}
				else
				{ HttpSession session=request.getSession(false);
					Map<String,Object> result=new GeneralService().retrieveRecordsWithEmail((String)session.getAttribute("currentUserEmail")).get(0);
					request.setAttribute("employeeDetail", result);
					
					Map<Long,List<Map<String,Object>>> result2=new DependentService().displaySingleEmpDependentsWithEmail((String)session.getAttribute("currentUserEmail"));
					request.setAttribute("dependentDetail", result2);
					view="/employeeDetails.jsp";
				}
			}
		}
		else if("welcomePage".equals(action)) {
			
			HttpSession session=request.getSession(false);
			if(session!=null && session.getAttribute("currentUserEmail")!=null) {
			Map<String,Object> result=new GeneralService().retrieveRecordsWithEmail((String)session.getAttribute("currentUserEmail")).get(0);
			request.setAttribute("employeeDetail", result);
			
			Map<Long,List<Map<String,Object>>> result2=new DependentService().displaySingleEmpDependentsWithEmail((String)session.getAttribute("currentUserEmail"));
			request.setAttribute("dependentDetail", result2);
			view="/employeeDetails.jsp";
			}
			else
			{
				view="/login.jsp";
			}
		}
		else if("welcomeAdmin".equals(action)) {
			HttpSession session=request.getSession(false);
			String currentAdmin=null;
			
			if(session!=null) {
			    currentAdmin=(String)session.getAttribute("currentAdmin");
			}
			if(currentAdmin!=null) {
				
				view="/welcomeAdmin.jsp";
			} 
			else {
			 view="/admin.jsp";
			}
		}
		else if("loginAdmin".equals(action)) {
			
			 view="/admin.jsp";
		}
		else if("signupPage".equals(action)) {
			if(request.getSession(false).getAttribute("currentUser")==null) {
			view="/signup.jsp";
			}
			else
			{
				view="/employeeDetails.jsp";
			}
		}
		else if("signup".equals(action))
		{
			String name=request.getParameter("name");
		    String email = request.getParameter("email");
		    String pass = PasswordUtil.hashPassword(request.getParameter("pass"));
		    
		    String mobileStr = request.getParameter("mobile");
		    String fileLink = request.getParameter("my_image");
		    
		    long mobile = Long.parseLong(mobileStr);
			
			if(new GeneralService().addRecords(name, email, pass, mobile,fileLink)) {
				request.setAttribute("signupWait", "Wait for a while, our HR team is processing your request!");
		        view="/signup.jsp";
			}
			else {
				view="/error.jsp";
			}
			
		}
		
		else if("addEmployee".equals(action))
		{
			view="addEmp.jsp";
		}
		else if("addNewEmp".equals(action))
		{
			String name=request.getParameter("name");
		    String email = request.getParameter("email");
		    String pass = PasswordUtil.hashPassword(name+"12345678");
		    
		    String mobileStr = request.getParameter("mobile");
		    
		    
		    long mobile = Long.parseLong(mobileStr);
			
			if(new GeneralService().addRecords(name, email, pass, mobile,"")) {
				view="/welcomeAdmin.jsp";
			}
			else {
				view="/error.jsp";
			}
			
		}
		else if("userDetails".equals(action))
		{
			HttpSession session=request.getSession(false);
			if(session!=null && session.getAttribute("currentUserEmail")!=null) {
			Map<String,Object> result=new GeneralService().retrieveRecordsWithEmail((String)session.getAttribute("currentUserEmail")).get(0);
			request.setAttribute("employeeDetail", result);
			
			Map<Long,List<Map<String,Object>>> result2=new DependentService().displaySingleEmpDependentsWithEmail((String)session.getAttribute("currentUserEmail"));
			request.setAttribute("dependentDetail", result2);
			view="/employeeDetails.jsp";
			}
			else
			{
				view="/login.jsp";
			}

		}
		else if("dependentDetails".equals(action))
		{
			HttpSession session=request.getSession(false);
			Map<Long,List<Map<String,Object>>> result=new DependentService().displaySingleEmpDependentsWithEmail((String)session.getAttribute("currentUserEmail"));
			request.setAttribute("dependentDetail", result);
			
			view="/dependentDetails.jsp";
			
		}
		else if("saveDependent".equals(action))
		{
			long depid=Long.parseLong((String)request.getParameter("depid"));
			String name=request.getParameter("name");
			int age=Integer.parseInt((String)request.getParameter("age"));
			String relation=request.getParameter("relationship");
			
			new DependentService().modifyDependents(depid, name, age, relation);
			response.setContentType("text/plain");
		    response.getWriter().write("Dependent updated successfully");
		
		}
		else if("newDependent".equals(action))
		{
			HttpSession session=request.getSession(false);
			String name=request.getParameter("name");
			int age=Integer.parseInt((String)request.getParameter("age"));
			String relation=request.getParameter("relationship");
			long empId=(Long)(session.getAttribute("userId"));
			
			new DependentService().addDependents(empId,name, age, relation);
			response.setContentType("text/plain");
		    response.getWriter().write("Dependent added successfully");
		}
		else if("deleteDependent".equals(action))
		{
			 String depId = request.getParameter("depid");
			 new DependentService().deleteDependent(depId);
			 response.setContentType("text/plain");
			    response.getWriter().write("Dependent deleted successfully");
		}
		else if("adminLogin".equals(action))
		{
			String email=request.getParameter("email");
			String pass=PasswordUtil.hashPassword(request.getParameter("pass"));
			
			HttpSession session=request.getSession(false);
			String currentAdmin=null;
			
			if(session!=null) {
			    currentAdmin=(String)session.getAttribute("currentAdmin");
			}
			if(currentAdmin!=null) {
				
				view="/welcomeAdmin.jsp";
			} 
			else {
			
				Map<String,Object> res=new GeneralService().checkAdmin(email,pass);
				if(res!=null) {
				String adminName=(String)res.get("NAME");
				long adminId=(Long)(res.get("EMPLOYEE_ID"));
				
				String adminImg=(String)res.get("IMAGE_LINK");
				session.setAttribute("currentAdmin", adminName);
				session.setAttribute("currentAdminEmail", email);
				session.setAttribute("adminImage", adminImg);
				session.setAttribute("adminId", adminId);
				
				if(adminName!=null) {
					
						session.setAttribute("currentAdmin", adminName);
						session.setAttribute("currentAdminEmail", email);
						view="/welcomeAdmin.jsp";
					
				}}
				else
				{
					request.setAttribute("adminLoginError", "Invalid Login Credentials");
			        view="/admin.jsp";
				}
			}
		}
		else if("pendingEmp".equals(action))
		{
			List<Map<String,Object>> result=new GeneralService().retrieveUnApprovedEmp();
			request.setAttribute("employeeUnapproved", result);
			view="/pendingEmp.jsp";
		}
		else if("approveBulk".equals(action))
		{
			String[] empIds=request.getParameterValues("empIds");
			String empId=request.getParameter("empId");
			if (empIds != null) {
			GeneralService gen=new GeneralService();
			for(int i=0;i<empIds.length;i++)
			{
				gen.approveUser(empIds[i]);
			}
			List<Map<String,Object>> result=new GeneralService().retrieveUnApprovedEmp();
			request.setAttribute("employeeUnapproved", result);
			view="/pendingEmp.jsp";
			}
			else if(empId!=null) {
				
				new GeneralService().approveUser(empId);
				List<Map<String,Object>> result=new GeneralService().retrieveUnApprovedEmp();
				request.setAttribute("employeeUnapproved", result);
				view="/pendingEmp.jsp";
			}
			else {
				view="welcomeAdmin.jsp";
			}
			
		}
		else if("removeEmployee".equals(action))
		{
			List<Map<String, Object>> result =
		            new GeneralService().printRecords(1000, 1, 1,0);

		    request.setAttribute("employeesList", result);
			view="/removeEmp.jsp";
		}
		else if("deleteBulk".equals(action))
		{
			String[] empIds=request.getParameterValues("empIds");
			String empId=request.getParameter("empId");
			if (empIds != null) {
			GeneralService gen=new GeneralService();
			for(int i=0;i<empIds.length;i++)
			{
				gen.deleteUser(empIds[i]);
			}
			List<Map<String, Object>> result =
		            new GeneralService().printRecords(1000, 1, 1,0);

		    request.setAttribute("employeesList", result);
			view="/removeEmp.jsp";
			}
			else if(empId!=null) {
				
				new GeneralService().deleteUser(empId);
				List<Map<String, Object>> result =
			            new GeneralService().printRecords(1000, 1, 1,0);

			    request.setAttribute("employeesList", result);
				view="/removeEmp.jsp";
				
			}
			else {
				view="welcomeAdmin.jsp";
			}
			
		}
		else if("roledepartment".equals(action))
		{
			List<Map<String,Object>> result=new GeneralService().retrieveNoRDEmp();
			request.setAttribute("employeeWithoutRD", result);
			Map<Long,String> depart=new GeneralService().getDepartments();
		    request.setAttribute("departmentList", depart);
		    Map<Long,String> roles=new GeneralService().getRoles();
		    request.setAttribute("roleList", roles);
			view="roleAndDepart.jsp";
		}
		else if("roleAndDepart".equals(action))
		{
			String empId=request.getParameter("empId");
			String dep=request.getParameter("dep");
			String role =request.getParameter("role");

			boolean success=new GeneralService()
			                          .assignRoleAndDepartment(empId, dep, role);

			response.setContentType("text/plain");

			    if (success) {
			        response.getWriter().write("success");
			    } else {
			        response.getWriter().write("error");
			    }
			    return;
		}
		else if ("sort".equals(action)) {

		    String by=request.getParameter("by");
		    String order=request.getParameter("order");
		    String dep=request.getParameter("dep");
		    String user=request.getParameter("user");
		    long sortDep = Long.parseLong(dep);
		    int sortBy=1;
		    int sortOrder = 1;
		    
		    if ("Name".equals(by)) {
		        sortBy = 2;
		    }
		    if ("Desc".equals(order)) {
		        sortOrder = 2;
		    }
		    
		    Map<Long,String> depart=new GeneralService().getDepartments();
		    request.setAttribute("departmentList", depart);
		  
		    List<Map<String, Object>> result =
		            new GeneralService().printRecords(1000, sortBy, sortOrder,sortDep);

		    request.setAttribute("employeesList", result);
		   
		    if("admin".equals(user))
		    {
		    	view="/allEmp2.jsp";
		    }
		    else {
		    view = "/allEmp.jsp";
		    }
		    
		}
		else if("postAnnouncement".equals(action)) {
			Map<String, List<String>> msgs=new GeneralService().getMessages();
			
			request.setAttribute("msgList", msgs);
			view="/dispMsg.jsp";
		}
		else if("postAnnouncementEmp".equals(action)) {
			Map<String, List<String>> msgs=new GeneralService().getMessages();
			
			request.setAttribute("msgList", msgs);
			view="/dispMsgEmp.jsp";
		}
		else if("newMsg".equals(action))
		{
			
			HttpSession session=request.getSession(false);
			if(session.getAttribute("currentAdminEmail")!=null) {
				long adminId=new GeneralService().getAdminId((String)session.getAttribute("currentAdminEmail"));
				new GeneralService().putMsg(adminId,request.getParameter("message"));
				Map<String, List<String>> msgs=new GeneralService().getMessages();
				request.setAttribute("msgList", msgs);
				view="/dispMsg.jsp";
			}
			else
			{
				view="/admin.jsp";
			}
		}

		else if("logout".equals(action))
		{
			HttpSession session=request.getSession(false);
			session.invalidate();
		}
		
		 
		 
		 RequestDispatcher rd = request.getRequestDispatcher(view);
		 
		 if(rd==null && (String)request.getAttribute("lastAction")!=null) {
			 request.getRequestDispatcher((String)request.getAttribute("lastAction"));
		 }
		 else if(rd==null && (String)request.getAttribute("lastAction")==null)
		 {
			 request.getRequestDispatcher("/index.jsp");
		 }
		 else {
			 request.setAttribute("lastAction", view);
			 rd.forward(request, response);
		 }
		 
		}
		catch(HandleException e) {
			
			request.setAttribute("errorMessage", e.getMessage());
	        request.getRequestDispatcher("tryagain.jsp").forward(request, response);
		}
	}
 
}
