package service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import dao.GeneralDAO;
import exception.HandleException;
import model.Employee;
import utility.UtilityChecks;

public class GeneralService {
	private final GeneralDAO gen=new GeneralDAO();
	private Employee emp;
	private String[] fields= {"employee_id","name","mobile","email","department"};
	private String[] fields1= {"name","mobile","email","department"};
	private String[] ord= {"asc","desc"};
	
	//1. Create Table
	public void createTable() throws SQLException
	{
		gen.createTable();
	}
	
	//2. Adding Records
	public boolean addRecords(String name,String email,String pass,long mobile,String image)throws SQLException, HandleException
	{
		UtilityChecks.nullCheck(name,email,image);
		
		emp=new Employee(name,email,pass,mobile,image);
		gen.addRecords(name,email,pass,mobile,image);
		
		return true;
	}
	
	
	
	public Map<String,Object> checkEmployee(String email,String password) throws SQLException, HandleException
	{
		Map<String,Object> employeeName=gen.checkEmployee(email, password);
		if(employeeName!=null)
		{   
			return employeeName;
		}
		else
		{
			return null;
		}
	}
	public Map<String,Object> checkAdmin(String email,String password) throws SQLException, HandleException
	{
		Map<String,Object> adminName=gen.checkAdmin(email, password);
		if(adminName!=null)
		{  
			return adminName;
		}
		else
		{
			return null;
		}
	}
	
	public boolean isApproved(String email) throws HandleException, SQLException
	{
		UtilityChecks.nullCheck(email);
		return gen.isApproved(email);
	}
	
	public List<Map<String,Object>> retrieveUnApprovedEmp()throws HandleException, SQLException
	{
		return gen.retrieveUnApprovedEmp();
	}
	
	//3. Retrieve Records
	public List<Map<String,Object>> retrieveRecords(String name)throws SQLException, HandleException
	{
		UtilityChecks.nullCheck(name);
		return gen.retrieveInfo(name);
	}
	
	public List<Map<String,Object>> retrieveRecordsWithEmail(String email)throws SQLException, HandleException
	{
		UtilityChecks.nullCheck(email);
		return gen.retrieveInfoWithEmail(email);
	}
	
	//4.Modify Records
	public <T> void modifyRecords(String employee,T value,int index) throws HandleException, SQLException
	{
		index-=1;
		String fieldValue=fields1[index];
		UtilityChecks.nullCheck(employee,value,fieldValue);
		UtilityChecks.indexCheck(index, fields.length);
		
		gen.modifyInfo(employee,value,fieldValue);
	}
	
	//5,6. Print records
	public List<Map<String,Object>> printRecords(long num,int index,int order,long dep) throws SQLException, HandleException
	{
			index-=1;
			order-=1;
			
			String fieldName=fields[index];
			String orderName=ord[order];
			
			UtilityChecks.indexCheck(index, fields.length);
			UtilityChecks.indexCheck(order, ord.length);
			UtilityChecks.nullCheck(fieldName,orderName);

			return gen.printRecord(num,fieldName,orderName,dep);
	}
	
	//7. Delete Records
	public void deleteRecord(Long id) throws SQLException
	{
		gen.deleteRecord(id);
	}

	public void approveUser(String empId) throws HandleException, SQLException {
		UtilityChecks.nullCheck(empId);
		gen.approveUser(empId);
		
	}

	public Map<Long,String> getDepartments() throws SQLException {
		return gen.getDepartments();
		
	}

	public void deleteUser(String empId) throws HandleException, SQLException {
		UtilityChecks.nullCheck(empId);
		gen.deleteUser(empId);
		
	}

	public List<Map<String, Object>> retrieveNoRDEmp() throws SQLException {
		
		return gen.retrieveNoRDEmp();
	}

	public Map<Long, String> getRoles()throws SQLException {
		
		return gen.getRoles();
	}

	public boolean assignRoleAndDepartment(String empId, String dep, String role) throws HandleException, SQLException {
		UtilityChecks.nullCheck(empId,dep,role);
		return gen.assignRD(empId,dep,role);
	}

	public Map<String, List<String>> getMessages() throws SQLException {
		
		return gen.getMessages();
	}

	public long getAdminId(String email) throws HandleException, SQLException {
		UtilityChecks.nullCheck(email);
		return gen.getAdminId(email);
	}

	public void putMsg(long adminId, String msg) throws HandleException, SQLException {
		UtilityChecks.nullCheck(msg);
		gen.putMsg(adminId,msg);
	}
}
