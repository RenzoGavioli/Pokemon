package com.PokemonRepository;
import com.PokemonEntity.PokemonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PokemonRepository extends JpaRepository<PokemonEntity, Long> {

}