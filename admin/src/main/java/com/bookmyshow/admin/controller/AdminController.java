package com.bookmyshow.admin.controller;

import com.bookmyshow.admin.service.AdminService;
import com.bookmyshow.common.models.AddShowRequest;
import com.bookmyshow.common.models.Shows;
import com.bookmyshow.movie.service.ShowService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
@Log4j2
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/getscreens")
    public List<String> getScreensByTheaterId() {
        log.info("Fetching screens for theater in admin service");
        return adminService.getScreensByTheaterId();
    }

    @GetMapping("/getmovies")
    public List<String> getMoviesByTTheaterId() {
        log.info("Fetching movies in admin service");
        try {
            return adminService.getMovies();
        } catch (Exception e) {
            log.error("Error occurred while fetching movies in admin service: ", e);
            throw e;    
        }
    }

    @PostMapping("/add")
    public ResponseEntity<Shows> addShow(
            @RequestBody AddShowRequest request) {

        Shows show = adminService.creatShow(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(show);
    }


}
