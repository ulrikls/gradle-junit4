package junit;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        JUnit6TestInSuite.class,
})
public class JUnit6Suite {
}
