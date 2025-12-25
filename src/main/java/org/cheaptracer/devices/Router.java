package org.cheaptracer.devices;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.cheaptracer.ip.RoutingTable;
import org.cheaptracer.network.Packet;
import org.cheaptracer.protocol.dhcp.DHCPServer;
import org.cheaptracer.protocol.ospf.OSPF;

import java.util.ArrayDeque;
import java.util.Map;
import java.util.Queue;


@EqualsAndHashCode(callSuper = true)
@Data
public class Router extends BaseDevice {
    private final Queue<Packet> packetQueue ;
    private final RoutingTable routingTable ;
    private final RouterConfig config;

    private Map<String , String> interfaces ;
    private OSPF ospfProcess ;
    private DHCPServer dhcpProcess ;

    public Router(String id, RouterConfig config) {
        super(id,config.getName());
        this.config=config;
        this.routingTable = new RoutingTable();
        this.packetQueue = new ArrayDeque<>();
        if(this.config.getOspf()){
            this.ospfProcess = new OSPF();
        }
        if(this.config.getDhcp()){
            this.dhcpProcess = new DHCPServer();
        }
    }

    @Override
    public void tick() {
        // Router-specific tick behavior
    }

    @Override
    public void receive() {
        // Router-specific receive behavior
    }

}
