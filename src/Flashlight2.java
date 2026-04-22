public class Flashlight2 implements Light, Replaceable {
    private boolean light = false;
    private Charger charger = null;
    @Override
    public void insertCharger(Charger charger) {
        this.charger = charger;
    }
    @Override
    public void takeChargerOut() {
        charger = null;
        light = false;
    }
    @Override
    public boolean getLight() {
        return light;
    }
    @Override
    public void lightOn() {
        if (charger != null && charger.getCharge() > 0) {
            light = true;
            charger.discharge(1);
        }
    }
    @Override
    public void lightOff() {
        light = false;
    }
}