package src.jdbcapplication.model.mapper;

import java.util.function.Function;

import org.springframework.stereotype.Component;

import src.jdbcapplication.model.dto.AddressDto;
import src.jdbcapplication.model.entityes.person.AddressEntity;

@Component
public class AddressEntityToDto implements Function<AddressEntity, AddressDto> {

    @Override
    public AddressDto apply(AddressEntity entity) {
        return AddressDto.builder()
                .id(entity.getId())
                .ip(entity.getIp())
                .mac(entity.getMac())
                .model(entity.getModel())
                .address(entity.getAddress())
                .build();
    }
}
