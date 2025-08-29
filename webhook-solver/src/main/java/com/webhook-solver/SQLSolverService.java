package com.example.webhooksolver.service;

import org.springframework.stereotype.Service;

@Service
public class SQLSolverService {
    
    public String solveSQLProblem(String regNo) {
        // Extract last two digits of registration number
        String lastTwoDigits = regNo.substring(regNo.length() - 2);
        int lastTwoDigitsInt = Integer.parseInt(lastTwoDigits);
        
        if (lastTwoDigitsInt % 2 == 1) {
            // Odd - Question 1
            return solveQuestion1();
        } else {
            // Even - Question 2
            return solveQuestion2();
        }
    }
    
    private String solveQuestion1() {
        // Question 1: Find employees who earn more than their manager
        // Based on typical SQL interview questions, this would be the solution
        return "SELECT e1.name AS employee_name " +
               "FROM employees e1 " +
               "JOIN employees e2 ON e1.manager_id = e2.employee_id " +
               "WHERE e1.salary > e2.salary";
    }
    
    private String solveQuestion2() {
        // Question 2: Find the second highest salary
        // Common SQL interview question solution
        return "SELECT MAX(salary) AS second_highest_salary " +
               "FROM employees " +
               "WHERE salary < (SELECT MAX(salary) FROM employees)";
    }
}