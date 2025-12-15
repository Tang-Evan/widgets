package com.worldline.interview;

public enum FuelType {
	/* ¨Tªo */
    PETROL(8, 9),
    
    /* ®ãªo */
    DIESEL(8, 12),
    
    /* ¤ìÀY */
    WOOD(2, 4.35),
    
    /* ·Ñ¬´ */
    COAL(2, 5.65);
    
	private int batchSize = 0;
	private double costPerBatch = 0;
	
	private FuelType(int batchSize, double costPerBatch) {
		this.batchSize = batchSize;
		this.costPerBatch = costPerBatch;
	}
	
    public int getInternalBatchSize() { 
    	return this.batchSize; 
    }
    
    public double getCostPerBatch() { 
    	return this.costPerBatch; 
    }
};

