package org.example;

public class Employee {

    private String Name;
    private Integer salary;

    public Employee(String name, Integer salary) {
        Name = name;
        this.salary = salary;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }
}
