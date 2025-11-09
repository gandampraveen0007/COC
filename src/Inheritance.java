
class Vehicle //Parent classs
{
	
 
	public void Start()
	{
		System.out.println("Starting the car");
	}

	public void Stop()
	{
		System.out.println("Stopping the car");
	}

}

	class Car extends Vehicle //Child class by using extends
	{
		public void Brake()
		{

		System.out.println("Applying brakes.....");
		}

	}
	
	class Pagani extends Car // grand child inheriting properties of vehicle, car & mode.
	{
		public void Mode()
		{
			System.out.println("Sport mode is activated....");
		}
	}
	
	
public class Inheritance {

	public static void main(String[] args) {
		
		Car AnotherCar = new Car(); // object for child
		Pagani best = new Pagani(); // object for grand child 
		
		
		best.Start();
		best.Mode();
		best.Brake();
		best.Stop();
		
		AnotherCar.Start();
		AnotherCar.Brake();
		AnotherCar.Stop();
	}

}
