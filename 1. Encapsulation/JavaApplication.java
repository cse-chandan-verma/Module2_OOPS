class JavaApplication{
	public static void execution(){
		Student s = new Student();

		// Indirect read operation - safe
		System.out.println(s.getId());
		System.out.println(s.getName());

		s.setId(1);
		s.setName("Chandan");

		// Indirect read operation - safe 
		System.out.println(s.getId());
		System.out.println(s.getName());
	}
}

//Direct read operation - unsafe
// s.id = 1;
// s.name = "Chandan"