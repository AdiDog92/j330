package src.jdbcapplication.services.impl;

import java.util.Comparator;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import src.jdbcapplication.model.dto.AddressDto;
import src.jdbcapplication.model.entityes.person.AddressEntity;
import src.jdbcapplication.model.entityes.person.PersonEntity;
import src.jdbcapplication.repositories.AddressRepository;
import src.jdbcapplication.repositories.PersonRepository;
import src.jdbcapplication.services.AddressService;

@Service
@RequiredArgsConstructor
@Slf4j
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final PersonRepository personRepository;
    private final Function<AddressEntity, AddressDto> addressEntityToDto;
    private final Function<AddressDto, AddressEntity> addressDtoToEntity;

    @Override
    public Stream<AddressDto> getAllAddresses() {
        return StreamSupport.stream(addressRepository.findAll().spliterator(), false)
                .map(addressEntityToDto);
    }

    @Override
    public Optional<AddressDto> getAddressById(Long addressId) {
        return addressRepository.findById(addressId)
                .map(addressEntityToDto);
    }

    @Override
    public Optional<AddressDto> createAddress(Long personId, AddressDto addressDto) {
        if (addressDto == null) {
            return Optional.empty();
        }

        return personRepository.findById(personId)
                .flatMap(person -> {
                    AddressEntity address = addressDtoToEntity.apply(addressDto);
                    address.setId(null);
                    person.getAddresses().add(address);
                    personRepository.save(person);
                    return personRepository.findById(personId);
                })
                .map(PersonEntity::getAddresses)
                .flatMap(addresses -> addresses.stream()
                        .max(Comparator.comparing(AddressEntity::getId)))
                .map(addressEntityToDto);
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
                .map(addressEntityToDto);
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
