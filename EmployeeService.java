package in.kce.service;

import java.util.ArrayList;

import in.kce.bean.Employee;

import in.kce.dao.EmployeeDAO;

public class EmployeeService {
	EmployeeDAO empdao;	//unused (EmployeeDAO empdao = new EmployeeDAO();)
	public boolean saveEmployee(int empId,String empName,String desig) {
		Employee emp=new Employee();
		emp.setEmpId(empId);
		emp.setEmpName(empName);
		emp.setDesignation(desig);
		boolean result=new EmployeeDAO().saveEmployee(emp);
		return result;
	} 
	public boolean updateEmployee(String empName, int empId, String desig) {
		Employee emp=new Employee();
		emp.setEmpName(empName);
		emp.setDesignation(desig);
		emp.setEmpId(empId);
		boolean result=new EmployeeDAO().updateEmployee(emp);
		return result;
	}
	public  boolean deleteEmployee(int empId) {
		Employee emp=new Employee();
		emp.setEmpId(empId);
		boolean result=new EmployeeDAO().deleteEmployee(empId); 
		return result;
	}
	public Employee getEmployee(int empId) {
		Employee emp=new Employee();
		emp.setEmpId(empId);
		Employee result=new EmployeeDAO().getEmployee(empId); 
		return result;
	}
	public ArrayList<Employee> getAllEmployee() {

		return new EmployeeDAO().getAllEmployees();
	}
}
