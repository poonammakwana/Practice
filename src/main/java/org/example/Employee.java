package org.example;


import java.util.List;

class Employee {
    String name;
    String dept;
    int salary;
    List<String> skills;

    Employee(String name, String dept, int salary, List<String> skills) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.skills = skills;
    }

    public String getName() { return name; }
    public String getDept() { return dept; }
    public int getSalary() { return salary; }
    public List<String> getSkills() { return skills; }
}

