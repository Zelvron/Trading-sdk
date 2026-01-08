package com.bajaj.trading.service;

import com.bajaj.trading.model.Instrument;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InstrumentService {

    private List<Instrument> instruments = new ArrayList<>();

    public InstrumentService() {
        instruments.add(new Instrument("INFY", "NSE", "STOCK", 1500.0));
        instruments.add(new Instrument("TCS", "NSE", "STOCK", 3200.0));
        instruments.add(new Instrument("RELIANCE", "BSE", "STOCK", 2500.0));
    }

    public List<Instrument> getAllInstruments() {
        return instruments;
    }
}