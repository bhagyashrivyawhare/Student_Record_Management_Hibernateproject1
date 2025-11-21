package org.student_record.Student_Record_Management;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.student_record.Student_Record_Management.entity.Students;
import org.student_record.Student_Record_Management.utility.HibernateUtility;

public class Add_Student_Record {
	public  void addStudent() {
		
		SessionFactory factory=HibernateUtility.getsessionfactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		Students s=new Students();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter student id:");
		s.setId(sc.nextInt());
		System.out.println("Enter student name:");
		s.setName(sc.next());
		System.out.println("Enter student email:");
		s.setEmail(sc.next());
		System.out.println("Enter student course:");
		s.setCourse(sc.next());
		System.out.println("Enter student marks:");
		s.setMarks(sc.nextInt());
	
		session.persist(s);
		transaction.commit();
		session.close();
		
		
		
	}

}
