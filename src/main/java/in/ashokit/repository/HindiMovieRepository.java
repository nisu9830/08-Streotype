package in.ashokit.repository;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

@Repository
@Primary
public class HindiMovieRepository implements MovieRepository {
	@Autowired
	@Qualifier(value = "hindiMap")
	Map<Integer, List<String>> moviesMap;

	@Override
	public List<String> findMoviesByYear(int year) {
		return moviesMap.get(year);
	}
}

