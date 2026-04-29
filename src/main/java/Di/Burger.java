package Di;

//Target class
public class Burger {

	// Instance Variable & Interface Refernce
	private Iburgers iburgers; // iburgers = new Kfc();

	// Invoking the Setter method for DependencyInjection
	public void setIburgers(Iburgers iburgers) {
		this.iburgers = iburgers;
	}

	// Constructor Injection (Recommended)
//	public Burger(Iburgers iburgers) {
//		super();
//		this.iburgers = iburgers;
//		System.out.println("Burger class Object");
//	}
	
	// Default Constructor
	public Burger() {
		System.out.println("Burger Objected");
	}

	public Boolean personNeedBurger(Double amount) {
		if (iburgers.place(amount)) {
			System.out.println("Order is Placed Successfully");
			return true;
		} else {
			System.out.println("Order failed to Place");
			return false;
		}
	}

//	 Has-A relationship :-
//	is exactly what Composition (and its cousin, Aggregation) represents.
//	While inheritance means a class "is a" type of something, 
//	"Has-A" means a class contains or uses another class.

//	Think of it this way:
//	Inheritance (Is-A): A Husky is a Dog. It inherits everything a dog is.
//	Composition (Has-A): A Dog has a Heart. The heart is a separate component that the dog uses to function.

}
