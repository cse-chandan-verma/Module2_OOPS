class JavaApplication {
	public static void execution() {
		// System.out.println(SuperInterface.c);

		// SuperInterface.sm();

		// System.out.println(SubConcreteClass.c);
		// SubConcreteClass subConcreteClass = new SubConcreteClass();
		// subConcreteClass.nsm();

		// Concrete c = new Concrete();
		// c.nsm1();
		// c.nsm2();

		// NoteBook notebook = new NoteBook();
		// notebook.write();

		// TextBook textbook = new TextBook();
		// textbook.read();

		Instagram insta = new Instagram();
		insta.open();
		insta.signUp();
		insta.signIn();
		insta.signOut();
		insta.close();
		System.out.println();

		Facebook facebook = new Facebook();
		facebook.open();
		facebook.signUp();
		facebook.signIn();
		facebook.signOut();
		facebook.close();
	}
}