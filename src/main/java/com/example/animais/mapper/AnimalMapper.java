package com.example.animais.mapper;

import com.example.animais.model.Animal;
import com.example.animais.model.dto.AnimalDTO;

public class AnimalMapper {

    public static AnimalDTO toDTO(Animal animal) {
        return new AnimalDTO(
                animal.getNome(),
                animal.getEspecie(),
                animal.getIdade()
        );
    }

    public static Animal toEntity(AnimalDTO dto) {
        Animal animal = new Animal();
        animal.setNome(dto.getNome());
        animal.setEspecie(dto.getEspecie());
        animal.setIdade(dto.getIdade());
        return animal;
    }
}
