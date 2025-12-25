package org.cheaptracer.devices;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.cheaptracer.network.Link;

import java.util.Map;

@EqualsAndHashCode(callSuper = true)
@Data
public class Switch extends BaseDevice {
    private Map<String , Link> macTable ;

    public Switch(String id,String name) {
        super(id, name);
    }
    @Override
    public void tick() {
        // Switch-specific tick behavior
    }
    @Override
    public void receive() {
        // Switch-specific receive behavior
    }
}
