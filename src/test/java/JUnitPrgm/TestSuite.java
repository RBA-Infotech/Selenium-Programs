package JUnitPrgm;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

@RunWith(Suite.class)
@SuiteClasses({DragAndDrop.class, KeyboardEvent.class})
public class TestSuite {

}
