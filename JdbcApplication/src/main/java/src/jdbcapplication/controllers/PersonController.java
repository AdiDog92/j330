package src.jdbcapplication.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import src.jdbcapplication.model.dto.PersonDto;
import src.jdbcapplication.services.PersonService;

@Slf4j
@RestController
@RequestMapping("/api/persons")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;

    @GetMapping
    public ResponseEntity<List<PersonDto>> findAll() {
        log.info("Получен запрос всех клиентов");
        return ResponseEntity.ok(personService.getAllPersons().toList());
    }

    @GetMapping("/{clientId}")
    public ResponseEntity<PersonDto> getPersonById(@PathVariable Long clientId) {
        log.info("Получен запрос c id клиентa {} ", clientId);
        return personService.getPersonById(clientId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping(value = "/create", consumes = "application/json", produces = "application/json")
    public ResponseEntity<PersonDto> createPerson(@Valid @RequestBody PersonDto personDto) {
        log.info("Получен запрос на создание клиента");
        return personService.createPerson(personDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{personId}")
    public ResponseEntity<Void> deletePerson(@PathVariable Long personId) {
        log.info("Получен запрос на удаление пользователя с id={}", personId);
        return personService.deletePerson(personId)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @PutMapping("/update/{personId}")
    public ResponseEntity<PersonDto> updatePerson(
            @PathVariable Long personId,
            @Valid @RequestBody PersonDto personDto
    ) {
        return personService.updatePerson(personId, personDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<List<PersonDto>> searchPersonByParam(
            @RequestParam(value = "client_name", required = false) String clientName,
            @RequestParam(value = "type", required = false) String type,
            @RequestParam(value = "address", required = false) String address
    ) {
        log.info("Получен запрос на поиск клиентов: clientName={}, type={}, address={}", clientName, type, address);
        return ResponseEntity.ok(personService.searchPersonByParam(clientName, type, address).toList());
    }
}
