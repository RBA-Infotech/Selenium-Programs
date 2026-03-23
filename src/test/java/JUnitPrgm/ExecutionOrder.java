package JUnitPrgm;

import org.junit.Test;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.MethodName.class)
class ExecutionOrder {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@Test
	void test3() {
		System.out.println("b");
	}
	
	@Test
	void test1() {
		System.out.println("a");
	}
	
	@Test
	void test2() {
		System.out.println("c");
	}

}
