package ooppractice;

public class Manager extends Employee{
    String department;
    Manager(String name,Double salary,String department){
        super(name,salary);
        this.department=department;
    }
    @Override
    void displayEmployee(){
        System.out.println("Name:"+getName());
        System.out.println("Salary:"+getSalary());
        System.out.println("Department:"+department);
    }
}
