package homework3;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Configuration
@Component
public class JavaConfig {
	
	@Bean
	public Air air() {
		return new Air();
	}
	
	@Bean
	public Water water() {
		return new Water();
	}
	
	@Bean
	public Road road() {
		return new Road();
	}
	
	@Bean
	public Transport transport() {
		Transport t = new Transport();
		t.transportBy = water();
		return t;
	}

}
