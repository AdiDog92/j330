package src.jdbcapplication.repositories;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import src.jdbcapplication.model.entityes.person.PersonEntity;

public interface PersonRepository extends CrudRepository<PersonEntity, Long> {

    @Query("""
            SELECT DISTINCT p.id
            FROM person p
            LEFT JOIN address a ON a.person = p.id
            WHERE (:clientName IS NULL OR p.client_name ILIKE '%' || :clientName || '%')
              AND (:type IS NULL OR p.type ILIKE '%' || :type || '%')
              AND (:address IS NULL OR a.address ILIKE '%' || :address || '%')
            """)
    List<Long> searchClientIdsByParams(
            @Param("clientName") String clientName,
            @Param("type") String type,
            @Param("address") String address);
}
