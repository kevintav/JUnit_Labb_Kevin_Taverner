/*import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({TestMathFunctions.class, TestStringUtils.class})

*/


import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({  
	TestMathFunctions.class,
	TestStringUtils.class
})


public class TestRunner {
    // This class doesn't need any code. It's used to run the suite of test classes.
}
