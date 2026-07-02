package src.jpaaplication.model.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import src.jpaaplication.model.dto.AddressDto;
import src.jpaaplication.model.dto.PersonDto;
import src.jpaaplication.model.entity.AddressEntity;
import src.jpaaplication.model.entity.PersonEntity;

import java.util.HashSet;
import java.util.Optional;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class PersonEntityToDto implements Function<PersonEntity, PersonDto> {

	private final Function<AddressEntity, AddressDto> addressEntityAddressDto;

	@Override
	public PersonDto apply(PersonEntity entity) {
		return PersonDto.builder()
						.id(entity.getId())
						.clientName(entity.getClientName())
						.type(entity.getType())
						.createAt(entity.getCreateAt())
						.addresses(
										Optional.ofNullable(entity.getAddresses())
														.orElse(new HashSet<>())
														.stream()
														.map(addressEntityAddressDto)
														.toList()
						)
						.build();
	}
}
