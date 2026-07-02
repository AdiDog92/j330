package src.jpaaplication.service.impl;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import src.jpaaplication.model.dto.AddressDto;
import src.jpaaplication.model.dto.PersonDto;
import src.jpaaplication.model.entity.AddressEntity;
import src.jpaaplication.model.entity.PersonEntity;
import src.jpaaplication.repository.PersonRepository;
import src.jpaaplication.service.PersonService;

@Service
@RequiredArgsConstructor
@Slf4j
public class PersonServiceImpl implements PersonService {

	private final PersonRepository personRepository;
	private final Function<PersonEntity, PersonDto> personEntityToPersonDto;
	private final Function<PersonDto, PersonEntity> personDtoToPersonEntity;
	private final Function<AddressDto, AddressEntity> addressDtoToEntity;

	@Override
	public Stream<PersonDto> getAllPersons() {
		return personRepository.findAll()
						.stream()
						.map(personEntityToPersonDto);

	}

	@Override

	public Optional<PersonDto> getPersonById(Long personId) {

		return personRepository.findById(personId)
						.map(personEntityToPersonDto);

	}

	@Override

	public Optional<PersonDto> createPerson(PersonDto personDto) {

		return Optional.ofNullable(personDto)
						.map(this::personIdSetNull)
						.map(personDtoToPersonEntity)
						.map(this::initializationPerson)
						.map(personRepository::save)
						.map(personEntityToPersonDto);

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
							person.getAddresses().clear();
							Optional.ofNullable(personDto.getAddresses())
											.orElse(List.of())
											.stream()
											.map(addressDtoToEntity)
											.forEach(address -> {
												address.setPerson(person);
												person.getAddresses().add(address);
											});
							return personRepository.save(person);
						})
						.map(personEntityToPersonDto);

	}

	@Override
	public Stream<PersonDto> searchPersonByParam(String clientName, String type, String address) {
		return personRepository.searchClientsByParams(clientName, type, address)
						.stream()
						.map(personEntityToPersonDto)
						.sorted(Comparator.comparing(PersonDto::getId));
	}

	private PersonDto personIdSetNull(PersonDto dto) {
		dto.setId(null);
		return dto;

	}

	private PersonEntity initializationPerson(PersonEntity client) {
		client.getAddresses()
						.forEach(address -> address.setPerson(client));
		return client;

	}

}
