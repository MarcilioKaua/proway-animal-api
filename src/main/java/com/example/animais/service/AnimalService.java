package com.example.animais.service;

import com.example.animais.mapper.AnimalMapper;
import com.example.animais.model.Animal;
import com.example.animais.model.dto.AnimalDTO;
import com.example.animais.repository.AnimalRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AnimalService {
    private final AnimalRepository animalRepository;

    public AnimalService(AnimalRepository repository) {
        this.animalRepository = repository;
    }

    public List<AnimalDTO> getAll() {
        return animalRepository.findAll()
                .stream()
                .map(AnimalMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<AnimalDTO> getById(Long id) {
        return animalRepository.findById(id).map(AnimalMapper::toDTO);
    }

    public AnimalDTO create(AnimalDTO animalDTO) {
        Animal animal = AnimalMapper.toEntity(animalDTO);
        animal = animalRepository.save(animal);
        return AnimalMapper.toDTO(animal);
    }

    public AnimalDTO update(Long id, AnimalDTO animalDTO) {
        return animalRepository.findById(id).map(animalSalvo -> {
            animalSalvo.setNome(animalDTO.getNome());
            animalSalvo.setEspecie(animalDTO.getEspecie());
            animalSalvo.setIdade(animalDTO.getIdade());
            animalSalvo = animalRepository.save(animalSalvo);
            return AnimalMapper.toDTO(animalSalvo);
        }).orElseThrow(() -> new RuntimeException("Animal não encontrado"));
    }

    public void delete(Long id) {
        animalRepository.deleteById(id);
    }

    public List<AnimalDTO> getByEspecie(String especie) {
        return animalRepository.findByEspecie(especie)
                .stream()
                .map(AnimalMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<AnimalDTO> getByIdadeMaiorQue(int idade) {
        return animalRepository.findByIdadeGreaterThan(idade)
                .stream()
                .map(AnimalMapper::toDTO)
                .collect(Collectors.toList());
    }
}
