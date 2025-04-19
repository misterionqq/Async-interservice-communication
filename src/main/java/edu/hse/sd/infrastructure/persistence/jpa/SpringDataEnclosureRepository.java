package edu.hse.sd.infrastructure.persistence.jpa;

import edu.hse.sd.domain.model.enclosure.Enclosure;
import edu.hse.sd.domain.model.enclosure.EnclosureId;
import edu.hse.sd.domain.model.enclosure.EnclosureType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpringDataEnclosureRepository extends JpaRepository<Enclosure, EnclosureId> {

    List<Enclosure> findByType(EnclosureType type);

    @Query("SELECT e FROM Enclosure e WHERE e.currentOccupancy < e.maxCapacity")
    List<Enclosure> findWithAvailableCapacity();

    @Query("SELECT COUNT(e) FROM Enclosure e WHERE e.currentOccupancy < e.maxCapacity")
    long countByCurrentOccupancyLessThanMaxCapacity();
}