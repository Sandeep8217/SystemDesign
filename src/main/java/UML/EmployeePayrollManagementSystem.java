package UML;

import java.util.ArrayList;
import java.util.List;

abstract class Employee{
    private final Integer id;
    private final String name;

    Employee(Integer id , String name){
        this.id = id;
        this.name = name;
    }
    public Integer getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public abstract Double calculateSalary();

    public void displayDetails(){
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
        System.out.println("Salary : " + calculateSalary());
    }

}
class FullTimeEmployee extends Employee{
    private final Double baseSalary;
    private final Double bonus;

    FullTimeEmployee(Integer id , String name , Double baseSalary , Double bonus){
        super(id , name);
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }
    @Override
    public Double calculateSalary(){
        return baseSalary + bonus;
    }
}

class PartTimeEmployee extends Employee{
    private final Integer hoursWorked;
    private final Double hourlyRate;

    PartTimeEmployee(Integer id , String name , Integer hoursWorked , Double hourlyRate){
        super(id , name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }
    @Override
    public Double calculateSalary(){
        return hoursWorked * hourlyRate;
    }
}
class ContractEmployee extends Employee{
    private final Double contractAmount;
    private final Integer durationInMonths;

    ContractEmployee(Integer id , String name , Double contractAmount , Integer durationInMonths){
        super(id , name);
        this.contractAmount = contractAmount;
        this.durationInMonths = durationInMonths;
    }
    @Override
    public Double calculateSalary(){
        return contractAmount / durationInMonths;
    }
}
public class EmployeePayrollManagementSystem {
    public static void main(String[] args) {
        List<Employee> employee = new ArrayList<>();

        employee.add(new FullTimeEmployee(101 , "Sandeep" , 50000.0 , 5000.0));
        employee.add(new PartTimeEmployee(102 , "Shreya" , 50 , 500.0));
        employee.add(new ContractEmployee(101 , "Savita" , 240000.0 , 6));

        for(Employee e : employee){
            e.displayDetails();
            System.out.println();
        }
    }
}
