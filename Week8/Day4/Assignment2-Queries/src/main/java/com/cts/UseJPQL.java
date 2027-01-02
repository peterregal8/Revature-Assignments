package com.cts;

import java.util.List;

import org.hibernate.Session;

import com.cts.persistence.HibernateUtil;

public class UseJPQL {

	public static void main(String[] args) {
		
		try (Session session = HibernateUtil.getSessionFactory().openSession();) {
			
			// 1. Display All Employees
			String jpql = "SELECT e FROM Employee e";
			
			List<Employee> emps1 = session
					.createQuery(jpql, Employee.class)
					.getResultList();
			
			System.out.println("\nAll employees: ");
			emps1.stream().forEach(System.out::println);
			
			// 2. Find Employees by Salary Range
			jpql = "SELECT e FROM Employee e WHERE salary >= :lowSalary AND salary <= :highSalary";
			
			List<Employee> emps2 = session
					.createQuery(jpql, Employee.class)
					.setParameter("lowSalary", 30000.00)
					.setParameter("highSalary", 60000.00)
					.getResultList();
			
			System.out.println("\nEmployees betweeen salary range: ");
			emps2.stream().forEach(System.out::println);
			
			
			// 3. Search by Name
			jpql = "SELECT e FROM Employee e WHERE e.firstName LIKE 'A%'";
			List<Employee> emps3 = session
					.createQuery(jpql, Employee.class)
					.getResultList();
			
			System.out.println("\nEmployees with name starting with A: ");
			emps3.stream().forEach(System.out::println);
			
			
			// 4. Count Employees
			jpql = "SELECT COUNT(e.id) FROM Employee e";
			long result = session.createQuery(jpql, Long.class)
					.getSingleResult();
			System.out.println("\nNumber of employees: " + result);
			
			
			// 5. Retrieve Specific Columns
			jpql = "SELECT e.firstName, e.salary FROM Employee e";
			List<Object[]> columns = session.createQuery(jpql, Object[].class)
					.getResultList();
			columns.stream().
				forEach((c) -> System.out.println("First name: " + c[0] + " | Salary: " + c[1]));
			
		}
	}
}
