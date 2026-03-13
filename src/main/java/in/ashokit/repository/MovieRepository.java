package in.ashokit.repository;

import java.util.List;

public interface MovieRepository {
	
	List<String> findMoviesByYear(int year);

}

