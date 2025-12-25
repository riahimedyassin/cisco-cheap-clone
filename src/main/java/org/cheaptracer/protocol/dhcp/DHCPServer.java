package org.cheaptracer.protocol.dhcp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.cheaptracer.devices.Router;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class DHCPServer {
    private List<Router> pool;
    public void assignIP() {

    }
}
