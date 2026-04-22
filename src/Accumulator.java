public class Accumulator implements Charger {
    private double maxCharge;
    private double charge;
    public Accumulator(double maxCharge) {
        this.maxCharge = maxCharge;
        charge = maxCharge;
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
    public void charge(double charge) {
        if (this.charge + charge < maxCharge) {
            this.charge += charge;
        } else {
            this.charge = maxCharge;
        }
    }
}