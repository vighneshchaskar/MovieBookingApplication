package com.ma.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ma.dto.ShowDto;
import com.ma.dto.ShowResponseDto;
import com.ma.entity.Movie;
import com.ma.entity.Show;
import com.ma.entity.Theater;
import com.ma.repository.MovieRepository;
import com.ma.repository.ShowRepository;
import com.ma.repository.TheaterRepository;
@Service
public class ShowService {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private TheaterRepository theaterRepository;

    public ResponseEntity<ShowResponseDto> createShow(ShowDto showDto) {
    	 Movie movie = movieRepository.findById(showDto.getMovieId())
                 .orElseThrow(() -> new RuntimeException("No movie found for id " + showDto.getMovieId()));

         Theater theater = theaterRepository.findById(showDto.getTheaterId())
                 .orElseThrow(() -> new RuntimeException("No theater found for id " + showDto.getTheaterId()));

         Show show = new Show();
         BeanUtils.copyProperties(showDto, show);
         show.setMovie(movie);
         show.setTheater(theater);

         showRepository.save(show);
         ShowResponseDto showResponseDto = new ShowResponseDto();
         BeanUtils.copyProperties(show, showResponseDto);

         return ResponseEntity.ok(showResponseDto);
    }

    public ResponseEntity<List<ShowResponseDto>> getAllShows() {
        List<Show> showList = showRepository.findAll();
        List<ShowResponseDto> showResponseDtoList = responseList(showList);
        return new ResponseEntity<>(showResponseDtoList, HttpStatus.OK);
    }

    public ResponseEntity<List<ShowResponseDto>> getAllShowsByMovie(Long movieId) {
        List<Show> showList = showRepository.findByMovieId(movieId);

        if (showList.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Shows not found for movie id: " + movieId);
        }

        return ResponseEntity.ok(responseList(showList));
    }

    public ResponseEntity<List<ShowResponseDto>> getAllShowsByTheater(Long theaterId) {
        List<Show> showList = showRepository.findByTheaterId(theaterId);

        if (showList.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Shows not found for theater id: " + theaterId);
        }

        return ResponseEntity.ok(responseList(showList));
    }

    public ResponseEntity<ShowResponseDto> updateShow(Long id, ShowDto showDto) {
        Show show = showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No show found for id " + id));

        Movie movie = movieRepository.findById(showDto.getMovieId())
                .orElseThrow(() -> new RuntimeException("No movie found for id " + showDto.getMovieId()));

        Theater theater = theaterRepository.findById(showDto.getTheaterId())
                .orElseThrow(() -> new RuntimeException("No theater found for id " + showDto.getTheaterId()));

        BeanUtils.copyProperties(showDto, show);
        show.setMovie(movie);
        show.setTheater(theater);

        showRepository.save(show);

        ShowResponseDto showResponseDto = new ShowResponseDto();
        BeanUtils.copyProperties(show, showResponseDto);

        return ResponseEntity.ok(showResponseDto);
    }

    public ResponseEntity<String> deleteShow(Long id) {
        Show show = showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No show found for id " + id));

        if (!show.getBookings().isEmpty()) {
            throw new RuntimeException("Can't delete show with existing bookings");
        }

        showRepository.deleteById(id);
        return ResponseEntity.ok("Deleted successfully");
    }

    // ----------------- Helper methods -----------------

    private List<ShowResponseDto> responseList(List<Show> showList) {
        List<ShowResponseDto> showResponseDtoList = new ArrayList<>();
        for (Show show : showList) {
            ShowResponseDto dto = new ShowResponseDto();
            BeanUtils.copyProperties(show, dto);
            showResponseDtoList.add(dto);
        }
        return showResponseDtoList;
    }
}
