class JavaApplication {
	public static void execution() {
		// System.out.println(BasicCalculator.addition(5, 10));
		// System.out.println(BasicCalculator.addition(5, 10, 20));
		// System.out.println(BasicCalculator.addition(5.5, 10.10));
		// System.out.println(BasicCalculator.addition(5.5, 10.10, 20.20));

		Instagram insta1 = new Instagram();
		insta1.login("Chandan", "chandan123");

		Instagram insta2 = new Instagram();
		insta2.login("chandan_v03", "asdkfjla" , "sdlfj");

		Instagram insta3 = new Instagram();
		insta3.login(1234569874l, 159753);

		Instagram insta4 = new Instagram();
		insta4.login("chandan000vrma@gmail.com", 123434);

		Student s1 = new Student("Rani", "1/1/2001", 'F');
		s1.displayStudentInfo();

		Student s2 = new Student("Raja", "2/2/2004", 'M', "raja@gmail.com");
		s2.displayStudentInfo();

		Student s3 = new Student("Chandan", "3/3/2003", 'M', "cse.chandan.verma@gmail.com", 685943686586l );
		s3.displayStudentInfo();


	}
}