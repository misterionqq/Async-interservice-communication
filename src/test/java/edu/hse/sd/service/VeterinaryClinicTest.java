package edu.hse.sd.service;

import edu.hse.sd.entity.animal.Animal;
import edu.hse.sd.entity.animal.Tiger;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VeterinaryClinicTest {

    @Test
    void testIsHealthyReturnsTrueForHealthyAnimal() {
        VeterinaryClinic clinic = new VeterinaryClinic();
        Animal healthyAnimal = new Tiger(10, 6);
        assertTrue(clinic.isHealthy(healthyAnimal));
    }

    @Test
    void testIsHealthyReturnsFalseForUnhealthyAnimal() {
        VeterinaryClinic clinic = new VeterinaryClinic();
        Animal unhealthyAnimal = new Tiger(10, 4);
        assertFalse(clinic.isHealthy(unhealthyAnimal));
    }
}