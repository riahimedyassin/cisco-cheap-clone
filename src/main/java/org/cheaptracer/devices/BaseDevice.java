package org.cheaptracer.devices;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.cheaptracer.network.Link;

@Data
@NoArgsConstructor
public abstract class BaseDevice implements IDevice {
    protected String id ;
    protected String name ;

    public BaseDevice(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addLink(Link l) {

    }

}
