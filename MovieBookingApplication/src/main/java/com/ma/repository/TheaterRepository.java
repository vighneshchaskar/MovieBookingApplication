package com.ma.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ma.entity.Theater;

public interface TheaterRepository extends JpaRepository<Theater, Long>{

	List<Theater> findByTheaterLocation(String location);

}
