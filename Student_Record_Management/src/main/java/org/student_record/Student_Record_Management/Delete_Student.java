package org.student_record.Student_Record_Management;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.student_record.Student_Record_Management.entity.Students;
import org.student_record.Student_Record_Management.utility.HibernateUtility;

public class Delete_Student {
	public void deleteStudent() {
		SessionFactory factory=HibernateUtility.getsessionfactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter student id");
		int id=sc.nextInt();
		Students s=new Students();
		session.remove(s);
		transaction.commit();
		session.close();
		
	}
	

}
