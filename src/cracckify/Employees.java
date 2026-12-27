package cracckify;


import java.time.LocalDate;

public final class Employees {

    private final int id;
    private final String name;
    private final String email;
    private final String department;
    private final String designation;
    private final double salary;
    private final String city;
    private final String state;
    private final String country;
    private final String phone;
    private final String manager;
    private final LocalDate joiningDate;

    private Employees(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
        this.department = builder.department;
        this.designation = builder.designation;
        this.salary = builder.salary;
        this.city = builder.city;
        this.state = builder.state;
        this.country = builder.country;
        this.phone = builder.phone;
        this.manager = builder.manager;
        this.joiningDate = builder.joiningDate;
    }

    public static Builder builder(int id, String name) {
        return new Builder(id, name);
    }
  
    public static class Builder {

    	private final int id;
    	private final String name;

    	private String email;
    	private String department;
    	private String designation;
    	private double salary;
    	private String city;
    	private String state;
    	private String country;
    	private String phone;
    	private String manager;
    	private LocalDate joiningDate;

    	public Builder(int id, String name) {
    		this.id = id;
    		this.name = name;
    	}

    	public Builder email(String email) {
    		this.email = email;
    		return this;
    	}

    	public Builder department(String department) {
    		this.department = department;
    		return this;
    	}

    	public Builder designation(String designation) {
    		this.designation = designation;
    		return this;
    	}

    	public Builder salary(double salary) {
    		this.salary = salary;
    		return this;
    	}

    	public Builder city(String city) {
    		this.city = city;
    		return this;
    	}

    	public Builder state(String state) {
    		this.state = state;
    		return this;
    	}

    	public Builder country(String country) {
    		this.country = country;
    		return this;
    	}

    	public Builder phone(String phone) {
    		this.phone = phone;
    		return this;
    	}

    	public Builder manager(String manager) {
    		this.manager = manager;
    		return this;
    	}

    	public Builder joiningDate(LocalDate joiningDate) {
    		this.joiningDate = joiningDate;
    		return this;
    	}

    	public Employees build() {

    		if (id <= 0) {
    			throw new IllegalArgumentException("Invalid employee ID");
    		}

    		if (name == null || name.isBlank()) {
    			throw new IllegalArgumentException("Name is required");
    		}

    		if (salary < 0) {
    			throw new IllegalArgumentException("Salary cannot be negative");
    		}

    		return new Employees(this);
    	}

    }

    	public int getId() {
    		return id;
    	}

    	public String getName() {
    		return name;
    	}

    	@Override
    	public String toString() {
    		return "Employees{" + "id=" + id + ", name='" + name + '\'' + ", email='" + email + '\'' + ", department='"
    				+ department + '\'' + ", designation='" + designation + '\'' + ", salary=" + salary + ", city='" + city
    				+ '\'' + ", state='" + state + '\'' + ", country='" + country + '\'' + ", phone='" + phone + '\''
    				+ ", manager='" + manager + '\'' + ", joiningDate=" + joiningDate + '}';
    	}
    }