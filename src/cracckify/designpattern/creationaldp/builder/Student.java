package cracckify.designpattern.creationaldp.builder;

public class Student {

    Long id;
    String firstName;
    String lastName;
    String email;
    String phoneNumber;
    String address;
    double cgpa;

    private Student(StudentBuilder studentBuilder) {
        this.id = studentBuilder.id;
        this.firstName = studentBuilder.firstName;
        this.lastName = studentBuilder.lastName;
        this.email = studentBuilder.email;
        this.phoneNumber = studentBuilder.phoneNumber;
        this.address = studentBuilder.address;
        this.cgpa = studentBuilder.cgpa;
    }

    public static class StudentBuilder {

        Long id;
        String firstName;
        String lastName;
        String email;
        String phoneNumber;
        String address;
        double cgpa;

        public StudentBuilder setId(Long id) {
            this.id = id;
            return this;
        }
        
        public StudentBuilder(double cgpa) {

            if (!Double.isFinite(cgpa) || cgpa < 2.0 || cgpa > 10.0) {
                throw new IllegalArgumentException(
                    "CGPA must be between 2.0 and 10.0"
                );
            }

            this.cgpa = cgpa;
        }
        
        public StudentBuilder setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public StudentBuilder setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public StudentBuilder setEmail(String email) {
            this.email = email;
            return this;
        }

        public StudentBuilder setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public StudentBuilder setAddress(String address) {
            this.address = address;
            return this;
        }

		

        public Student build() {
            return new Student(this);
        }

		
    }
    @Override
	public String toString() {
		return "StudentBuilder [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", email="
				+ email + ", phoneNumber=" + phoneNumber + ", address=" + address + ", cgpa=" + cgpa + "]";
	}
}
