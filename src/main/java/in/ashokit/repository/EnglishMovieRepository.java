package in.ashokit.repository;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

@Repository
public class EnglishMovieRepository implements MovieRepository {
	
	@Autowired
	@Qualifier(value = "englishMap")
	Map<Integer, List<String>> moviesMap;

	@Override
	public List<String> findMoviesByYear(int year) {
		return moviesMap.get(year);
	}

}
