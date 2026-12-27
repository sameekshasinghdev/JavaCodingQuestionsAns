package dailyPractice;

import java.util.Objects;

public class Employeeee {

	int id;
	//String name;
	
	public Employeeee(int id) {
		super();
		this.id = id;
		//this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

//	public String getName() {
//		return name;
//	}

//	public void setName(String name) {
//		this.name = name;
//	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
		//return 1;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employeeee other = (Employeeee) obj;
		return id == other.id ;
	}

	@Override
	public String toString() {
		return "Employeeee [id=" + id + "]";
	}
	
	
	

}
