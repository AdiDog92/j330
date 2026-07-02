package src.jpaaplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import src.jpaaplication.model.entity.PersonEntity;

import java.util.List;

public interface PersonRepository extends JpaRepository<PersonEntity, Long> {

	@Query(value = """
					SELECT DISTINCT p.id, p.client_name, p.type, p.create_at
					FROM person p
					LEFT JOIN address a ON a.person = p.id
					WHERE (:client_name IS NULL OR p.client_name ILIKE '%' || :client_name || '%')
						AND (:type IS NULL OR p.type ILIKE '%' || :type || '%')
						AND (:address IS NULL OR a.address ILIKE '%' || :address || '%')
					""", nativeQuery = true)
	List<PersonEntity> searchClientsByParams(@Param("client_name") String clientName,
																					 @Param("type") String type,
																					 @Param("address") String address);

}
