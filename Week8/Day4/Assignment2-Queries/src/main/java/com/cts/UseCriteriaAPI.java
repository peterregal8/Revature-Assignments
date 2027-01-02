package com.cts;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import com.cts.persistence.HibernateUtil;

public class UseCriteriaAPI {
	
	public static void main(String[] args) {
		try (Session session = HibernateUtil.getSessionFactory().openSession();) {
			CriteriaBuilder cb = session.getCriteriaBuilder();
			
			// 1. Display All Employees
			CriteriaQuery<Employee> cq1 = cb.createQuery(Employee.class);
			
			Root<Employee> root = cq1.from(Employee.class);
			cq1.select(root);
			
			List<Employee> emps1 = session.createQuery(cq1).getResultList();
			System.out.println("\nAll employees:");
			emps1.stream().forEach(System.out::println);
			
			// 2. Find High-Paid Employees
			CriteriaQuery<Employee> cq2 = cb.createQuery(Employee.class);
			
			root = cq2.from(Employee.class);
			cq2.select(root).where(cb.gt(root.get("salary"), 50000));
			
			List<Employee> emps2 = session.createQuery(cq2)
					.getResultList();
			System.out.println("\nEmployees with salary over $50000:");
			emps2.stream().forEach(System.out::println);
			
			// 3. Find Employees by Name
			CriteriaQuery<Employee> cq3 = cb.createQuery(Employee.class);
			
			root = cq3.from(Employee.class);
			cq3.select(root).where(cb.equal(root.get("firstName"), "Priya"));
			
			List<Employee> emps3 = session.createQuery(cq3)
					.getResultList();
			System.out.println("\nEmployees with first name Priya:");
			emps3.stream().forEach(System.out::println);
			
			// 4. Sort Employees
			CriteriaQuery<Employee> cq4 = cb.createQuery(Employee.class);
			
			root = cq4.from(Employee.class);
			cq4.select(root).orderBy(cb.desc(root.get("salary")));
			
			List<Employee> emps4 = session.createQuery(cq4).getResultList();
			System.out.println("\nEmployees sorted by salary descending:");
			emps4.stream().forEach(System.out::println);
			
			// 5. Salary Aggregation
			CriteriaQuery<Double> cq5 = cb.createQuery(Double.class);
			
			root = cq5.from(Employee.class);
			cq5.select(cb.avg(root.get("salary")));
			
			double avg = session.createQuery(cq5).getSingleResult();
			
			System.out.println("\nAverage salary: " + avg);
			
		}
	}
}
