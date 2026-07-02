package src.jdbcapplication.services;

import java.util.Optional;
import java.util.stream.Stream;

import src.jdbcapplication.model.dto.PersonDto;

public interface PersonService {

    Stream<PersonDto> getAllPersons();

    Optional<PersonDto> getPersonById(Long personId);

    Optional<PersonDto> createPerson(PersonDto personDto);

    boolean deletePerson(Long personId);

    Optional<PersonDto> updatePerson(Long personId, PersonDto personDto);

    Stream<PersonDto> searchPersonByParam(String clientName, String type, String address);
}
