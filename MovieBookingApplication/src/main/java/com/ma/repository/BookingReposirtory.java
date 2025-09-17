package com.ma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ma.entity.Booking;
import com.ma.enums.BookingStatus;

public interface BookingReposirtory extends JpaRepository<Booking,Long>{

	List<Booking> findByUserId(Long userId);

	List<Booking> findByShowId(Long showId);

	List<Booking> findByBookingStatus(BookingStatus bookingStatus);

}
