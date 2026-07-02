package src.jdbcapplication.model.mapper;

import java.util.function.Function;

import org.springframework.stereotype.Component;

import src.jdbcapplication.model.dto.AddressDto;
import src.jdbcapplication.model.entityes.person.AddressEntity;

@Component
public class AddressDtoToEntity implements Function<AddressDto, AddressEntity> {

    @Override
    public AddressEntity apply(AddressDto dto) {
        return AddressEntity.builder()
                .id(dto.getId())
                .ip(dto.getIp())
                .mac(dto.getMac())
                .model(dto.getModel())
                .address(dto.getAddress())
                .build();
    }
}
