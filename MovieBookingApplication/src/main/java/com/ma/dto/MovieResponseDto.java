package com.ma.dto;

import java.time.LocalDate;
import java.util.List;

import com.ma.entity.Show;

import lombok.Data;

@Data
public class MovieResponseDto {

	private String name;
	private String description;
	private String genre;
	private Integer duration;
	private String language;
	
	private LocalDate releaseDate;
	
	
	private List<Show> show;

}
