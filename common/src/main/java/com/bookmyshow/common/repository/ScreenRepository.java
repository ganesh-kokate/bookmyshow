package com.bookmyshow.common.repository;

import com.bookmyshow.common.models.Screen;
import com.bookmyshow.common.models.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ScreenRepository extends JpaRepository<Screen, String> {
    Optional<Screen> findByTheaterIdAndScreenName(
            String theaterId,
            String screenName
    );

    @Query(
            "SELECT s.screenName FROM Screen s WHERE s.theater.id = :theaterId"
    )
    List<String> getScreensByTheaterId(@Param("theaterId") String theaterId);

    @Query(
            "SELECT m.title FROM Movie m"
    )
    List<String> getMovies();
}
