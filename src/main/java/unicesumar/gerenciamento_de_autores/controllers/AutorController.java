package unicesumar.gerenciamento_de_autores.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import unicesumar.gerenciamento_de_autores.models.AutorModel;
import unicesumar.gerenciamento_de_autores.services.AutorService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(path = "/autores")
public class AutorController {

    @Autowired
    private AutorService autorService;

    @PostMapping
    public ResponseEntity<AutorModel> criarAutor(@RequestBody AutorModel autorModel) {
        AutorModel request = autorService.criarAutor(autorModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/autors/{id}").buildAndExpand(request.getId()).toUri();
        return ResponseEntity.created(uri).body(request);
    }

    @GetMapping
    public ResponseEntity<List<AutorModel>> listarAutors() {
        List<AutorModel> resquest = autorService.listarAutores();
        return ResponseEntity.ok().body(resquest);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<AutorModel> listarAutorPorId(@PathVariable Long id) {
        AutorModel request = autorService.listarAutorPorId(id);
        return ResponseEntity.ok().body(request);
    }

    @DeleteMapping(path="/{id}")
    public ResponseEntity<Void> deletarAutorPorId(@PathVariable Long id) {
        autorService.deletarAutorPorId(id);
        return ResponseEntity.noContent().build();
    }
}