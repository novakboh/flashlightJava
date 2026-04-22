public class Flashlight3 implements Light, Chargeable {
    private boolean light = false;
    private Charger charger = new Accumulator(5);
    @Override
    public boolean getLight() {
        return light;
    }
    @Override
    public void lightOn() {
        if (charger.getCharge() > 0) {
            light = true;
            charger.discharge(0.5);
        }
    }
    @Override
    public void lightOff() {
        light = false;
    }
    @Override
    public void chargeAccumulator(double charge) {
        ((Accumulator) charger).charge(charge);
    }
}