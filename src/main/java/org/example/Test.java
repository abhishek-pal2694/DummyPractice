package org.example;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {

    public static void main(String[] args) {

        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee("emp1", 100000));
        empList.add(null);

        Integer secondHeighestSal = empList.stream().filter(Objects::nonNull).sorted(Comparator.comparingInt(Employee::getSalary).reversed())
                .skip(1).findFirst().orElse(empList.getFirst()).getSalary();

        //System.out.println(secondHeighestSal);

        System.out.println(27/10);

    }

    //[0,1,0,1,1,1,0,0]

}
