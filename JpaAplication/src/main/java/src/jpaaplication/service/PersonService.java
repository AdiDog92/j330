package src.jpaaplication.service;

import src.jpaaplication.model.dto.PersonDto;

import java.util.Optional;
import java.util.stream.Stream;

public interface PersonService {

	Stream<PersonDto> getAllPersons();

	Optional<PersonDto> getPersonById(Long personId);

	Optional<PersonDto> createPerson(PersonDto personDto);

	boolean deletePerson(Long personId);

	Stream<PersonDto> searchPersonByParam(String clientName, String type, String address);

	Optional<PersonDto> updatePerson(Long personId, PersonDto personDto);
}
