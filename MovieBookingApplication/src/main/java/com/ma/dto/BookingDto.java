package com.ma.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.ma.enums.BookingStatus;

import lombok.Data;

@Data
public class BookingDto {

	private Integer numberOfSeats;
	//private LocalDateTime bookingTime;
	//private Double price;
	//private BookingStatus bookingStatus;
	private List<String> seatNumbers;
	private Long userId;
	private Long showId;

}
