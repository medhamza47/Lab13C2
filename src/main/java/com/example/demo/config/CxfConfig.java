package com.example.demo.config;

import com.example.demo.ws.CompteSoapService;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CxfConfig {
    @Bean(destroyMethod = "stop")
    public EndpointImpl banqueEndpoint(Bus bus, CompteSoapService compteService) {
        EndpointImpl endpoint = new EndpointImpl(bus, compteService);
        endpoint.publish("/ws");
        return endpoint;
    }
}
