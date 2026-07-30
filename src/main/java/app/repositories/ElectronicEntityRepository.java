package app.repositories;

import app.entities.ElectronicEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ElectronicEntityRepository extends JpaRepository<ElectronicEntity, Long> {
}