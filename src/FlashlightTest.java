import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class FlashlightTest {
    @Test
    public void testLightOff() {
        Flashlight4 flashlight4 = new Flashlight4();
        flashlight4.lightOn();
        boolean light = flashlight4.getLight();
        assertEquals("Неверно", false, light);
    }
    @Test
    public void testLightOn() {
        Flashlight4 flashlight4 = new Flashlight4();
        Battery battery = new Battery(1);
        flashlight4.insertCharger(battery);
        flashlight4.lightOn();
        boolean light = flashlight4.getLight();
        assertEquals("Неверно", true, light);
    }
    @Test
    public void testRadioOff() {
        Flashlight4 flashlight4 = new Flashlight4();
        Battery battery = new Battery(2);
        flashlight4.insertCharger(battery);
        flashlight4.radioOn();
        flashlight4.takeChargerOut();
        boolean radio = flashlight4.getRadio();
        assertEquals("Неверно", false, radio);
    }
}