package database.runner;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;



import dao.DatabaseConnection;
import service.DependentService;
import model.Employee;
import service.EmployeeService;
import service.GeneralService;
import exception.HandleException;


public class DatabaseRunner {
	Scanner scan=new Scanner(System.in);
	
	DependentService deps=new DependentService();
	EmployeeService emps=new EmployeeService();
	GeneralService gens=new GeneralService();
	
	public int getInt(String disp)
	{
		System.out.print(disp);
		int num=scan.nextInt();
		scan.nextLine();
		return num;
	}
	public long getLong(String disp)
	{
		System.out.print(disp);
		long num=scan.nextLong();
		scan.nextLine();
		return num;
	}
			
	public String getStr(String disp)
	{
		System.out.print(disp);
		String str=scan.next();
		return str;
	}
	public Employee getEmployeeInfo()
	{
		//return new Employee(getStr("Enter the name of the employee: "),
				//getLong("Enter the mobile no: "),getStr("Enter the email id: "),
				//getStr("Enter the department: "));
		return new Employee("","","",0,"");
	}
	
	//Display Employee
	public void displayEmpRec(List<Map<String,Object>> list)
	{
		for(int i=0;i<list.size();i++)
		{
			for(String obj:list.get(i).keySet())
			{
				System.out.println(obj+":"+list.get(i).get(obj));
			}
			System.out.println("------------------------------------------------");
		}
	}
	
	//Display the employee object
	public void displayEmpObj(List<Employee> list)
	{
		for(int i=0;i<list.size();i++)
		{
			System.out.println(list.get(i));
		}
	}
	
	
	//display all employee with dependent details
	public void dispDepend(Map<Long,List<Map<String,Object>>> list)
	{
		Map<Long,String> empName=deps.getEmployeeDetails();
		
		for(long emp:list.keySet())
		{
			System.out.println("--------------------------------------------------------------------------");
			
			System.out.println("Employee id: "+emp);
			System.out.println("Employee name: "+empName.get(emp));
			System.out.println("----------------------------------------------");
			List<Map<String,Object>> dependList=list.get(emp);
			for(int j=0;j<dependList.size();j++)
			{
				Map<String,Object> dependDetails=dependList.get(j);
				for(String depend:dependDetails.keySet())
				{
					System.out.println("--->"+depend+" : "+dependDetails.get(depend));
				}
					System.out.print("\n");
			}
		}
		
		System.out.println("--------------------------------------------------------------------------");
	}
	
	public void list()
	{
		System.out.println("------------------------------------------------------------------");
		System.out.println("1. Create a table");
		System.out.println("2. Add table Records");
		System.out.println("3. Retrieve Records");
		System.out.println("4. Modify Record");
		System.out.println("5. Print N Records");
		System.out.println("6. Print N Records by column and order");
		
		System.out.println("7. Delete Record");
		System.out.println("8. Employee Object");
		System.out.println("9. Dependant Table creation");
		System.out.println("10. Add Dependant Table Records ");
		System.out.println("11. Display N Dependant Records of given employee");
		System.out.println("12. Display N Dependant Records of all employee");
		System.out.println("------------------------------------------------------------------");
	}
	public void executeTasks() throws SQLException, HandleException
	{
		
		list();
		System.out.println("Enter the choice: ");
		int choice=scan.nextInt();
		scan.nextLine();
		System.out.println("------------------------------------------------------------------");
		while(choice>=1 && choice<=12)
		{
			switch(choice)
			{
			case 1:
				gens.createTable();
				System.out.println("Table created/already exist");
				break;
			case 2:
				
				int turns=getInt("Enter number of records to enter: ");
				for(int i=0;i<turns;i++)
				{
					gens.addRecords(getStr("Enter the name: "),
							getStr("Enter the email id: "),getStr("Enter the password: "),getLong("Enter the mobile: "),"");
				}
				System.out.println("Values are inserted!");
				break; 
				
			case 3:
				displayEmpRec(gens.retrieveRecords(getStr("Enter the employeee name: ")));
				
				break;
			
			case 4:
				
				int turn=getInt("Enter number of records to modify: ");
				for(int i=0;i<turn;i++)
				{
					String employee=getStr("Enter the user name: ");
					int fieldNos=getInt("Enter the number of fields to modify: ");
					for(int j=0;j<fieldNos;j++)
					{
						int field=getInt("Chooose the field:\n1. Name\n2. Mobile\n3. Email\n4. Department");
						switch(field)
						{
						case 1,3,4:
							gens.modifyRecords(employee,getStr("Enter the new value to set: "),field);
							break;
						case 2:
							gens.modifyRecords(employee,getLong("Enter the new value to set: "),field);
							break;
						}
						
					}
					System.out.println("Values are modified!");
				}
				break;
				
			case 5:
				int num=getInt("Enter the number of records to display: ");
				displayEmpRec(gens.printRecords(num,1,1,0));
				break;
				
			case 6:
				long num1=getLong("Enter the number of records to display: ");
				int column=getInt("Enter the column by which sorting will be done:"
						+ "\n1. Employee_id\n2. Name\n3. Mobile\n4. Email\n5. Department");
				int orderInp=getInt("Enter the order of sort:\n1.Ascending\n2. Descending");
				displayEmpRec(gens.printRecords(num1,column,orderInp,0));
				break;
			
			case 7:
			    long employeeID=getLong("Enter the employee id to delete the record: ");
				gens.deleteRecord(employeeID);
				System.out.println("Deleted Records!");
				displayEmpRec(gens.printRecords(getInt("Enter the number of records to display: "),1,1,0));
				break;
				
			case 8:
				int optChoice=getInt("Enter any 4 choice to do using employee instance\n1. Add record"
						+ "\n2. Retrieve Record\n3. Print N record\n4. Print N ordered Record");
				
				if(optChoice==1) {
					int noOfEmp=getInt("Enter the number of employee object to add in records: ");
					for(int i=0;i<noOfEmp;i++)
					{
						emps.addEmployee(getEmployeeInfo());
					}
				}
				else if(optChoice==2)
				{
					displayEmpObj(emps.retrieveEmployees(getStr("Enter the employee name to retrieve their record: ")));
				}
				else if(optChoice==3)
				{
					displayEmpObj(emps.displayEmployees(getLong("The enter the number of records to display: "), 1, 1));
				}
				else if(optChoice==4)
				{
					int numDisp=getInt("Enter the number of records to display: ");
					int columnDisp=getInt("Enter the column by which sorting will be done:"
							+ "\n1. Employee_id\n2. Name\n3. Mobile\n4. Email\n5. Department");
					int orderInpDisp=getInt("Enter the order of sort:\n1.Ascending\n2. Descending");
					
					displayEmpObj(emps.displayEmployees(numDisp, columnDisp, orderInpDisp));
				}
				
				break;
				
			case 9:
				deps.createDependent();
				System.out.println("Dependent Table created/already exist");
				break;
				
			case 10:
				
				int dependRecord=getInt("Enter number of records to enter in the dependent table: ");
				for(int i=0;i<dependRecord;i++)
				{
					deps.addDependents(getInt("Enter the employee id: "),getStr("Enter the dependent name: "),getInt("Enter the age: "),
							getStr("Enter the relationship: "));
				}
				System.out.println("Values are inserted!");
				break;
				
			case 11:
					int inpOpt=getInt("Display details using\n1. Employee ID\n2. Employee Name");
					if(inpOpt==1)
					{
						dispDepend(deps.displaySingleEmpDependentsWithId(getLong("Enter Employee ID: ")));
					}
					else
					{
						dispDepend(deps.displaySingleEmpDependentsWithName(getStr("Enter Employee Name: ")));
					}
					
				break;
			case 12:
				dispDepend(deps.displayAllEmpDependents(getLong("Enter the number of dependent details to print: ")));
				break;
			}
			list();
			
			choice=getInt("Enter the choice: ");
			System.out.println("------------------------------------------------------------------");
			
		}
	}
	
	public static void main(String[] args) throws Exception {
		DatabaseRunner run=new DatabaseRunner();
		
	    run.executeTasks();
	}
}


