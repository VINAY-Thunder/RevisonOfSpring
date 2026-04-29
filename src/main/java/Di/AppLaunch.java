package Di;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppLaunch {

	public static void main(String[] args) {
		ApplicationContext container = new ClassPathXmlApplicationContext("applicationConfig.xml");
		Burger burgers = container.getBean(Burger.class);
		burgers.personNeedBurger(120.3);
		
	}
}
