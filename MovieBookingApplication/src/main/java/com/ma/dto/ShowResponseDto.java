package com.ma.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.ma.entity.Booking;
import com.ma.entity.Movie;
import com.ma.entity.Theater;

import lombok.Data;

@Data
public class ShowResponseDto {

	private LocalDateTime showTime;
	private Double price;
	private Movie movie;
	private Theater theater;

	private List<Booking> bookings;

}
