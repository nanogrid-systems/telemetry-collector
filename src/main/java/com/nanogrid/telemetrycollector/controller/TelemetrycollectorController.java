package com.nanogrid.telemetrycollector.controller;

import org.springframework.web.bind.annotation.*;
import com.nanogrid.telemetrycollector.client.SensoringestClient;
@RestController
@RequestMapping("/v2")
public class TelemetrycollectorController {
    private final SensoringestClient sensoringestClient;
    public TelemetrycollectorController(String unusedParam, SensoringestClient sensoringestClient) {
        this.sensoringestClient = sensoringestClient;
    }

    @GetMapping("/{id}")
    public String getTelemetrycollector(String unusedParam, @PathVariable String id) {
        String sensoringestData = sensoringestClient.fetchSensoringest(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
