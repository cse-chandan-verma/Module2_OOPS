public class Engine{
	private double cc;
	private int cylinderCount;
	private int hp;

	public Engine(double cc, int cylinderCount, int hp){
		this.cc = cc;
		this.cylinderCount = cylinderCount;
		this.hp = hp;
	}

	public double getCC(){
		return cc;
	}

	public int getCylinderCount(){
		return cylinderCount;
	}

	public int getHp(){
		return hp;
	}

	public void displayEngineInfo(){
		System.out.println("Engine Details\n-----------------");
		System.out.println("CC: "+getCC());
		System.out.println("Cylinder Count: "+getCylinderCount());
		System.out.println("Horse Power: "+getHp());
		System.out.println();
	}
}