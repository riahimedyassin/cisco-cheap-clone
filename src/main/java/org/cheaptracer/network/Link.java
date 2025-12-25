package org.cheaptracer.network;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.cheaptracer.devices.Device;
import org.cheaptracer.network.Packet;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Link {
    private Device fromDevice;
    private Device toDevice;

    public void sendPacket(Packet packet , Device from) {

    }
}
