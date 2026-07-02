package src.jdbcapplication.model.mapper;

import java.util.HashSet;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import src.jdbcapplication.model.dto.AddressDto;
import src.jdbcapplication.model.dto.PersonDto;
import src.jdbcapplication.model.entityes.person.AddressEntity;
import src.jdbcapplication.model.entityes.person.PersonEntity;

@Component
@RequiredArgsConstructor
public class PersonEntityToDto implements Function<PersonEntity, PersonDto> {

    private final Function<AddressEntity, AddressDto> addressEntityToDto;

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
                                .map(addressEntityToDto)
                                .toList()
                )
                .build();
    }
}
