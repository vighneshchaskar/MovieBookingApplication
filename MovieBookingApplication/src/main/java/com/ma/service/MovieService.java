package com.ma.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ma.dto.MovieDto;
import com.ma.dto.MovieResponseDto;
import com.ma.entity.Movie;
import com.ma.repository.MovieRepository;

@Service
public class MovieService {

	@Autowired
	private MovieRepository movieRepository;

	public ResponseEntity<MovieResponseDto> addMovie(MovieDto movieDto) {

		Movie movie = new Movie();

		BeanUtils.copyProperties(movieDto, movie);

		movieRepository.save(movie);
		MovieResponseDto movieResponseDto = new MovieResponseDto();
		BeanUtils.copyProperties(movie, movieResponseDto);
		return ResponseEntity.ok(movieResponseDto);

	}

	public ResponseEntity<List<MovieResponseDto>> getAllMovies() {

		List<Movie> moviesList = movieRepository.findAll();

		List<MovieResponseDto> movieResponseDtoList = new ArrayList<>();

		for (Movie movie : moviesList) {

			MovieResponseDto movieResponseDto = new MovieResponseDto();
			BeanUtils.copyProperties(movie, movieResponseDto);

			movieResponseDtoList.add(movieResponseDto);
		}

		return new ResponseEntity<List<MovieResponseDto>>(movieResponseDtoList, HttpStatus.OK);
	}

	public ResponseEntity<List<MovieResponseDto>> getAllMoviesByGenre(String genre) {

		List<Movie> moviesList = movieRepository.findByGenre(genre);

		if (moviesList.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No movies found by genre: " + genre);
		}

		List<MovieResponseDto> movieResponseDtoList = new ArrayList<>();

		for (Movie movie : moviesList) {

			MovieResponseDto movieResponseDto = new MovieResponseDto();
			BeanUtils.copyProperties(movie, movieResponseDto);

			movieResponseDtoList.add(movieResponseDto);
		}

		return ResponseEntity.ok(movieResponseDtoList);
	}

	public ResponseEntity<List<MovieResponseDto>> getAllMoviesByLanguage(String language) {

		List<Movie> moviesList = movieRepository.findByLanguage(language);

		if (moviesList.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No movies found by language: " + language);
		}

		List<MovieResponseDto> movieResponseDtoList = new ArrayList<>();

		for (Movie movie : moviesList) {

			MovieResponseDto movieResponseDto = new MovieResponseDto();
			BeanUtils.copyProperties(movie, movieResponseDto);

			movieResponseDtoList.add(movieResponseDto);
		}

		return ResponseEntity.ok(movieResponseDtoList);

	}

	public ResponseEntity<MovieResponseDto> getMovieByTitle(String title) {

		Movie movie = movieRepository.findByName(title)
				.orElseThrow(() -> new RuntimeException("No movies found by title:" + title));

		MovieResponseDto movieResponseDto = new MovieResponseDto();
		BeanUtils.copyProperties(movie, movieResponseDto);

		return ResponseEntity.ok(movieResponseDto);
	}

	public ResponseEntity<MovieResponseDto> updateMovie(Long id, MovieDto movieDto) {
		
		Movie movie = movieRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("No movies found by id:" + id));
		
		BeanUtils.copyProperties(movieDto, movie);
		movieRepository.save(movie);
		
		MovieResponseDto movieResponseDto = new MovieResponseDto();
		BeanUtils.copyProperties(movie, movieResponseDto);
		
		

		return ResponseEntity.ok(movieResponseDto);
		

	}

	public ResponseEntity<String> deleteMovie(Long id) {
		// TODO Auto-generated method stub
		
		movieRepository.findById(id).orElseThrow(() -> new RuntimeException("No movies found by id:" + id));
		
		movieRepository.deleteById(id);
		
		return ResponseEntity.ok("delete sucessfully");
	}

}
