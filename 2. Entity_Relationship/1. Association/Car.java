public class Car{
	private String brand;
	private String color;
	private String make;
	private double price;

	//Car HAS-A Engine
	private Engine engine;

	public Car(String brand, String color, String make, double price, Engine engine){
		this.brand = brand;
		this.color = color;
		this.make = make;
		this.price = price;
		this.engine = engine;
	}
	
	//Car HAS-A Media Player
	private MediaPlayer mediaPlayer;

	public String getBrand(){
		return brand;
	}

	public String getColor(){
		return color;
	}

	public void setColor(){
		this.color = color;
	}

	public String getMake(){
		return make;
	}

	public double getPrice(){
		return price;
	}

	public void setPrice(double price){
		this.price = price;
	}

	//Read Only
	public Engine getEngine(){
		return engine;
	}
	
	//Read Only
	public MediaPlayer getMediaPlayer(){
		return mediaPlayer;
	}

	//Write Only
	public void setMediaPlayer(MediaPlayer mediaPlayer){
		this.mediaPlayer = mediaPlayer;
	}

	public void displayCarInfo(){
		System.out.println("Car Details\n--------------");
		System.out.println("Brand Name: "+getBrand());
		System.out.println("Make: "+getMake());
		System.out.println("Color: "+getColor());
		System.out.println("Price: "+getPrice());
		System.out.println();
	}
}