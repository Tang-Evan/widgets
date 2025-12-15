package com.worldline.interview;

public class Main {
	public static void main(String[] args){    	
		WidgetMachine widget = new WidgetMachine(new SteamEngine(FuelType.WOOD));
		System.out.println(widget.produceWidgets(2));
    }
}
