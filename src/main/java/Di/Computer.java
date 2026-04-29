package Di;

class Processor {
	public void processor1() {
		System.out.println("Intel processor 1");
	}
	
	public void ryzen() {
		System.out.println("Ryzen processor 1");
	}
}

public class Computer { 
//	Now Computer HAS-A Processor as a member variable
	private Processor chip; // chip = new Processor();
	
// 	Constructor	Injection (Recommended)
	public Computer(Processor chip) {
		this.chip = chip;
	}

// 	Setter Injection	
	public void setChip(Processor chip) {
		this.chip = chip;
	}
	
	public void start() {
		chip.processor1();
	}

	public static void main(String[] args) {		
		Computer com1 = new Computer(new Processor());
//		Computer com1 = new Computer();
		com1.setChip(new Processor());
		com1.start();
		
	}
	
//	Refers Notes
	
}
