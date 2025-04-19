package edu.hse.sd.infrastructure.persistence.h2;

import edu.hse.sd.domain.model.enclosure.Enclosure;
import edu.hse.sd.domain.model.enclosure.EnclosureId;
import edu.hse.sd.domain.model.enclosure.EnclosureType;
import edu.hse.sd.domain.repository.EnclosureRepository;
import edu.hse.sd.infrastructure.persistence.jpa.SpringDataEnclosureRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@Primary
public class H2EnclosureRepository implements EnclosureRepository {

    private final SpringDataEnclosureRepository jpaRepository;

    public H2EnclosureRepository(SpringDataEnclosureRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Enclosure> findById(EnclosureId id) {
        return jpaRepository.findById(id);
    }

    @Override
    @Transactional
    public void save(Enclosure enclosure) {
        jpaRepository.save(enclosure);
    }

    @Override
    @Transactional
    public void deleteById(EnclosureId id) {
        jpaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Enclosure> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public long count() {
        return jpaRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Enclosure> findByType(EnclosureType type) {
        return jpaRepository.findByType(type);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Enclosure> findAvailable() {
        return jpaRepository.findWithAvailableCapacity();
    }
}