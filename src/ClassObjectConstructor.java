
class CarClassFeatures{
								// class is defining the feature ex: it should have color, weight, fuelcapacity which is every car had
	String name;
	String color;
	int weight;
	int fuelcapacity;

	CarClassFeatures(String name, String color, int weight, int fuelcapacity)    // constructor it should have same name as class name
	{	
		
		this.color = color;
		this.name = name;
		this.weight = weight;
		this.fuelcapacity = fuelcapacity;
		
		System.out.println("Are you ready!!!!!!");
	}
	
CarClassFeatures(CarClassFeatures lambo) {
		this.color = lambo.color;
	}

public void StartCar()			
{
	System.out.println("Starting the car");
}

public void SportMode()
{
	System.out.println("Sport mode is activated");
}

public void StopCar()
{
	System.out.println("Stopping the car");
}

}
public class ClassObjectConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CarClassFeatures lambo = new CarClassFeatures("Pagani","white", 220, 25); // created object for the class CarClassFeatures ex : providing functionalities 
	/*	lambo.color = "Orange";
		lambo.name = "Lamborghini";
		lambo.weight = 100;
		lambo.fuelcapacity = 22; */
		System.out.println(" "+ lambo.color);
		
	//	CarClassFeatures pagani = new CarClassFeatures(lambo);
		
		lambo.StartCar();
		lambo.StopCar();
		lambo.SportMode();
			
	}

}
