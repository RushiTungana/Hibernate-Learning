package com.demo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Client {
	public static void main(String[] args) {
		EntityManagerFactory factory= Persistence.createEntityManagerFactory("rushi");
		EntityManager entity=factory.createEntityManager();
//		try
//		{
			entity.getTransaction().begin();
			
//			Employee emp=new Employee(100,"Rudrakesav",75000,"Vizag");
//			entity.persist(emp);
//			System.out.println("Data inserted Succesfully");
			
			Employee fetched=entity.find(Employee.class,100);
			System.out.println(fetched);
//		}
//		catch()
			
//		{}
//			
			
			entity.getTransaction().commit();
	}
		
	

	
	

}
