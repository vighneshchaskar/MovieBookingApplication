package com.ma.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ma.dto.TheaterDto;
import com.ma.dto.TheaterResponseDto;
import com.ma.entity.Theater;
import com.ma.repository.TheaterRepository;

@Service
public class TheaterService {

	@Autowired
	private TheaterRepository theaterRepository;

	public ResponseEntity<TheaterResponseDto> addTheater(TheaterDto theaterDto) {

		Theater theater = new Theater();

		BeanUtils.copyProperties(theaterDto, theater);

		theaterRepository.save(theater);

		TheaterResponseDto theaterResponseDto = new TheaterResponseDto();
		BeanUtils.copyProperties(theater, theaterResponseDto);
		
		return ResponseEntity.ok(theaterResponseDto);
	}

	public ResponseEntity<List<TheaterResponseDto>> getTheaterByLocation(String location) {

		List<Theater> theaters = theaterRepository.findByTheaterLocation(location);

		if (theaters.isEmpty()) {

			throw new RuntimeException("there is no theater for location" + location);

		}

		List<TheaterResponseDto> listTheaterResponseDto = new ArrayList<>();

		for (Theater theater : theaters) {

			TheaterResponseDto theaterResponseDto = new TheaterResponseDto();

			BeanUtils.copyProperties(theater, theaterResponseDto);
			listTheaterResponseDto.add(theaterResponseDto);

		}

		return ResponseEntity.ok(listTheaterResponseDto);
	}

	public ResponseEntity<TheaterResponseDto> updateTheater(Long id, TheaterDto theaterDto) {
		
		Theater theater = theaterRepository.findById(id).orElseThrow(()-> new RuntimeException("theater with not found with id" + id));
		
		BeanUtils.copyProperties(theaterDto, theater);
		theaterRepository.save(theater);
		
		TheaterResponseDto theaterResponseDto = new TheaterResponseDto();
		BeanUtils.copyProperties(theater, theaterResponseDto);
		
		return ResponseEntity.ok(theaterResponseDto);
	}

	public ResponseEntity<String> deleteTheater(Long id) {
		// TODO Auto-generated method stub
		Theater theater = theaterRepository.findById(id).orElseThrow(()-> new RuntimeException("theater with not found with id" + id));
		
		theaterRepository.delete(theater);
		
		return ResponseEntity.ok("theater delete sucessfully");
	}
}
