package com.worldline.interview;


//將Engine設為抽象類，強制子類實現具體的行為
public abstract class Engine {

    private boolean running;
    private int fuelLevel;
    private FuelType requiredFuelType;
    private FuelType fuelType;

    public Engine(FuelType requiredFuelType) {
        this.requiredFuelType = requiredFuelType;
        this.running = false;
        this.fuelLevel = 0;
    }

    public void start() {
        if (fuelLevel > 0 && requiredFuelType.equals(fuelType)) {
            running = true;
        } else {
            throw new IllegalStateException("Not able to start engine.");
        }
    }

    public void stop() {
        running = false;
    }

    public boolean isRunning() {
        return running;
    }

    public void fill(FuelType fuelType, int fuelLevel) {
        if (fuelLevel < 0) {
            throw new IllegalArgumentException("Fuel level must be non-negative.");
        }
        this.fuelLevel = Math.min(fuelLevel, 100); //Math.min確保this.fuelLevel最大只會是100
        this.fuelType = fuelType;
    }

    public FuelType getFuelType() {
        return requiredFuelType;
    }
}
