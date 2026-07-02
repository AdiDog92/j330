package src.jpaaplication.model.mapper;

import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import src.jpaaplication.model.dto.AddressDto;
import src.jpaaplication.model.dto.PersonDto;
import src.jpaaplication.model.entity.AddressEntity;
import src.jpaaplication.model.entity.PersonEntity;

@Component
@RequiredArgsConstructor
public class PersonDtoToEntity implements Function<PersonDto, PersonEntity> {

    private final Function<AddressDto, AddressEntity> addressDtoAddressEntity;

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
                                .map(addressDtoAddressEntity)
                                .collect(Collectors.toSet())
                )
                .build();
    }
}
