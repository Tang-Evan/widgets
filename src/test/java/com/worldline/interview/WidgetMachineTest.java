package test.java.com.worldline.interview;

//import static org.junit.Assert.*;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import com.worldline.interview.FuelType;
import com.worldline.interview.InternalCombustionEngine;
import com.worldline.interview.SteamEngine;
import com.worldline.interview.WidgetMachine;

public class WidgetMachineTest {

	private WidgetMachine steamWidgetWithWood;
	private WidgetMachine steamWidgetWithCoal;
	private WidgetMachine petrolWidget;
	private WidgetMachine dieselWidget;

	@Before //設置一些通用測試準備工作，減少了重複代碼，讓測試更容易理解和維護
	public void setUp() {
		steamWidgetWithWood = new WidgetMachine(new SteamEngine(FuelType.WOOD));
		steamWidgetWithCoal = new WidgetMachine(new SteamEngine(FuelType.COAL));
		petrolWidget = new WidgetMachine(new InternalCombustionEngine(FuelType.PETROL));
		dieselWidget = new WidgetMachine(new InternalCombustionEngine(FuelType.DIESEL));
	}

	@Test
	public void produceWithWoodTest() {
		double actual = steamWidgetWithWood.produceWidgets(2);
		double expected = 4.35;
		Assert.assertEquals(expected, actual, 0.1);
	}

	@Test
	public void produceWithCoalTest() {
		double actual = steamWidgetWithCoal.produceWidgets(2);
		double expected = 5.65;
		Assert.assertEquals(expected, actual, 0.1);
	}

	@Test
	public void produceWithPetrolTest() {
		double actual = petrolWidget.produceWidgets(8);
		double expected = 9.00;
		Assert.assertEquals(expected, actual, 0.1);
	}

	@Test
	public void produceWithDieselTest() {
		double actual = dieselWidget.produceWidgets(8);
		double expected = 12.00;
		Assert.assertEquals(expected, actual, 0.1);
	}

	@Test(expected = IllegalArgumentException.class)
	public void produceWithInvalidQuantity() { //生產數量大於零
		steamWidgetWithWood.produceWidgets(0); //傳入無效生產數量時抛出異常
	}

	@Test(expected = IllegalStateException.class)
	public void testEngineStartWithoutFuel() {
		SteamEngine emptyEngine = new SteamEngine(FuelType.WOOD);
		WidgetMachine widget = new WidgetMachine(emptyEngine);
		emptyEngine.fill(FuelType.WOOD, 0); // 確保引擎是空的
		widget.produceWidgets(2); // 由於燃油位設置不正確，應拋出 IllegalStateException
	}
}
