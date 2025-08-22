package Com.Many_to_many_Mapping_pac._ProjectHibernate;


import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class SoftwareEng2 {
	@Id
	int id;
	String name;
	int age;
	@ManyToMany
	List<Technology2> tech;
	public SoftwareEng2() {
		super();
		// TODO Auto-generated constructor stub
	}
	public SoftwareEng2(int id, String name, int age, List<Technology2> tech) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.tech = tech;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public List<Technology2> getTech() {
		return tech;
	}
	public void setTech(List<Technology2> tech) {
		this.tech = tech;
	}
	@Override
	public String toString() {
		return "SoftwareEng2 [id=" + id + ", name=" + name + ", age=" + age + ", tech=" + tech + "]";
	}
	
	
}
