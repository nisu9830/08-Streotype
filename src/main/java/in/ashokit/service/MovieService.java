package in.ashokit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import in.ashokit.repository.MovieRepository;

@Service
public class MovieService {
	
	@Autowired
	@Qualifier(value = "englishMovieRepository")
	MovieRepository englishRepository;
	
	@Autowired
//	@Qualifier(value = "hindiMovieRepository")
	MovieRepository hindiRepository;
	
	public List<String> fetchHindiMovies(int year) {
		return hindiRepository.findMoviesByYear(year);
	}
	
	public List<String> fetchEnglishMovies(int year) {
		return englishRepository.findMoviesByYear(year);
	}
}

