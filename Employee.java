package student;

public class Employee {
	String employeeName;
	String employeeJob;
    Employee(String name,String job) {
        employeeName = name;
        employeeJob = job;
    }
    void display() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Job: " + employeeJob);
    }
    public static void main(String[] args) {
        Employee employee = new Employee("Ravi","IT Employee");
        employee.display();
    }

}
