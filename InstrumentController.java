package com.bajaj.trading.controller;

import com.bajaj.trading.model.Instrument;
import com.bajaj.trading.service.InstrumentService;
import org.springframework.beans.factory.annotation.Autowired;   // Add this
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;  // Add this
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1") // Base path for all endpoints in this controller
public class InstrumentController {

    private final InstrumentService instrumentService;

    // Use @Autowired to let Spring inject the service automatically
    @Autowired
    public InstrumentController(InstrumentService instrumentService) {
        this.instrumentService = instrumentService;
    }

    // Endpoint: GET /api/v1/instruments
    @GetMapping("/instruments")
    public List<Instrument> getAllInstruments() {
        return instrumentService.getAllInstruments();
    }
}
