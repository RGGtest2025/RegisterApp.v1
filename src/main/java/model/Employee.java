package model;

import java.util.List;

public class Employee {
	private long employeeId;
	private String name;
	private String email;
	private String pass;
	private long mobile;
	private boolean approved;
	private String role;
	private String imageLink;
	private String department;
	private List<Dependent> dependList;
	
	
	public Employee(String name,String email,String pass,long mobile,String image)
	{
		this.name=name;
		this.email=email;
		this.pass=pass;
		this.mobile=mobile;
		this.imageLink=image;
	}
	public Employee(long employeeId,String name,long mobile,String email,String department)
	{
		this.employeeId=employeeId;
		this.name=name;
		this.mobile=mobile;
		this.email=email;
		this.department=department;
	}
	public long getEmpid()
	{
		return employeeId;
	}
	public String getName()
	{
		return name;
	}
	
	public String getEmail()
	{
		return email;
	}
	
	public String getPass()
	{
		return pass;
	}
	
	public long getMobile()
	{
		return mobile;
	}
	
	public String getDepartment()
	{
		return department;
	}
	
	public String getRole()
	{
		return role;
	}
	
	public boolean getApproved()
	{
		return approved;
	}
	
	public String getImage()
	{
		return imageLink;
	}
	
	public List<Dependent> getDependentList()
	{
		return dependList;
	}
	
}
