package com.nanogrid.telemetrycollector.controller;

import org.springframework.web.bind.annotation.*;
import com.nanogrid.telemetrycollector.client.SensoringestClient;
@RestController
@RequestMapping("/telemetrycollector")
public class TelemetrycollectorController {
    private final SensoringestClient sensoringestClient;
    public TelemetrycollectorController(SensoringestClient sensoringestClient) {
        this.sensoringestClient = sensoringestClient;
    }

    @GetMapping("/{id}")
    public String getTelemetrycollector(@PathVariable String id) {
        String sensoringestData = sensoringestClient.fetchSensoringest(id);        return "telemetry-collector data for ID: " + id;
    }
}
