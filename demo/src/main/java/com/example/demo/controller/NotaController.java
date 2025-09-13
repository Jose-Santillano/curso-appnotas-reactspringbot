package com.example.demo.controller;

import com.example.demo.model.Nota;
import com.example.demo.repository.NotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notas")
@CrossOrigin(origins = "http://localhost:5173") // Para conectar con React
public class NotaController {

    @Autowired
    private NotaRepository notaRepository;

    // Obtener todas las notas
    @GetMapping
    public List<Nota> getAllNotas() {
        return notaRepository.findAll();
    }

    // Crear una nueva nota
    @PostMapping
    public Nota createNota(@RequestBody Nota nota) {
        return notaRepository.save(nota);
    }

    // Actualizar nota de manera simple
    @PutMapping("/{id}")
    public Nota updateNota(@PathVariable Long id, @RequestBody Nota notaDetalles) {
        Optional<Nota> optionalNota = notaRepository.findById(id);
        if (optionalNota.isPresent()) {
            Nota nota = optionalNota.get();
            nota.setTitulo(notaDetalles.getTitulo());
            nota.setDescripcion(notaDetalles.getDescripcion());
            return notaRepository.save(nota);
        } else {
            // Si no se encuentra, retorna null (o podrías retornar un mensaje)
            return null;
        }
    }

    // Eliminar nota de manera simple
    @DeleteMapping("/{id}")
    public String deleteNota(@PathVariable Long id) {
        Optional<Nota> optionalNota = notaRepository.findById(id);
        if (optionalNota.isPresent()) {
            notaRepository.delete(optionalNota.get());
            return "Nota eliminada correctamente";
        } else {
            return "Nota no encontrada";
        }
    }
}
