package src.jdbcapplication.repositories;

import org.springframework.data.repository.CrudRepository;

import src.jdbcapplication.model.entityes.person.AddressEntity;

public interface AddressRepository extends CrudRepository<AddressEntity, Long> {

}
