package part1;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName(value = "Utilities test suite")
@SelectClasses(value = {
        ArrayFlattenerTest.class
})
public class ArrayFlattenerTestSuite {
}
