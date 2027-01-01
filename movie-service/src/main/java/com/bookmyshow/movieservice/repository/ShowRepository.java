package com.bookmyshow.movieservice.repository;

import com.bookmyshow.movieservice.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByMovieIdOrderByShowTime(Long movieId);

    /**
     * Apply the filters in the database instead of loading every show
     * @param city
     * @param genre
     * @return
     */
    @Query("""
            SELECT s FROM 
                  Show s
                  JOIN FETCH s.movie m
                  JOIN FETCH s.theatre t
                  WHERE (:city IS NULL OR LOWER(t.city) = LOWER(:city))
                   AND (:genre IS NULL OR LOWER(m.genre) = LOWER(:genre))
                  ORDER BY s.showTime
            """)
    List<Show> searchShows(@Param("city") String city, @Param("genre") String genre);
}
