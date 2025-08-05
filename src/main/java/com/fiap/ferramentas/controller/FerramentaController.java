package com.fiap.ferramentas.controller;

import com.fiap.ferramentas.model.Ferramenta;
import com.fiap.ferramentas.service.FerramentaService;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/ferramentas") // Define o endpoint base: localhost:8081/ferramentas
public class FerramentaController {

    private final FerramentaService service;

    public FerramentaController(FerramentaService service) {
        this.service = service;
    }

    // --- READ ALL (GET ALL) ---
    @GetMapping
    public ResponseEntity<List<EntityModel<Ferramenta>>> getAllFerramentas() {
        List<EntityModel<Ferramenta>> ferramentas = service.findAll()
                .stream()
                .map(ferramenta -> toHateoas(ferramenta))
                .collect(Collectors.toList());

        return ResponseEntity.ok(ferramentas);
    }

    // --- READ BY ID (GET ONE) ---
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Ferramenta>> getFerramentaById(@PathVariable Long id) {
        return service.findById(id)
                .map(ferramenta -> ResponseEntity.ok(toHateoas(ferramenta)))
                .orElse(ResponseEntity.notFound().build());
    }

    // --- CREATE (POST) ---
    @PostMapping
    public ResponseEntity<EntityModel<Ferramenta>> createFerramenta(@RequestBody Ferramenta ferramenta) {
        Ferramenta saved = service.save(ferramenta);
        EntityModel<Ferramenta> resource = toHateoas(saved);

        return ResponseEntity
                .created(resource.getRequiredLink(IanaLinkRelations.SELF).toUri())
                .body(resource);
    }

    // --- UPDATE (PUT) ---
    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<Ferramenta>> updateFerramenta(@PathVariable Long id, @RequestBody Ferramenta ferramenta) {
        if (!service.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        ferramenta.setId(id);
        Ferramenta updated = service.save(ferramenta);
        return ResponseEntity.ok(toHateoas(updated));
    }

    // --- DELETE ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFerramenta(@PathVariable Long id) {
        if (!service.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // --- Método para adicionar links HATEOAS ---
    private EntityModel<Ferramenta> toHateoas(Ferramenta ferramenta) {
        EntityModel<Ferramenta> resource = EntityModel.of(ferramenta);

        Link selfLink = WebMvcLinkBuilder.linkTo(
                WebMvcLinkBuilder.methodOn(FerramentaController.class).getFerramentaById(ferramenta.getId())
        ).withSelfRel();

        Link allLink = WebMvcLinkBuilder.linkTo(
                WebMvcLinkBuilder.methodOn(FerramentaController.class).getAllFerramentas()
        ).withRel("all-ferramentas");

        resource.add(selfLink, allLink);

        return resource;
    }
}
