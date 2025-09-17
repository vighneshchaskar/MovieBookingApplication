package com.ma.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.ma.entity.Show;
import com.ma.entity.User;
import com.ma.enums.BookingStatus;

import lombok.Data;

@Data
public class BookingResponseDto {
	
	private Integer numberOfSeats;
	private LocalDateTime bookingTime;
	private Double price;
	private BookingStatus bookingStatus;
	private List<String> seatNumbers;
	private User user ;
	private Show show ;

}
