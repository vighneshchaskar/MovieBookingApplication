package com.ma.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ma.dto.MovieDto;
import com.ma.dto.MovieResponseDto;
import com.ma.service.MovieService;

@RestController
@RequestMapping("/movies")
public class MovieController {

	@Autowired
	private MovieService movieService ;
	
	
	@PostMapping("/addmovie")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<MovieResponseDto> addMovie(@RequestBody MovieDto movieDto){
		
		return movieService.addMovie(movieDto);
	}
	
	@GetMapping("/getallmovies")
	public ResponseEntity<List<MovieResponseDto>> getAllMovies(){
		
		return movieService.getAllMovies();
		
	}
	
	@GetMapping("/getallmoviesbygenre")
	public ResponseEntity<List<MovieResponseDto>> getAllMovieBYGenre(@RequestParam String genre){
		
		return movieService.getAllMoviesByGenre(genre);
	}
	
	
	@GetMapping("/getallmoviesbylanguage")
	public ResponseEntity<List<MovieResponseDto>> getAllMovieBYLanguage(@RequestParam String language){
		
		return movieService.getAllMoviesByLanguage(language);
	}
	
	
	
	@GetMapping("/getmoviesbytitle")
	public ResponseEntity<MovieResponseDto> getMovieBYTitle(@RequestParam String title ){
		
		return movieService.getMovieByTitle(title);
	}
	
	
	@PutMapping("/updatemovie/{id}")
	@PreAuthorize("haseRole('ADMIN')")
	public ResponseEntity<MovieResponseDto> updateMovie(@PathVariable Long id , @RequestBody MovieDto movieDto){
		
		return movieService.updateMovie(id,movieDto);
	}
	
	
	@DeleteMapping("/deletemovie/{id}")
	@PreAuthorize("haseRole('ADMIN')")
	public ResponseEntity<String> deleteMovie(@PathVariable Long id ){
		
		return movieService.deleteMovie(id);
	}
}
