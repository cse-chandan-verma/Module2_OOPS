class JavaApplication{
	public static void execution(){
		Student student = new Student(1, "Chandan", "cse.chandan.verma@gmail.com", 6284923788l);
		student.displayStudentInfo();

		Project project = new Project(1, "E-Commerce", "Java Based Web Application");

		//Student will create a new project
		student.createProject(project);

		//Student will read the existing project
		student.readProject();

		// Student will update the existing prjoect
		student.updateProject(1, "Airline Service System", "JavaScript based web Application");

		//Student will delete the existing project
		student.deleteProject(1);
	}
}