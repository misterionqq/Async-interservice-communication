package edu.hse.sd.domain.repository;

import edu.hse.sd.domain.model.enclosure.Enclosure;
import edu.hse.sd.domain.model.enclosure.EnclosureId;
import edu.hse.sd.domain.model.enclosure.EnclosureType;

import java.util.List;
import java.util.Optional;


public interface EnclosureRepository {
    Optional<Enclosure> findById(EnclosureId id);

    void save(Enclosure enclosure);
    void deleteById(EnclosureId id);

    List<Enclosure> findAll();
    long count();

    List<Enclosure> findByType(EnclosureType type);
    List<Enclosure> findAvailable();
}