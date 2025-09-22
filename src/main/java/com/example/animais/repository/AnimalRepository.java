package com.example.animais.repository;

import com.example.animais.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Long> {

    List<Animal> findByEspecie(String especie);

    List<Animal> findByIdadeGreaterThan(int idade);
}
