package org.example;

import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.function.Function;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

/*        ArrayBlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
        Consumer consumer = new Consumer(queue);
        Producer producer = new Producer(queue);
        Thread consumerThread = new Thread(consumer);
        Thread producerThread = new Thread(producer);
        consumerThread.start();
        producerThread.start();*/
/*
        String s = "My name is poonam Makwana";
        Map<Character, Long> map1 = new HashMap<>();

        map1 = s.chars().mapToObj(c -> (char) c) .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println("Count characters in sTring : " + map1);

        List<Integer> nums = Arrays.asList(5, 2, 9, 1, 7, 6);

        int second = nums.stream().sorted().skip(1).findFirst().get();

        System.out.println("Find second smallest element : " + second);


        Map<String, Long> map = new HashMap<>();

        List<String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");

        map = words.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        System.out.println("count the duplicates in an array : "+map);



*//*        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 50000),
                new Employee("Bob", 70000),
                new Employee("Charlie", 70000),
                new Employee("David", 60000),
                new Employee("Eve", 50000)
        );

        System.out.println("Original list:");
        employees.forEach(System.out::println);

        List<Employee> employees2 = employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed().thenComparing(Employee::getName)).collect(Collectors.toList());
        System.out.println("Sorted list:" + employees2);*//*

        List<Integer> numbers = Arrays.asList(5, 2, 9, 1, 7, 6);
        Integer secondNumber = numbers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println("Second largest element: "+secondNumber);

        List<String> words1 = Arrays.asList("apple", "banana", "apricot", "blueberry");

        Map<Character, List<String>> map2 = new HashMap<>();
        map2 = words1.stream().collect(Collectors.groupingBy(word -> word.charAt(0)));
        System.out.println("Group the strings by their first character : "+map2);

        List<Integer> numbers2 = Arrays.asList(5, 2, 9, 1, 7, 6);
        System.out.println("Running multiply : "+numbers2.stream().reduce(1,(a, b) -> a*b));

        List<String> sentences = Arrays.asList("Hello World", "Java Streams");
        List<String> words3 = sentences.stream().flatMap(sentence->Arrays.stream(sentence.split(" "))).collect(Collectors.toList());
        System.out.println("flatten a lists of strings into a list of Strings : "+words3);



        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "IT", 60000, Arrays.asList("Java", "Spring", "SQL")),
                new Employee("Bob", "HR", 40000, Arrays.asList("Recruitment", "Communication")),
                new Employee("Charlie", "IT", 70000, Arrays.asList("Java", "AWS", "Microservices")),
                new Employee("David", "Finance", 50000, Arrays.asList("Excel", "Accounting")),
                new Employee("Eva", "IT", 55000, Arrays.asList("Java", "Spring", "Docker"))
        );

        Map<Object, List<Employee>> employees2 = employees.stream().collect(Collectors.groupingBy(emp -> emp.dept));

        System.out.println("Employees group by departments :   "+employees2);

        Map<String, Long> map3 = employees.stream().collect(Collectors.groupingBy(e->e.dept, Collectors.counting()));
        System.out.println(map3);

        Map<Boolean, Long> map4 = employees.stream().collect(Collectors.partitioningBy(emp -> emp.salary > 50000,  Collectors.counting()));

        System.out.println(map4);

        Map<String, Integer> map5 = employees.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Employee::getSalary)), opt-> opt.get().salary)));

        System.out.println(map5 + " hdjkahdadkljadjlad");

        List<String> skills = employees.stream().flatMap(e->e.skills.stream()).collect(Collectors.toList());
        System.out.println(skills);

        Integer sum = employees.stream().map(Employee::getSalary).reduce(0, Integer::sum);
        Long sum1 = employees.stream().collect(Collectors.summingLong(Employee::getSalary));
        Long sum2 = employees.stream().mapToLong(Employee::getSalary).sum();
        System.out.println(sum);

        System.out.println(sum1);
        System.out.println(sum2);

        Map<String, Double> averageSalary = employees.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(averageSalary);

        Map<String, List<String>> deptToNames = employees.stream().collect(Collectors.groupingBy(Employee::getDept,Collectors.mapping(Employee::getName, Collectors.toList())));
        System.out.println(deptToNames);
*//*
        String deptWithMaxEmployees = employees.stream().collect(Collectors.groupingBy(Employee::getDept)).entrySet().stream().max(Employee::)*//*


        Map<String, List<Employee>> l1 = employees.stream().collect(Collectors.groupingBy(Employee::getDept));

        System.out.println("Group Employees by Department ("+l1);*/


       /* select salary from Employee e order by salary desc limit 1 offset 1;

        SELECT MAX(salary)
                FROM employee
        WHERE salary < (SELECT MAX(salary) FROM employee);

        select dept_id, count(*) from employee group by dept_id;


        select dept_name, max(salary) from employee e join Department d on e.dept_id = d.dept_id  group by e.dept_id

        select emp_name, salary from Employee e where salary > (select avg(salary) from employee);

        select emp_name, salary from Employee e ORDER by e.salary desc limit 1 offset 1


        SELECT e.emp_name as employee, e2.emp_name as manager from Employee e join Employee e2 on e.manager_id  = e2.emp_id


        select dept_id, count(*) from Employee e group by dept_id having count(*) > 2;


        select emp_name, dept_id, salary,  rank() over (partition by dept_id order by salary) as salary_rank from Employee

        select emp_id, salary, sum(salary) over (order by emp_id) from Employee e order by emp_id


        select DISTINCT (salary) from (select salary, dense_rank() over (order by salary desc) as rank_num from Employee e ) ranked where rank_num = 3
*/









































































    }


}
