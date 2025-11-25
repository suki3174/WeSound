package wesound.wesound;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "wesound.wesound.Entities")
public class WesoundApplication {

	public static void main(String[] args) {
		SpringApplication.run(WesoundApplication.class, args);
	}
	
	public void run(String... args) throws Exception {
	}
}
