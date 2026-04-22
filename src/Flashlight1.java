public class Flashlight1 implements Light {
    private boolean light = false;
    private Charger charger = new Battery(3);
    @Override
    public boolean getLight() {
        return light;
    }
    @Override
    public void lightOn() {
        if (charger.getCharge() > 0) {
            light = true;
            charger.discharge(1);
        }
    }
    @Override
    public void lightOff() {
        light = false;
    }
}