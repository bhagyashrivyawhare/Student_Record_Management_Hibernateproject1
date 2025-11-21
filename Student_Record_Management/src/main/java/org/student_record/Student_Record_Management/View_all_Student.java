package org.student_record.Student_Record_Management;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.student_record.Student_Record_Management.entity.Students;
import org.student_record.Student_Record_Management.utility.HibernateUtility;

public class View_all_Student {
	public void viewStudent() {
	Scanner sc = new Scanner(System.in);
	System.out.println("Press any key to display all students:");
	//sc.nextLine();
	SessionFactory factory=HibernateUtility.getsessionfactory();
	Session session=factory.openSession();
	Transaction transaction=session.beginTransaction();
	List<Students> students = session.createNativeQuery("select * from students", Students.class).getResultList();
	students.stream().forEach(x->System.out.println(x.toString()));
	transaction.commit();
	session.close();
	
            
	

  
}
}
