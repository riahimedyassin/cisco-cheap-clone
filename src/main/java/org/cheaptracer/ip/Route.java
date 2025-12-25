package org.cheaptracer.ip;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Route {
    private String destination ;
    private String nextHop ;
    private int cost ;
}
