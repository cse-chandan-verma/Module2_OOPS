class Employee{
	int id;
	String name;
	String mailId;
	long contactNumber;
	static String city;
	static String state;
	static String country;

	public static void entry(){
		System.out.println("Employee can enter into the campus");
	}

	public static void  login() {
		System.out.println("Employee login into the office");
	}

	public static void shortBreak() {
		System.out.println("Employee went for short break");
	}

	public static void meeting(){
		System.out.println("Employee is in the meeting");
	}

	public static void longBreak(){
		System.out.println("Employe went for lunch");
	}

	public static void logout(){
		System.out.println("Employee log out from the office");
	}

	public static void exit(){
		System.out.println("Employee exit from the campus");
	}
}