package in.kce.main;
import java.util.ArrayList;
import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {
public static void main(String[] args) {
	//switch for menu
	Scanner sc = new Scanner(System.in);
	System.out.println("Employee Management"
			+ "1. Store Employee"
			+ "2. Update Employee"
			+ "3. Fetch one Employee"
			+ "4. Fetch All Employee"
			+ "5. Delete Employee");
	int option=sc.nextInt();
	EmployeeService employeeService=new EmployeeService();
	switch (option) {
	case 1: {
		//Get 3 inputs
		System.out.println("Enter the empId:");
		int empId = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the empName:");
		String empName = sc.nextLine();
		System.out.println("Enter the designation:");
		String designation = sc.nextLine();
		boolean result=employeeService.saveEmployee(empId, empName, designation);
		if(result) {
			System.out.println("Employee saved successfully!");
        } else {
            System.out.println("Failed to save employee.");
		}
		break;
	}
	case 2:{
		System.out.println("Enter empId:");
	    int empId = sc.nextInt();
	    sc.nextLine();

	    System.out.println("Enter new name:");
	    String name = sc.nextLine();

	    System.out.println("Enter new designation:");
	    String des = sc.nextLine();

	    Employee emp = new Employee();
	    emp.setEmpId(empId);
	    emp.setEmpName(name);
	    emp.setDesignation(des);

	    boolean result = employeeService.updateEmployee(name,empId,des);

	    System.out.println(result ? "Updated!" : "Update failed!");
	    break;
	}
    case 3:{
    	   System.out.println("Enter empId:");
    	    int empId = sc.nextInt();

    	    Employee emp = employeeService.getEmployee(empId);

    	    if (emp != null) {
    	        System.out.println(emp.getEmpId() + " " +
    	                           emp.getEmpName() + " " +
    	                           emp.getDesignation());
    	    } else {
    	        System.out.println("Employee not found");
    	    }
    	    break;
    }
    case 4:{
    	ArrayList<Employee> list = employeeService.getAllEmployee();

        for (Employee e : list) {
            System.out.println(e.getEmpId() + " " +
                               e.getEmpName() + " " +
                               e.getDesignation());
        }
        break;       
    }
    case 5:{
    	 System.out.println("Enter empId:");
    	    int empId = sc.nextInt();

    	    boolean result = employeeService.deleteEmployee(empId);

    	    System.out.println(result ? "Deleted!" : "Delete failed!");
    	    break;
	}
	default:
		 System.out.println("Invalid option!");
	}
	sc.close();
}
}
