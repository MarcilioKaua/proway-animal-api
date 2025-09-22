package com.example.animais.controller;

import com.example.animais.exception.AnimalNaoEncontradoException;
import com.example.animais.model.Animal;
import com.example.animais.model.dto.AnimalDTO;
import com.example.animais.service.AnimalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/animais")
public class AnimalController {

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @GetMapping
    public List<AnimalDTO> getAll() {
        return animalService.getAll();
    }

    @GetMapping("/{id}")
    public AnimalDTO getById(@PathVariable Long id) {
        return animalService.getById(id)
                .orElseThrow(() -> new AnimalNaoEncontradoException("Animal não encontrado"));
    }

    @PostMapping
    public AnimalDTO create(@RequestBody AnimalDTO animalDTO) {
        return animalService.create(animalDTO);
    }

    @PutMapping("/{id}")
    public AnimalDTO update(@PathVariable Long id, @RequestBody AnimalDTO AnimalDTO) {
        return animalService.update(id, AnimalDTO);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        animalService.delete(id);
    }

    @GetMapping("/especie/{especie}")
    public List<AnimalDTO> getByEspecie(@PathVariable String especie) {
        return animalService.getByEspecie(especie);
    }

    @GetMapping("/idade-maior-que/{idade}")
    public List<AnimalDTO> getByIdadeMaiorQue(@PathVariable int idade) {
        return animalService.getByIdadeMaiorQue(idade);
    }
}
