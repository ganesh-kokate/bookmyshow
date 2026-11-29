package com.bookmyshow.admin.service;

import com.bookmyshow.common.models.AddShowRequest;
import com.bookmyshow.common.models.Movie;
import com.bookmyshow.common.models.Screen;
import com.bookmyshow.common.models.Shows;
import com.bookmyshow.common.repository.MovieRepository;
import com.bookmyshow.common.repository.ScreenRepository;
import com.bookmyshow.common.repository.ShowRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Log4j2
public class AdminService {

    private final ScreenRepository screenRepository;
    private final MovieRepository movieRepository;
    private final ShowRepository showsRepository;


    public List<String> getScreensByTheaterId() {
        //TODO change logic with spring security
        String theaterId = "TH001";
        return screenRepository.getScreensByTheaterId(theaterId);
    }

    public List<String> getMovies() {
        return screenRepository.getMovies();
    }

    public Shows creatShow(AddShowRequest request)
    {

        Movie movie = movieRepository.findByTitle(request.movieName());

        // TODO: Later these will come from SecurityContext.
        String theaterId = "TH010";
        String screenName = request.screenName();

        Screen screen = screenRepository
                .findByTheaterIdAndScreenName(theaterId, screenName).orElseThrow(() -> new RuntimeException("Screen not found"));;

        LocalDateTime endTime = request.startTime()
                .plusMinutes(movie.getDuration());

        String showId = generateShowId();

        Shows show = Shows.builder()
                .showId(showId)
                .movie(movie)
                .screen(screen)
                .startTime(request.startTime())
                .endTime(endTime)
                .build();

        return showsRepository.save(show);
    }

    private String generateShowId() {
        return "SHOW" + System.currentTimeMillis();
    }

}
