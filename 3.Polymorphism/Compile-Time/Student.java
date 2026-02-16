class Student {
	String name;
	String mailId;
	String dob;
	long contactNumber;
	char gender;

	Student(String name, String dob, char gender) {
		this.name = name;
		this.dob = dob;
		this.gender = gender;
	}

	Student(String name, String dob, char gender, String mailId) {
		// this.name = name; 
		// this.dob = dob;
		// this.gender = gender;
		this(name, dob, gender);
		this.mailId = mailId;
	}

	Student(String name, String dob, char gender, String mailId, long contactNumber) {
		this(name, dob, gender, mailId);
		this.contactNumber = contactNumber;
	}

	public void displayStudentInfo(){
		System.out.println("Student Info ");
		System.out.println("------------");
		System.out.println("Name : " + name);
		System.out.println("DOB : " +dob);
		System.out.println("Gender : " + gender);
		System.out.println("Mail Id : " + mailId);
		System.out.println("Contact Number : " + contactNumber);
		System.out.println();
	}
}