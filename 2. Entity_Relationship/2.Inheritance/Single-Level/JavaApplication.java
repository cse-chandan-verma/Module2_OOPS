class JavaApplication {
	public static void execution() {
		SoftwareTrainer st = new SoftwareTrainer();
		st.id = 1;
		st.name = "Chandan";

		st.displaySoftwareTrainerInfo();

		st.entry();
		st.login();
		st.shortBreak();
		st.meeting();
		st.longBreak();

		st.task();
		st.reverseKT();

		st.logout();
		st.exit();
		// System.out.println(Super.sv);
		// Super.sm();

		// Super sr = new Super();
		// System.out.println(sr.nsv);
		// sr.nsm();

		// System.out.println();

		// System.out.println(Sub.sv);
		// Sub.sm();

		// Sub sb = new Sub();
		// System.out.println(sb.nsv);
		// sb.nsm();
	}
}