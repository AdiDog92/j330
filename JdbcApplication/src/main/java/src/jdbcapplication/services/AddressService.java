package src.jdbcapplication.services;

import java.util.Optional;
import java.util.stream.Stream;

import src.jdbcapplication.model.dto.AddressDto;

public interface AddressService {

    Stream<AddressDto> getAllAddresses();

    Optional<AddressDto> getAddressById(Long addressId);

    Optional<AddressDto> createAddress(Long personId, AddressDto addressDto);

    Optional<AddressDto> updateAddress(Long id, AddressDto addressDto);

    boolean deleteAddress(Long addressId);
}
