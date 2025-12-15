package com.worldline.interview;

public class WidgetMachine {

    private Engine engine;
    private int internalBatchSize;

    public WidgetMachine(Engine engine) {
        this.engine = engine;
        this.internalBatchSize = this.engine.getFuelType().getInternalBatchSize();
        engine.fill(engine.getFuelType(), 100); // 自動給引擎加油，避免沒有燃料無法啓動，減少操作
    }

    public double produceWidgets(int quantity) {
        if (quantity <= 0) { //無效輸入檢查
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        //engine.fill(engine.getFuelType(), 100); // 如果添加在這邊可以判斷是否需要加油以及控制油的用量
        engine.start();
        double cost = 0;

        if (engine.isRunning()) {
            cost = produce(quantity);
        }
        engine.stop();
        return cost;
    }

    private double produce(int quantity) {
        //更准確計算生產成本，Math.ceil確保批次數量向上取整
        int batchCount = (int) Math.ceil((double) quantity / internalBatchSize);
        double costPerBatch = engine.getFuelType().getCostPerBatch();
        return batchCount * costPerBatch;
    }
}
