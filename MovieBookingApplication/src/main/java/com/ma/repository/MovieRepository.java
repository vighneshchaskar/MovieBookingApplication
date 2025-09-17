package com.ma.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ma.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {

	public List<Movie> findByGenre(String genre);

	public List<Movie> findByLanguage(String language);

	public Optional<Movie> findByName(String title);

	
}
