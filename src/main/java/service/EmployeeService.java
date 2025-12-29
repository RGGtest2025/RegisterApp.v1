package service;

import java.sql.SQLException;
import java.util.List;

import dao.EmployeeDAO;
import exception.HandleException;
import model.Employee;
import utility.UtilityChecks;

public class EmployeeService {
	
	private final EmployeeDAO emp=new EmployeeDAO();
	private String[] fields= {"employee_id","name","mobile","email","department"};
	private String[] ord= {"asc","desc"};
	
	public void addEmployee(Employee employee) throws HandleException, SQLException
	{
		UtilityChecks.nullCheck(employee);
		emp.addEmpRecords(employee);
	}
	
	public List<Employee> retrieveEmployees(String name) throws HandleException, SQLException
	{
		UtilityChecks.nullCheck(name);
		return emp.retrieveEmpRecords(name);
	}
	
	public List<Employee> displayEmployees(long num,int index,int order)throws SQLException, HandleException
	{
		index-=1;
		order-=1;
		
		UtilityChecks.indexCheck(index,fields.length);
		UtilityChecks.indexCheck(order,ord.length);
		
		return emp.listNEmpRecords(num,fields[index],ord[order]);
		
		
	}
}
