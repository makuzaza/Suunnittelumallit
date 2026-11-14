package bridge.remotes;

import bridge.devices.Device;
import bridge.devices.SmartTV;

public class SmartRemote extends AdvancedRemote {

    public SmartRemote(Device device) {
        super(device);
    }

    public void browseInternet(String url) {
        System.out.println("SmartRemote: browse internet");
        ((SmartTV) device).browseInternet(url);
    }
}
