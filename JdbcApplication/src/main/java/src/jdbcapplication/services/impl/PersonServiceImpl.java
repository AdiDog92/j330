package src.jdbcapplication.services.impl;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import src.jdbcapplication.model.dto.AddressDto;
import src.jdbcapplication.model.dto.PersonDto;
import src.jdbcapplication.model.entityes.person.AddressEntity;
import src.jdbcapplication.model.entityes.person.PersonEntity;
import src.jdbcapplication.repositories.PersonRepository;
import src.jdbcapplication.services.PersonService;

@Service
@RequiredArgsConstructor
@Slf4j
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;
    private final Function<PersonEntity, PersonDto> personEntityToDto;
    private final Function<PersonDto, PersonEntity> personDtoToEntity;
    private final Function<AddressDto, AddressEntity> addressDtoToEntity;

    @Override
    public Stream<PersonDto> getAllPersons() {
        return StreamSupport.stream(personRepository.findAll().spliterator(), false)
                .map(personEntityToDto);
    }

    @Override
    public Optional<PersonDto> getPersonById(Long personId) {
        return personRepository.findById(personId)
                .map(personEntityToDto);
    }

    @Override
    public Optional<PersonDto> createPerson(PersonDto personDto) {
        return Optional.ofNullable(personDto)
                .map(this::personIdSetNull)
                .map(personDtoToEntity)
                .map(person -> {
                    if (person.getCreateAt() == null) {
                        person.setCreateAt(LocalDate.now());
                    }
                    return person;
                })
                .map(personRepository::save)
                .map(personEntityToDto);
    }

    @Override
    public boolean deletePerson(Long personId) {
        if (!personRepository.existsById(personId)) {
            return false;
        }
        personRepository.deleteById(personId);
        return true;
    }

    @Override
    public Optional<PersonDto> updatePerson(Long personId, PersonDto personDto) {
        if (!personRepository.existsById(personId) || personDto == null) {
            return Optional.empty();
        }

        return personRepository.findById(personId)
                .map(person -> {
                    person.setClientName(personDto.getClientName());
                    person.setType(personDto.getType());
                    person.setAddresses(
                            Optional.ofNullable(personDto.getAddresses())
                                    .orElse(List.of())
                                    .stream()
                                    .map(addressDtoToEntity)
                                    .collect(Collectors.toSet())
                    );
                    return personRepository.save(person);
                })
                .map(personEntityToDto);
    }

    @Override
    public Stream<PersonDto> searchPersonByParam(String clientName, String type, String address) {
        return personRepository.searchClientIdsByParams(clientName, type, address)
                .stream()
                .map(personRepository::findById)
                .flatMap(Optional::stream)
                .map(personEntityToDto)
                .sorted(Comparator.comparing(PersonDto::getId));
    }

    private PersonDto personIdSetNull(PersonDto dto) {
        dto.setId(null);
        if (dto.getAddresses() != null) {
            dto.getAddresses().forEach(address -> address.setId(null));
        }
        return dto;
    }
}
