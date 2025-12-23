package st_crud.st.crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("st_crud.st.crud.entity")  // ← Add this line
@EnableJpaRepositories("st_crud.st.crud.repository")
public class StCrudApplication {

	public static void main(String[] args) {
		SpringApplication.run(StCrudApplication.class, args);
	}

}
