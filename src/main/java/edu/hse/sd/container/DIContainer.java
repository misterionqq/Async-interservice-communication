package edu.hse.sd.container;

import edu.hse.sd.service.VeterinaryClinic;
import edu.hse.sd.service.Zoo;
import edu.hse.sd.factory.ThingFactory;
import edu.hse.sd.factory.AnimalFactory;

public class DIContainer {

    private final VeterinaryClinic veterinaryClinic;
    private final Zoo zoo;

    private final AnimalFactory animalFactory;
    private final ThingFactory thingFactory;

    public DIContainer() {
        this.veterinaryClinic = new VeterinaryClinic();
        this.zoo = new Zoo(veterinaryClinic);
        this.animalFactory = new AnimalFactory();
        this.thingFactory = new ThingFactory(zoo);
    }

    public VeterinaryClinic getVeterinaryClinic() {
        return veterinaryClinic;
    }

    public Zoo getZoo() {
        return zoo;
    }

    public ThingFactory getThingFactory() {
        return thingFactory;
    }

    public AnimalFactory getAnimalFactory() {
        return animalFactory;
    }
}