package Di;

public class MCDonalds implements Iburgers {

	public Double price;

	@Override
	public boolean place(Double price) {
		System.out.println("Mc veggie burger from McDonald's Price : +price");
		return true;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public MCDonalds() {
		System.out.println("McDonald's Bean created");
	}
	
	

}
