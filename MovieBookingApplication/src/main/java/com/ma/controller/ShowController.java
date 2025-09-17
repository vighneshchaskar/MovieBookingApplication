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
import org.springframework.web.bind.annotation.RestController;

import com.ma.dto.ShowDto;
import com.ma.dto.ShowResponseDto;
import com.ma.service.ShowService;


@RestController
@RequestMapping("/show")
public class ShowController {
	
	@Autowired
	private ShowService showService;
	
	@PostMapping("/createshow")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<ShowResponseDto> createShow(@RequestBody ShowDto showDto ) {
		return showService.createShow(showDto);
		
	}
	
	
	@GetMapping("/getallshows")
	public ResponseEntity<List<ShowResponseDto>> getAllShows(){
		
		return showService.getAllShows();
	}
	
	@GetMapping("/getallshowsbymovie/{movieId}")
	public ResponseEntity<List<ShowResponseDto>> getAllShowsByMovie(@PathVariable Long movieId){
		
		return showService.getAllShowsByMovie(movieId);
	}
	
	@GetMapping("/getallshowsbytheate/{theaterId}")
	public ResponseEntity<List<ShowResponseDto>> getAllShowsByTheater(@PathVariable Long theaterId){
		
		return showService.getAllShowsByTheater(theaterId);
	}
	
	@PutMapping("/updateshow/{id}")
    public ResponseEntity<ShowResponseDto> updateShow(@PathVariable Long id, @RequestBody ShowDto showDto){
    	
    	return showService.updateShow(id,showDto);
    }
	
	@DeleteMapping("/deleteshow/{id}")
	public ResponseEntity<String> deleteShow(@PathVariable Long id){
		return showService.deleteShow(id);
	}
}
