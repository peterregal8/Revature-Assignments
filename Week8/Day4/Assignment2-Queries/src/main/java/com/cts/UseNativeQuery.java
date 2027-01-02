package com.cts;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import com.cts.persistence.HibernateUtil;

public class UseNativeQuery {
	
	public static void main(String[] args) {
		
		try (Session session = HibernateUtil.getSessionFactory().openSession();) {
			
			// 1. Display all employees
			String sql = "SELECT * FROM EMPLOYEE2";
			NativeQuery<Employee> nq = session.createNativeQuery(sql, Employee.class);
			
			List<Employee> emps = nq.getResultList();
			
			System.out.println("All employees: ");
			emps.stream().forEach(System.out::println);
			System.out.println();
			
			// 2. Find High-Paid Employees
			sql = "SELECT * FROM EMPLOYEE2 WHERE salary > 50000";
			NativeQuery<Employee> nq2 = session.createNativeQuery(sql, Employee.class);
			List<Employee> highSalaries = nq2.getResultList();
			
			System.out.println("All employees with salaries over 50000: ");
			highSalaries.stream().forEach(System.out::println);
			System.out.println();
			
			// 3. Find Employees by Last Name
			sql = "SELECT * FROM EMPLOYEE2 WHERE last_name = 'Sharma'";
			NativeQuery<Employee> nq3 = session.createNativeQuery(sql, Employee.class);
			List<Employee> sharmas = nq3.getResultList();
			System.out.println("All employees with last name Sharma: ");
			sharmas.stream().forEach(System.out::println);
			System.out.println();
			
			// 4. Sort Employees
			sql = "SELECT * FROM EMPLOYEE2 ORDER BY salary";
			NativeQuery<Employee> nq4 = session.createNativeQuery(sql, Employee.class);
			List<Employee> sorted = nq4.getResultList();
			System.out.println("Employees sorted by salary: ");
			sorted.stream().forEach(System.out::println);
			System.out.println();
			
			// 5. Salary Aggregation
			sql = "SELECT SUM(salary), AVG(salary) FROM EMPLOYEE2";
			NativeQuery nq5 = session.createNativeQuery(sql);
			Object[] aggregated = (Object[]) nq5.getSingleResult();
			
			System.out.println("Total of salaries: " + aggregated[0] + " | Average salary: " + aggregated[1]);
			
		}
	}
}
