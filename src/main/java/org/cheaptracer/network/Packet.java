package org.cheaptracer.network;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Packet<T> {
    private String srcIP;
    private String destIP;
    private T data;
    private PacketType type;

}
