package src.jpaaplication.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import src.jpaaplication.model.dto.PersonDto;
import src.jpaaplication.service.PersonService;

import java.util.List;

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
	public ResponseEntity<PersonDto> createPerson(
				@Valid @RequestBody PersonDto personDto
	) {

		log.info("Получен запрос на создание клиента");

		return personService.createPerson(personDto)
						.map(ResponseEntity::ok)
						.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping(value = "/delete/{personId}")
	public ResponseEntity<Boolean> deletePerson(
					@PathVariable Long personId
	) {
		log.info("Получен запрос на удаление пользователя с id={}", personId);

		return personService.deletePerson(personId)
						? ResponseEntity.noContent().build()
						: ResponseEntity.notFound().build();
	}

	@PutMapping(value = "/update/{personId}")
	public ResponseEntity<PersonDto> updatePerson(
					@PathVariable Long personId,
					@Valid @RequestBody PersonDto personDto
	) {
		return personService.updatePerson(personId, personDto)
						.map(ResponseEntity::ok)
						.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping(value = "/search")
	public ResponseEntity<List<PersonDto>> searchPersonByParam(
					@RequestParam(value = "client_name", required = false) String clientName,
					@RequestParam(value = "type", required = false) String type,
					@RequestParam(value = "address", required = false) String address
	) {
		log.info("Получен запрос на поиск клиентов: clientName={}, type={}, address={}", clientName, type, address);

		return ResponseEntity.ok(personService.searchPersonByParam(clientName, type, address).toList());
	}

}
