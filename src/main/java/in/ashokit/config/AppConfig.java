package in.ashokit.config;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(value = "in.ashokit")
public class AppConfig {

	@Bean
	public Map<Integer, List<String>>  hindiMap() {
		
		Map<Integer, List<String>> hindiMoviesMap = new HashMap<>();
		hindiMoviesMap.put(2023, List.of("Pathaan", "Jawan", "Selfiee", "Adipurush"));
		hindiMoviesMap.put(2024, List.of("Yodha", "Santhosh", "Maidaan"));
		hindiMoviesMap.put(2025, List.of("Chavaa", "Maalik", "War2" ));
		return hindiMoviesMap;
	}
	
	@Bean
	public Map<Integer, List<String>>  englishMap() {
		
		Map<Integer, List<String>> englishMoviesMap = new HashMap<>();
		englishMoviesMap.put(2023, List.of("Barbie", "Opennheimer", "The Flash"));
		englishMoviesMap.put(2024, List.of("Kraven the Hunter", "Moana 2"));
		englishMoviesMap.put(2025, List.of("Avatar", "Superman"));
		return englishMoviesMap;
		
	}
}

