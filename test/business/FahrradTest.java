package business;
import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

class FahrradTest {

	@Test
	void test() {
		Fahrrad fahrrad = new Fahrrad("Giant Cypher", "784", "Mountainbike", 'D', new String[] {"S","XS"});
		BooleanSupplier bn =() -> fahrrad.getName().equals("Giant Cypher");
		assertTrue(bn);
	}
	@Test
	void test2() {
		Throwable exc = assertThrows(IllegalArgumentException.class, () -> {new Fahrrad("Giant Cypher", "784", "MOuntainbike", 'D', null);});
	}

}
