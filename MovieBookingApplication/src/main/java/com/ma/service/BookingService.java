package com.ma.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ma.dto.BookingDto;
import com.ma.dto.BookingResponseDto;
import com.ma.entity.Booking;
import com.ma.entity.Show;
import com.ma.entity.User;
import com.ma.enums.BookingStatus;
import com.ma.repository.BookingReposirtory;
import com.ma.repository.ShowRepository;
import com.ma.repository.UserRepository;

@Service
public class BookingService {

	@Autowired
	private BookingReposirtory bookingReposirtory;

	@Autowired
	private ShowRepository showRepository;

	@Autowired
	private UserRepository userRepository;

	public ResponseEntity<BookingResponseDto> createBooking(BookingDto bookingDto) {

		Show show = showRepository.findById(bookingDto.getShowId())
				.orElseThrow(() -> new RuntimeException("show not found"));

		if (!isSeatsAvailable(show.getId(), bookingDto.getNumberOfSeats())) {
			throw new RuntimeException("Not enough seats");

		}

		//
		if (bookingDto.getSeatNumbers().size() != bookingDto.getNumberOfSeats()) {
			throw new RuntimeException("Total of seats Numbers and number of seats must be equal");

		}

		validateDuplicateSeats(show.getId(), bookingDto.getSeatNumbers());

		User user = userRepository.findById(bookingDto.getUserId())
				.orElseThrow(() -> new RuntimeException("User not Found"));

		Booking booking = new Booking();
		booking.setUser(user);
		booking.setShow(show);
		booking.setNumberOfSeats(bookingDto.getNumberOfSeats());
		booking.setSeatNumbers(bookingDto.getSeatNumbers());
		booking.setPrice(calculateTotalAmount(show.getPrice(), bookingDto.getNumberOfSeats()));
		booking.setBookingTime(LocalDateTime.now());
		booking.setBookingStatus(BookingStatus.PENDING);

		bookingReposirtory.save(booking);

		BookingResponseDto dto = new BookingResponseDto();
	    BeanUtils.copyProperties(booking, dto);

	    return ResponseEntity.ok(dto);
	}

	public ResponseEntity<List<BookingResponseDto>> getUserBooking(Long userId) {
		
		List<Booking>  bookingList= bookingReposirtory.findByUserId(userId);
		
		if(bookingList.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found for user id: " + userId);
        }

		return ResponseEntity.ok(responseList(bookingList));
	}

	public ResponseEntity<List<BookingResponseDto>> getShowBooking(Long showId) {
		List<Booking>  bookingList= bookingReposirtory.findByShowId(showId);
		
		if(bookingList.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found for show id: " + showId);
        }

		return ResponseEntity.ok(responseList(bookingList));
	}

	
	public ResponseEntity<BookingResponseDto> confirmBooking(Long bookingId) {
		// TODO Auto-generated method stub
		
		Booking  booking= bookingReposirtory.findById(bookingId).orElseThrow(()->new RuntimeException("booking not found"));
		
		if(booking.getBookingStatus() != BookingStatus.PENDING) {
			throw new RuntimeException("booking is not in pending state");
		}
		
		booking.setBookingStatus(BookingStatus.CONFIRMED);
		
		bookingReposirtory.save(booking);
		
		BookingResponseDto dto = new BookingResponseDto();
		BeanUtils.copyProperties(booking, dto);
		
		return ResponseEntity.ok(dto);
	}
	
	
	
	public ResponseEntity<BookingResponseDto> cancelBooking(Long bookingId) {

	    Booking booking = bookingReposirtory.findById(bookingId)
	            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));

	    validateCancellation(booking);

	    booking.setBookingStatus(BookingStatus.CANCELED);
	    bookingReposirtory.save(booking);

	    BookingResponseDto dto = new BookingResponseDto();
	    BeanUtils.copyProperties(booking, dto);

	    return ResponseEntity.ok(dto);
	}
	
	
	
	
	public ResponseEntity<List<BookingResponseDto>> getBookingByStatus(BookingStatus bookingStatus) {
		
		List<Booking>  bookingList= bookingReposirtory.findByBookingStatus(bookingStatus);
		
		if(bookingList.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found for booking status : " + bookingStatus);
        }

		return ResponseEntity.ok(responseList(bookingList));
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	// ----------------- Userfull methods -----------------

	private boolean isSeatsAvailable(Long showId, Integer numberOfSeats) {
		Show show = showRepository.findById(showId).orElseThrow(() -> new RuntimeException("show not found"));

		int bookingSeats = show.getBookings().stream()
				.filter(booking -> booking.getBookingStatus() != BookingStatus.CANCELED)
				.mapToInt(Booking::getNumberOfSeats).sum();
		return (show.getTheater().getTherateCapacity() - bookingSeats) >= numberOfSeats;
	}

	private void validateDuplicateSeats(Long showId, List<String> seatNumbers) {

		Show show = showRepository.findById(showId).orElseThrow(() -> new RuntimeException("Show not found"));

		// Collect all occupied seats (excluding cancelled bookings)
		Set<String> occupiedSeats = show.getBookings().stream()
				.filter(bb -> bb.getBookingStatus() != BookingStatus.CANCELED)
				.flatMap(bb -> bb.getSeatNumbers().stream()) // assuming seatNumbers is a List<String>
				.collect(Collectors.toSet());

		// Check if any requested seats are already occupied
		List<String> duplicateSeats = seatNumbers.stream().filter(occupiedSeats::contains).collect(Collectors.toList());

		if (!duplicateSeats.isEmpty()) {
			throw new RuntimeException("Seats are already booked: " + duplicateSeats);
		}
	}

	private Double calculateTotalAmount(Double price, Integer numberOfSeats) {
		return price * numberOfSeats;
	}

	
	
	
	
	
	private void validateCancellation(Booking booking) {
	    LocalDateTime showTime = booking.getShow().getShowTime();
	    LocalDateTime deadlineTime = showTime.minusHours(2);

	    if (LocalDateTime.now().isAfter(deadlineTime)) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot cancel booking. Deadline passed.");
	    }

	    if (booking.getBookingStatus() == BookingStatus.CANCELED) {
	        throw new ResponseStatusException(HttpStatus.CONFLICT, "Booking already cancelled.");
	    }

	    if (booking.getBookingStatus() != BookingStatus.CONFIRMED) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only confirmed bookings can be cancelled.");
	    }
	}
	
	
	
	// ----------------- Helper methods -----------------

	private List<BookingResponseDto> responseList(List<Booking> bookingList) {
		List<BookingResponseDto> bookingResponseDtoList = new ArrayList<>();
		for (Booking booking : bookingList) {
			BookingResponseDto dto = new BookingResponseDto();
			BeanUtils.copyProperties(booking, dto);
			bookingResponseDtoList.add(dto);
		}
		return bookingResponseDtoList;
	}

	
	

	
	
	
	
	
	
	
	
	
	

}
