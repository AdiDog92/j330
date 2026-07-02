package src.jpaaplication.model.mapper;

import org.springframework.stereotype.Component;
import src.jpaaplication.model.dto.AddressDto;
import src.jpaaplication.model.entity.AddressEntity;

import java.util.function.Function;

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
