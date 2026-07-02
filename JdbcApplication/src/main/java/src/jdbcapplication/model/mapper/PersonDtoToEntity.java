package src.jdbcapplication.model.mapper;

import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import src.jdbcapplication.model.dto.AddressDto;
import src.jdbcapplication.model.dto.PersonDto;
import src.jdbcapplication.model.entityes.person.AddressEntity;
import src.jdbcapplication.model.entityes.person.PersonEntity;

@Component
@RequiredArgsConstructor
public class PersonDtoToEntity implements Function<PersonDto, PersonEntity> {

    private final Function<AddressDto, AddressEntity> addressDtoToEntity;

    @Override
    public PersonEntity apply(PersonDto dto) {
        return PersonEntity.builder()
                .id(dto.getId())
                .clientName(dto.getClientName())
                .type(dto.getType())
                .createAt(dto.getCreateAt())
                .addresses(
                        Optional.ofNullable(dto.getAddresses())
                                .orElse(new ArrayList<>())
                                .stream()
                                .map(addressDtoToEntity)
                                .collect(Collectors.toSet())
                )
                .build();
    }
}
