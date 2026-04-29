package Di;

public class Kfc implements Iburgers {
	public Double price;

	public boolean place(Double price) {
		System.out.println("Chicken Burger from KFC for Price : "+ price);
		return true;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Kfc() {
		System.out.println("Kfc Bean created");
	}
	
	

}
