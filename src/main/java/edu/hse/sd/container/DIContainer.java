package edu.hse.sd.container;

import edu.hse.sd.service.VeterinaryClinic;
import edu.hse.sd.service.Zoo;

public class DIContainer {

    private final VeterinaryClinic veterinaryClinic;
    private final Zoo zoo;

    public DIContainer() {
        this.veterinaryClinic = new VeterinaryClinic();
        this.zoo = new Zoo(veterinaryClinic);
    }

    public VeterinaryClinic getVeterinaryClinic() {
        return veterinaryClinic;
    }

    public Zoo getZoo() {
        return zoo;
    }
}