class JavaApplication{
	public static void execution(){
		Engine engine = new Engine(1200.0, 8, 2000);

		MediaPlayer mediaPlayer = new MediaPlayer("Boat", "India", 15200);

		//Dependency Injection - Constructor
		Car car = new Car("Hyundai-Creata", "White", "India", 1450000.000, engine);

		car.displayCarInfo();
		car.getEngine().displayEngineInfo();

		//Dependency/Object Injection  - Setter Method
		car.setMediaPlayer(mediaPlayer);  
		
		car.getMediaPlayer().displayMediaPlayerInfo();
	}
}