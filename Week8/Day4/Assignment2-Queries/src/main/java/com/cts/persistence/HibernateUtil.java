package com.cts.persistence;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateUtil {
	
	private static StandardServiceRegistry registry;
	private static SessionFactory sessionFactory;
	
	public static SessionFactory getSessionFactory() {
		
		// Initializing session factory
		if (sessionFactory == null) {
			try {
				registry = new StandardServiceRegistryBuilder().configure().build();
				
				/**
				 * MetadataSources is a class used to provide Hibernate with information about 
				 * the Java entity classes and their database mappings.
				 * It helps Hibernate understand:
				 * Which Java classes are mapped to database tables.
				 * Which fields are mapped to table columns.
				 * Which classes are annotated with @Entity.
				 * How Java objects should be mapped to database records.
				 */
				MetadataSources metadataSources = new MetadataSources(registry);
				Metadata metadata = metadataSources.getMetadataBuilder().build();
				
				sessionFactory = metadata.getSessionFactoryBuilder().build();
			} catch (Exception e) {
//				StandardServiceRegistryBuilder.destroy(registry);
				shutdown();
			}
		}
		
		return sessionFactory;
	}
	
	public static void shutdown() {
        if (registry != null) {
            StandardServiceRegistryBuilder.destroy(registry);
        }
    }
}
