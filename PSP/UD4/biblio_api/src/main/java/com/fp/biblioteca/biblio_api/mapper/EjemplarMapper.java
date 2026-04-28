package com.fp.biblioteca.biblio_api.mapper;

import com.fp.biblioteca.biblio_api.dto.EjemplarDto;
import com.fp.biblioteca.biblio_api.model.Ejemplar;

import java.util.ArrayList;
import java.util.List;



public class EjemplarMapper {

	public static List<EjemplarDto> toDto(List<Ejemplar> entities) {
		List<EjemplarDto> dtos = new ArrayList<>();
		for (Ejemplar entity : entities) {
			dtos.add(toDto(entity));
		}
		return dtos;
	}

	public static EjemplarDto toDto(Ejemplar entity) {
		EjemplarDto dto = new EjemplarDto(entity.getId(), entity.getNumeroEjemplar(), entity.getEstado());
		return dto;
	}

	public static Ejemplar toEntity(EjemplarDto dto) {
		Ejemplar entity = new Ejemplar();
		entity.setNumeroEjemplar(dto.getNumeroEjemplar());
		entity.setEstado(dto.getEstado());
		return entity;
	}
}