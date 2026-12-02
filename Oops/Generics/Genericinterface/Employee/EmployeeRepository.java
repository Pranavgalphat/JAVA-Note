package Oops.Generics.Genericinterface.Employee;

import java.util.Scanner;

public class EmployeeRepository implements Repository<Employee>{
    private Employee emp;
    @Override
    public void save(Employee data) {
        this.emp=data;
    }

    @Override
    public Employee get() {
        return emp;
    }

    @Override
    public void updata(Employee data){
        emp=data;
    }
}
