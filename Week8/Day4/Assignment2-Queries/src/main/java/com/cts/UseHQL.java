package com.cts;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.cts.persistence.HibernateUtil;

public class UseHQL {

	public static void main(String[] args) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			// 1. Display All Employees
			List<Employee> allEmployees = session
					.createQuery("FROM Employee", Employee.class)
					.getResultList();

			System.out.println("All Employees:");
			for (Employee employee : allEmployees) {
				System.out.println(employee);
			}

			// 2. Find Employees by Salary (greater than 40000)
			Query<Employee> salaryQuery = session.createQuery(
					"FROM Employee WHERE salary > :salary", Employee.class);
			salaryQuery.setParameter("salary", 40000.0);
			List<Employee> employeesWithHigherSalary = salaryQuery.getResultList();

			System.out.println("\nEmployees with salary greater than 40000:");
			for (Employee employee : employeesWithHigherSalary) {
				System.out.println(employee);
			}

			// 3. Find Employee by First Name (Rahul)
			Query<Employee> nameQuery = session.createQuery(
					"FROM Employee WHERE firstName = :firstName", Employee.class);
			nameQuery.setParameter("firstName", "Rahul");
			List<Employee> rahulEmployees = nameQuery.getResultList();

			System.out.println("\nEmployees with first name Rahul:");
			for (Employee employee : rahulEmployees) {
				System.out.println(employee);
			}

			// 4. Sort Employees by Salary in Descending Order
			List<Employee> employeesBySalary = session
					.createQuery("FROM Employee ORDER BY salary DESC", Employee.class)
					.getResultList();

			System.out.println("\nEmployees sorted by salary (descending):");
			for (Employee employee : employeesBySalary) {
				System.out.println(employee);
			}

			// 5. Salary Aggregation
			Query<Object[]> aggregationQuery = session.createQuery(
					"SELECT MAX(salary), MIN(salary), AVG(salary) FROM Employee",
					Object[].class);
			Object[] salaryAggregation = aggregationQuery.getSingleResult();

			System.out.println("\nSalary Aggregation:");
			System.out.println("Maximum Salary: " + salaryAggregation[0]);
			System.out.println("Minimum Salary: " + salaryAggregation[1]);
			System.out.println("Average Salary: " + salaryAggregation[2]);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}