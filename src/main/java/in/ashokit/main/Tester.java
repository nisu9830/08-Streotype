package in.ashokit.main;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.ashokit.config.AppConfig;
import in.ashokit.service.MovieService;

public class Tester {

	public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		MovieService ms = context.getBean(MovieService.class);
		
		List<String> lst = ms.fetchEnglishMovies(2023);
		
		System.out.println(lst);
	}

}

