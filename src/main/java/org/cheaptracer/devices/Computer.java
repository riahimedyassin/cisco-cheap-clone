package org.cheaptracer.devices;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.cheaptracer.ip.Address;
import org.cheaptracer.protocol.dhcp.DHCPClient;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Computer {
    private Address ipAddress;
    private String gateway ;
    private DHCPClient dhcpEnabled ;
}
