package com.PokemonController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.PokemonEntity.PokemonEntity;
import com.PokemonService.PokemonService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pokemons")
public class PokemonController {

    private final PokemonService service;

    public PokemonController(PokemonService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<PokemonEntity>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PokemonEntity> buscarPorId(@PathVariable Long id) {
        PokemonEntity pokemon = service.buscarPorId(id);
        return (pokemon != null)
                ? ResponseEntity.ok(pokemon)
                : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<PokemonEntity> criarPokemon(@RequestBody @Valid PokemonEntity pokemon) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.salvar(pokemon));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PokemonEntity> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid PokemonEntity pokemon) {

        PokemonEntity atualizado = service.pokemonAtualizado(id, pokemon);

        return (atualizado != null)
                ? ResponseEntity.ok(atualizado)
                : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {
        boolean deletado = service.excluir(id);

        return (deletado)
                ? ResponseEntity.ok("Pokémon apagado com sucesso!")
                : ResponseEntity.notFound().build();
    }
}