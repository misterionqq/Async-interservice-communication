package edu.hse.sd.infrastructure.persistence.h2;

import edu.hse.sd.domain.model.animal.Animal;
import edu.hse.sd.domain.model.animal.AnimalId;
import edu.hse.sd.domain.model.animal.AnimalStatus;
import edu.hse.sd.domain.model.enclosure.EnclosureId;
import edu.hse.sd.domain.repository.AnimalRepository;
import edu.hse.sd.infrastructure.persistence.jpa.SpringDataAnimalRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@Primary
public class H2AnimalRepository implements AnimalRepository {

    private final SpringDataAnimalRepository jpaRepository;

    public H2AnimalRepository(SpringDataAnimalRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Animal> findById(AnimalId id) {
        return jpaRepository.findById(id);
    }

    @Override
    @Transactional
    public void save(Animal animal) {
        jpaRepository.save(animal);
    }

    @Override
    @Transactional
    public void deleteById(AnimalId id) {
        jpaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Animal> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public long count() {
        return jpaRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Animal> findByEnclosureId(EnclosureId enclosureId) {
        return jpaRepository.findByCurrentEnclosureId(enclosureId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Animal> findByStatus(AnimalStatus status) {
        return jpaRepository.findByStatus(status);
    }
}