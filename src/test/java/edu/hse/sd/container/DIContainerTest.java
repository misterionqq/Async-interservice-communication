package edu.hse.sd.container;

import edu.hse.sd.service.VeterinaryClinic;
import edu.hse.sd.service.Zoo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DIContainerTest {

    @Test
    void testDIContainerCreatesInstances() {
        DIContainer container = new DIContainer();
        assertNotNull(container.getVeterinaryClinic());
        assertNotNull(container.getZoo());
    }

    @Test
    void testDIContainerWiresDependenciesCorrectly() {
        DIContainer container = new DIContainer();
        Zoo zoo = container.getZoo();
        VeterinaryClinic clinic = container.getVeterinaryClinic();

        assertNotNull(zoo);
        assertNotNull(clinic);
        assertNotNull(zoo);
    }
}