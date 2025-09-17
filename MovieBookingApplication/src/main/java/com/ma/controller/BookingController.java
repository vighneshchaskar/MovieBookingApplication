package com.ma.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ma.dto.BookingDto;
import com.ma.dto.BookingResponseDto;
import com.ma.enums.BookingStatus;
import com.ma.service.BookingService;


@RestController
@RequestMapping("/bookings")
public class BookingController {
	
	@Autowired
	private BookingService bookingService;
	
	@PostMapping("/createbooking")
	public ResponseEntity<BookingResponseDto> createBooking(@RequestBody BookingDto bookingDto){
		return bookingService.createBooking(bookingDto);
	}
	
	
	@GetMapping("/getuserbookings/{userId}")
	public ResponseEntity<List<BookingResponseDto>> getUserBookings(@PathVariable Long userId) {
		return bookingService.getUserBooking(userId);
	}
	
	
	@GetMapping("/getshowbookings/{showId}")
	public ResponseEntity<List<BookingResponseDto>> getShowBookings(@PathVariable Long showId) {
		return bookingService.getShowBooking(showId);
	}
	
	@PutMapping("{bookingId}/confirm")
	public ResponseEntity<BookingResponseDto> confirmBooking(@PathVariable Long bookingId){
		return bookingService.confirmBooking(bookingId);
	}
	
	@PutMapping("{bookingId}/cancle")
	public ResponseEntity<BookingResponseDto> cancleBooking(@PathVariable Long bookingId){
		return bookingService.cancelBooking(bookingId);
	}
	
	@GetMapping("/getbookingbystatus/{bookingStatus}")
	public ResponseEntity<List<BookingResponseDto>>getBookingByStatus(@PathVariable BookingStatus bookingStatus){
		return bookingService.getBookingByStatus(bookingStatus);
	}
	
	
	
	
	
	
	
}
