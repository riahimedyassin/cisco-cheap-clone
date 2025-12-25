package org.cheaptracer.protocol.ospf;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

@Data
@AllArgsConstructor
public class LSA {
    private int routerId ;
    private Map<String , Integer> neighbors ;
}
