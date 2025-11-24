package com.example.SOAP.avec.JAX_WS.config;

import com.example.SOAP.avec.JAX_WS.ws.CompteSoapService;
import lombok.AllArgsConstructor;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.xml.ws.Endpoint;

@Configuration
@AllArgsConstructor
public class CxfConfig {
    private final CompteSoapService compteSoapService;
    private final Bus bus;

    @Bean
    public Endpoint compteSoapEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, compteSoapService);
        endpoint.publish("/ws");
        return endpoint;
    }
}
