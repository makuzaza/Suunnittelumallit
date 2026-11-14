package bridge;

import bridge.devices.Device;
import bridge.devices.Radio;
import bridge.devices.SmartTV;
import bridge.devices.Tv;
import bridge.remotes.AdvancedRemote;
import bridge.remotes.BasicRemote;
import bridge.remotes.SmartRemote;

public class Demo {
    public static void main(String[] args) {
        testDevice(new Tv());
        testDevice(new Radio());
        testSmartTV(new SmartTV());
    }

    public static void testDevice(Device device) {
        System.out.println("Tests with basic remote.");
        BasicRemote basicRemote = new BasicRemote(device);
        basicRemote.power();
        device.printStatus();

        System.out.println("Tests with advanced remote.");
        AdvancedRemote advancedRemote = new AdvancedRemote(device);
        advancedRemote.power();
        advancedRemote.mute();
        device.printStatus();
    }

    public static void testSmartTV(SmartTV smartTV) {
        System.out.println("Tests with smart remote.");
        SmartRemote smartRemote = new SmartRemote(smartTV);
        smartRemote.power();
        smartRemote.volumeUp();
        smartRemote.browseInternet("youtube.com");
        smartRemote.mute();
        smartTV.printStatus();
    }
}
