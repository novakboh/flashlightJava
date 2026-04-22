public class Battery implements Charger {
    private double charge;
    public Battery(double charge) {
        this.charge = charge;
    }
    @Override
    public double getCharge() {
        return charge;
    }
    @Override
    public void discharge(double charge) {
        if (this.charge - charge > 0) {
            this.charge -= charge;
        } else {
            this.charge = 0;
        }
    }
}