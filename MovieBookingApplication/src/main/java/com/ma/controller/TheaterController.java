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

import com.ma.dto.TheaterDto;
import com.ma.dto.TheaterResponseDto;
import com.ma.service.TheaterService;

@RestController
@RequestMapping("/theater")
public class TheaterController {
	
	@Autowired
	private TheaterService theaterService;
	
	@PostMapping("/addtheater")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<TheaterResponseDto> addTheater(@RequestBody TheaterDto theaterDto) {
		return theaterService.addTheater(theaterDto);
	}
	
	@GetMapping("/gettheatebylocation")
	public ResponseEntity<List<TheaterResponseDto>> getTheaterByLocation(@RequestParam String location){
		return theaterService.getTheaterByLocation(location);
	}
	
	@PutMapping("/updatetheater/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<TheaterResponseDto> updateTheater( @PathVariable Long id,@RequestBody TheaterDto theaterDto) {
		return theaterService.updateTheater(id,theaterDto);
	}
	
	
	@DeleteMapping("/deletetheate/{id}")
	public ResponseEntity<String> deleteTheater(@PathVariable Long id){
		return theaterService.deleteTheater(id);
	}
	

	
}
