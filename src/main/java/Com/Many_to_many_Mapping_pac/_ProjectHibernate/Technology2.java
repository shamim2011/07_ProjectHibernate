package Com.Many_to_many_Mapping_pac._ProjectHibernate;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Technology2 {
	@Id
	int t_id;
	String t_name;
	@ManyToMany
	List<SoftwareEng2> soft;
	public Technology2() {
		super();
		
	}
	public Technology2(int t_id, String t_name, List<SoftwareEng2> soft) {
		super();
		this.t_id = t_id;
		this.t_name = t_name;
		this.soft = soft;
	}
	public int getT_id() {
		return t_id;
	}
	public void setT_id(int t_id) {
		this.t_id = t_id;
	}
	public String getT_name() {
		return t_name;
	}
	public void setT_name(String t_name) {
		this.t_name = t_name;
	}
	public List<SoftwareEng2> getSoft() {
		return soft;
	}
	public void setSoft(List<SoftwareEng2> soft) {
		this.soft = soft;
	}
	@Override
	public String toString() {
		return "Technology2 [t_id=" + t_id + ", t_name=" + t_name + ", soft=" + soft + "]";
	}
	
}

