package com.hashmap;
import java.util.HashMap;
import java.util.Map;
public class EmployeeManagement {
    public static void mian(String [] args)
    {
        HashMap<Integer, Employee> employes = new HashMap<>();

        employes.put(101,new Employee(101, "Rahul", 35000));
        employes.put(102,new Employee(102, "Amit", 42000));
        employes.put(103,new Employee(103, "Priya", 50000));
        employes.put(104,new Employee(104, "Sneha", 38000));
        employes.put(105,new Employee(105, "Karan", 60000));



        System.out.println("ALl EMployee");
        for(Map.Entry<Integer,Employee> entry : employes.entrySet()){
            System.out.println(entry.getValue());
        }
        int searchId = 103;

        if(employes.containsKey(searchId)){
            System.out.println(employes.get(searchId));

        } else{
            System.out.println("Employee not found");
        }
        Employee emp = employes.get(102);
        if (emp != null) {
            emp.salary = 55000;
        }
        System.out.println(employes.get(102));
        employes.remove(104);

        System.out.println("After Removal:");
        System.out.println(employes);

        Employee highest = null;

        for (Employee e : employes.values()) {

            if (highest == null || e.salary > highest.salary) {
                highest = e;
            }
            System.out.println("Highest Salary Employee:");
            System.out.println(highest);

        }

    }


}
