class Sub extends Super {
	public String nsv = "Sub";
	public void nsm(){
		System.out.println("nsm() of Sub class");
	}

	public void displaySuperInfo() {
		System.out.println("Display Super class Info");
		System.out.println(super.nsv);
		super.nsm();
		System.out.println();
	}

	public void displaySubInfo() {
		System.out.println("Display Sub class Info");
		System.out.println(this.nsv);
		this.nsm();
	}
}
