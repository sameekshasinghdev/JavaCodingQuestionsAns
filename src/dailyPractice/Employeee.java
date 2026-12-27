package dailyPractice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Employeee {

	private final int id;
	private final String name;
	private final List<String> skills;

//	public Employeee(int id, String name, List<String> skills) {
//
//		this.id = id;
//		this.name = name;
//		this.skills = Collections.unmodifiableList(new ArrayList<>(skills));
//	}

	public Employeee(int id, String name, List<String> skills) {

		this.id = id;
		this.name = name;
		this.skills = Collections.unmodifiableList(skills);
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public List<String> getSkills() {
		return skills;
	}
}