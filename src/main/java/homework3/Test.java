package homework3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Test {
	
	public static void main(String[] arags) {
		
//		// DI using constructor
//		Transport t1 = new Transport(new Air());
//		t1.journey();
//		
//		// DI using field level injection
//		Transport t2 = new Transport();
//		t2.transportBy = new Water();
//		t2.journey();
//		
//		// DI using setter method injection
//		Transport t3 = new Transport();
//		t3.setTransport(new Road());
//		t3.journey();
		
		// create IOC container
		ApplicationContext context = new AnnotationConfigApplicationContext(JavaConfig.class);
		context.getBean(Transport.class).journey();
		
		System.out.println("Amma");
		
	}

}
