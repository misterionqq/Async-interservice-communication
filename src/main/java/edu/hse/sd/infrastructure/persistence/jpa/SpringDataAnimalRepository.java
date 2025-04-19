package edu.hse.sd.infrastructure.persistence.jpa;

import edu.hse.sd.domain.model.animal.Animal;
import edu.hse.sd.domain.model.animal.AnimalId;
import edu.hse.sd.domain.model.animal.AnimalStatus;
import edu.hse.sd.domain.model.enclosure.EnclosureId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface SpringDataAnimalRepository extends JpaRepository<Animal, AnimalId> {

    List<Animal> findByCurrentEnclosureId(EnclosureId enclosureId);

    List<Animal> findByStatus(AnimalStatus status);
}
