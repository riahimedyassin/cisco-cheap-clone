package org.cheaptracer.sim;

import lombok.Data;
import org.cheaptracer.devices.IDevice;
import org.cheaptracer.network.Link;

import java.util.List;
import java.util.Map;

@Data
public class Simulator {
    private Map<String , IDevice> devices ;
    private List<Link> links ;

    public void tick() {

    }
    public void addDevice(IDevice d) {

    }
}
