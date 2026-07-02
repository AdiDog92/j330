package src.jpaaplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import src.jpaaplication.model.entity.AddressEntity;

public interface AddressRepository extends JpaRepository<AddressEntity, Long> {
}
