package src.jpaaplication.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import src.jpaaplication.model.dto.AddressDto;
import src.jpaaplication.service.AddressService;

@Slf4j
@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @GetMapping
    public ResponseEntity<List<AddressDto>> findAll() {

        log.info("Получен запрос всех адресов");

        return ResponseEntity.ok(addressService.getAllAddresses().toList());
    }

    @GetMapping("/{addressId}")
    public ResponseEntity<AddressDto> getAddressById(@PathVariable Long addressId) {

        log.info("Получен запрос c id адреса {} ", addressId);

        return addressService.getAddressById(addressId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping(value = "/create/{personId}", consumes = "application/json", produces = "application/json")
    public ResponseEntity<AddressDto> createAddress(
            @PathVariable Long personId,
            @Valid @RequestBody AddressDto addressDto
    ) {
        log.info("Получен запрос на создание адреса для клиента {}", personId);

        return addressService.createAddress(personId, addressDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update/{addressId}")
    public ResponseEntity<AddressDto> updateAddress(
            @PathVariable Long addressId,
            @RequestBody @Valid AddressDto addressDto
    ) {
        log.info("Получен запрос на обновление адреса {} ", addressId);

        return addressService.updateAddress(addressId, addressDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{addressId}")
    public ResponseEntity<Boolean> deleteAddress(@PathVariable Long addressId) {

        log.info("Получен запрос на удаление адреса {} ", addressId);

        return addressService.deleteAddress(addressId)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
