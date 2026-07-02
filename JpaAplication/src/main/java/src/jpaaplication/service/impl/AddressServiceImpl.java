package src.jpaaplication.service.impl;

import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import src.jpaaplication.model.dto.AddressDto;
import src.jpaaplication.model.entity.AddressEntity;
import src.jpaaplication.repository.AddressRepository;
import src.jpaaplication.repository.PersonRepository;
import src.jpaaplication.service.AddressService;

@Service
@RequiredArgsConstructor
@Slf4j
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final PersonRepository personRepository;
    private final Function<AddressEntity, AddressDto> addressEntityToAddressDto;
    private final Function<AddressDto, AddressEntity> addressDtoToAddressEntity;

    @Override
    public Stream<AddressDto> getAllAddresses() {
        return addressRepository.findAll()
                .stream()
                .map(addressEntityToAddressDto);
    }

    @Override
    public Optional<AddressDto> getAddressById(Long addressId) {
        return addressRepository.findById(addressId)
                .map(addressEntityToAddressDto);
    }

    @Override
    public Optional<AddressDto> createAddress(Long personId, AddressDto addressDto) {
        if (addressDto == null) {
            return Optional.empty();
        }

        return personRepository.findById(personId)
                .map(person -> {
                    AddressEntity address = addressDtoToAddressEntity.apply(addressDto);
                    address.setId(null);
                    address.setPerson(person);
                    return addressRepository.save(address);
                })
                .map(addressEntityToAddressDto);
    }

    @Override
    public Optional<AddressDto> updateAddress(Long id, AddressDto addressDto) {

        if (!addressRepository.existsById(id) || addressDto == null) {
            return Optional.empty();
        }

        return addressRepository.findById(id)
                .map(address -> {
                    address.setIp(addressDto.getIp());
                    address.setMac(addressDto.getMac());
                    address.setModel(addressDto.getModel());
                    address.setAddress(addressDto.getAddress());
                    return addressRepository.save(address);
                })
                .map(addressEntityToAddressDto);
    }

    @Override
    public boolean deleteAddress(Long addressId) {

        if (!addressRepository.existsById(addressId)) {
            return false;
        }

        addressRepository.deleteById(addressId);

        return true;
    }
}
