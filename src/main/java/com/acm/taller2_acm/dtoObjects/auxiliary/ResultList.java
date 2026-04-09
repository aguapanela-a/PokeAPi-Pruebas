package com.acm.taller2_acm.dtoObjects.auxiliary;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ResultList(List<PokemonListDTO> results) {
}
