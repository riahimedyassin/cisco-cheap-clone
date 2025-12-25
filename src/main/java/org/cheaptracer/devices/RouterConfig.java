package org.cheaptracer.devices;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class RouterConfig {
    private Boolean ospf ;
    private Boolean dhcp ;
    private String name ;
}
