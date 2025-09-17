package com.ma.dto;

import java.time.LocalDate;

import lombok.Data;


@Data
public class MovieDto {
	
	private String name;
	private String description;
	private String genre;
	private Integer duration;
	private String language;
	
	private LocalDate releaseDate;
}
