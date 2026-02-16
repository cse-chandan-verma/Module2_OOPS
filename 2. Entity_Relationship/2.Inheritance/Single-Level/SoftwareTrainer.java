class SoftwareTrainer extends Employee {
	String desgnation;
	double salary;
	double incentive;
	String role;

	static String department;
	static String branch;
	static String company;
	static {
		department = "Software Trainer";
		branch = "Jalandhar";
		company = "Capgemini";
		city = "Amritsar";
		state = "Punjab";
		country = "India";
	}

	public void task() {
		System.out.println("Training the trainee's");
	}

	public void reverseKT(){
		System.out.println("Explanation about latest Software Development and Testing tools and Technologies.");
	}

	public void displaySoftwareTrainerInfo(){
		System.out.println("Software Trainer Info\n--------------------");
		System.out.println("Id : " + id);
		System.out.println("Name : " + name);
		System.out.println("Mail Id : " + mailId);
		System.out.println("Contact Number : " + contactNumber);
		System.out.println("Department : " + department);
		System.out.println("Branch : " + branch);
		System.out.println("Company : " + company);
		System.out.println("Desgnation : " + desgnation);
		System.out.println("Salary : " + salary);
		System.out.println("Role : " + role);
		System.out.println("Incentive : " + incentive);
		System.out.println();
	}
}