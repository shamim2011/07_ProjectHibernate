package Com.Many_to_many_Mapping_pac._ProjectHibernate;

import java.util.*;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
	public static void main(String args[]) {
		// Creating objects for Technology
		Technology2 t1=new Technology2();
		Technology2 t2=new Technology2();
		Technology2 t3=new Technology2();
		Technology2 t4=new Technology2();
		// Creating objects for SoftwareEng
		SoftwareEng2 se1=new SoftwareEng2();
		SoftwareEng2 se2=new SoftwareEng2();
		SoftwareEng2 se3=new SoftwareEng2();
		
		// Creating list for assigning for se1(Samim)
		List<Technology2> techlist1=new ArrayList<Technology2>();
		techlist1.add(t1);
		techlist1.add(t2);
		
		// Creating list for assigning for se2(Sumon)
		List<Technology2> techlist2=new ArrayList<Technology2>();
		techlist2.add(t1);
		techlist2.add(t2);
		techlist2.add(t3);
		techlist2.add(t4);
		
		// Creating list for assigning for se3(Saman)
		List<Technology2> techlist3=new ArrayList<Technology2>();
		techlist3.add(t1);
		techlist3.add(t4);
		
		// Creating list for assigning for tech1(Java)
		List<SoftwareEng2> softlist1=new ArrayList<SoftwareEng2>();
		softlist1.add(se1);
		softlist1.add(se2);
		softlist1.add(se3);
		
		// Creating list for assigning for tech2(HTML)
		List<SoftwareEng2> softlist2=new ArrayList<SoftwareEng2>();
		softlist2.add(se1);
		softlist2.add(se2);
		
		// Creating list for assigning for tech3(CSS)
		List<SoftwareEng2> softlist3=new ArrayList<SoftwareEng2>();
		softlist3.add(se2);
		
		// Creating list for assigning for tech4(SQL)
		List<SoftwareEng2> softlist4=new ArrayList<SoftwareEng2>();
		softlist4.add(se2);
		softlist4.add(se3);
		
		// Setting the values to tech1 object
		t1.setT_id(111);
		t1.setT_name("Java");
		t1.setSoft(softlist1);
		// Setting the values to tech2 object
		t2.setT_id(222);
		t2.setT_name("HTML");
		t2.setSoft(softlist2);
		// Setting the values to tech3 object
		t3.setT_id(333);
		t3.setT_name("css");
		t3.setSoft(softlist3);
		// Setting the values to tech4 object
		t4.setT_id(444);
		t4.setT_name("SQL");
		t4.setSoft(softlist4);
		
		// Setting the values to soft object
		se1.setId(1);
		se1.setName("Samim");
		se1.setAge(24);
		se1.setTech(techlist1);
		
		// Setting the values to soft object
		se2.setId(2);
		se2.setName("Sumon");
		se2.setAge(23);
		se2.setTech(techlist2);
				
		// Setting the values to soft object
		se3.setId(3);
		se3.setName("Saman");
		se3.setAge(22);
		se3.setTech(techlist3);
		
		Configuration cfg=new Configuration();
		cfg.configure();
		SessionFactory factory=cfg.buildSessionFactory();
		Session session=factory.openSession();
		Transaction tr=session.beginTransaction();
		
		
		session.save(t1);
		session.save(t2);
		session.save(t3);
		session.save(t4);
		session.save(se1);
		session.save(se2);
		session.save(se3);
	
		tr.commit();
	    System.out.println( "Hello World!" );
	}
}
