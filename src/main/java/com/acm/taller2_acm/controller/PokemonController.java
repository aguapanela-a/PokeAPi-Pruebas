package com.acm.taller2_acm.controller;

import com.acm.taller2_acm.dtoObjects.auxiliary.PokemonListDTO;
import com.acm.taller2_acm.dtoObjects.model.PokemonDetailDTO;
import com.acm.taller2_acm.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    PokemonService pokemonService;
    @Autowired
    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping("/list")
    public Mono<List<String> > getPokemonNameList() {
        return pokemonService.pokemonNames();
    }

    @GetMapping("/pokemonDetail/{pokemonName}")
    public Mono<PokemonDetailDTO> getPokemonDetail(@PathVariable String pokemonName) {
        return pokemonService.getPokemonDetail(pokemonName);
    }

}
