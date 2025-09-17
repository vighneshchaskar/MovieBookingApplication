package com.ma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ma.entity.Show;

public interface ShowRepository extends JpaRepository<Show, Long> {

	List<Show> findByMovieId(Long movieId);

	List<Show> findByTheaterId(Long theaterId);

}
