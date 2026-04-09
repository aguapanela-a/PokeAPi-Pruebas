package com.acm.taller2_acm.service;

import com.acm.taller2_acm.dtoObjects.auxiliary.PokemonListDTO;
import com.acm.taller2_acm.dtoObjects.auxiliary.ResultList;
import com.acm.taller2_acm.dtoObjects.model.PokemonDetailDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Objects;

@Service
public class PokemonService {

    private final WebClient webClient;
    private static final String BASE_URL = "https://pokeapi.co/api/v2";
    private static final int POKE_LIMIT = 20;

    @Autowired
    public PokemonService(WebClient webClient) {
        this.webClient = webClient;
    }


    //página principal
    private Mono<ResultList> resultList() {
        return webClient.get().
                uri("/pokemon").
                retrieve().
                bodyToMono(ResultList.class);
    }

    //lista de los 10 objetos de "results" (nombres y URLs)
    private Mono<List<PokemonListDTO>> pokemonList() {
        return this.resultList().
                map(cont -> cont.results().stream().limit(POKE_LIMIT).toList());
    }


    public Mono<List<String>> pokemonNames() {
        return this.pokemonList().
                map(pokemonList -> pokemonList.stream().map(PokemonListDTO::name).toList());
    }

    public Mono<PokemonDetailDTO> getPokemonDetail(String pokemonName) {

        return this.getEndpoint(pokemonName).flatMap(
                endpoint -> webClient.get().
                        uri(endpoint).
                        retrieve().
                        bodyToMono(PokemonDetailDTO.class));

    }

    private Mono<String> getPokemonUrl(String pokemonName) {
        return this.pokemonList(). //agarro la lista  de objetos tipo PokemonListDTO
                flatMap(list -> Mono.justOrEmpty( // si al hacer un mapeo a la lista normal y luego un justOrEmpty (para que cree un Mono con el string o uno vacío) estaría haciéndo un Mono (el de justOrEmpty) dentro de otro Mono (mapeo), el flatMap evita eso y solo devuelve un Mono
                list.stream().filter(pokeURL -> pokeURL.name(). //stream a la lista y filtra el objeto PokemonListDTO tal que
                        equalsIgnoreCase(pokemonName)). //su .name sea igual al name ingresado como parámetro
                        findFirst().map(PokemonListDTO::url) //luego agarra el primer objeto que escupe el filtro y lo mapea a su .url
        )).switchIfEmpty(Mono.error(new ResponseStatusException(  //luego al resultado de ese String, si está vacío devuelve un Mono.error
                HttpStatus.NOT_FOUND, "Nikolas carechimba no se encontró el pokemón "+pokemonName  //ejecutando un código de estado HTTP tipo "404 Not Found Pokemon not found!" en formato json para que el front reciba ese "404" y lo ponga lindo
        )));
    }

    private Mono<String> getEndpoint(String name){
        return this.getPokemonUrl(name).map(pokemonURL -> pokemonURL.replace(BASE_URL, ""));
    }
}

//Mono.justOrEmpty(): dado que los métodos de Stream() devuelven objetos "Optional", es decir, puede que el string esté ahí, o puede que no haya nada
//Los Mono no entienden de Optionals, entonces se usa Mono.justOrEmpty() para que sepa "Si hay una URL, creo un Mono con esa URL. Si el Optional está vacío, creo un Mono vacío"