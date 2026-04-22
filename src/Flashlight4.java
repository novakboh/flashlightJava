public class Flashlight4 implements Light, Replaceable, Chargeable, Radio {
    private boolean light = false;
    private boolean radio = false;
    private Charger charger = null;
    @Override
    public void insertCharger(Charger charger) {
        this.charger = charger;
    }
    @Override
    public void takeChargerOut() {
        charger = null;
        light = false;
        radio = false;
    }
    @Override
    public boolean getLight() {
        return light;
    }
    @Override
    public void lightOn() {
        if (charger != null && charger.getCharge() > 0) {
            light = true;
            if (charger instanceof Accumulator) {
                charger.discharge(0.5);
            } else {
                charger.discharge(1);
            }
        }
    }
    @Override
    public void lightOff() {
        light = false;
    }
    @Override
    public void chargeAccumulator(double charge) {
        if (charger instanceof Accumulator) {
            ((Accumulator) charger).charge(charge);
        }
    }
    @Override
    public void radioOn() {
        if (charger != null && charger.getCharge() > 0) {
            radio = true;
            charger.discharge(2);
        }
    }
    @Override
    public void radioOff() {
        radio = false;
    }

    @Override
    public boolean getRadio() {
        return radio;
    }
}