package com.PokemonService;

import java.util.List;

import org.springframework.stereotype.Service;

import com.PokemonEntity.PokemonEntity;
import com.PokemonRepository.PokemonRepository;

@Service
public class PokemonService {

    private final PokemonRepository pokemonRepository;

    public PokemonService(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }

    public PokemonEntity salvar(PokemonEntity pokemon) {
        return pokemonRepository.save(pokemon);
    }

    public List<PokemonEntity> listarTodos() {
        return pokemonRepository.findAll();
    }

    public PokemonEntity buscarPorId(Long id) {
        return pokemonRepository.findById(id).orElse(null);
    }

    public PokemonEntity pokemonAtualizado(Long id, PokemonEntity pokemon) {
        return pokemonRepository.findById(id)
                .map(existente -> {
                    pokemon.setId(id);
                    return pokemonRepository.save(pokemon);
                })
                .orElse(null);
    }

    public boolean excluir(Long id) {
        if (pokemonRepository.existsById(id)) {
            pokemonRepository.deleteById(id);
            return true;
        }
        return false;
    }
}