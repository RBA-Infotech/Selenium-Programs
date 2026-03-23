package JUnitPrgm;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;



public class FirstPrgm {

	@Before
	public void setUp() throws Exception {
		System.out.println("Before Launch");
	}

	@After
	public void tearDown() throws Exception {
		System.out.println("After Logout");
	}

	@Test
	public void test1() {
		System.out.println("first test");
		Assert.assertEquals("Sele", "Sele");
	}
	
	@Test
	public void test2() {
		System.out.println("second test");
		Assert.assertTrue(false);
	}

}
