package com.ma.dto;

import java.util.List;

import com.ma.entity.Show;

import lombok.Data;

@Data
public class TheaterResponseDto {
	
	private String theaterName;
	private String theaterLocation;
	private Integer therateCapacity;
	private String theaterScreenType;
	
	private List<Show> show;

}
