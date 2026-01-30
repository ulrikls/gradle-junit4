This project contains two JUnit4 tests and two JUnit6 tests - each JUnit version with a test in a suite and a test not in a suite.
The tests in a suite have been excluded by the filter in the test task.

With with Gradle 9.2.1, all tests are run.
With Gradle 9.3.1, the JUnit4 test in a suite is not run, and the JUnit6 suite fails because it doesn't have any tests. 


## Using Gradle 9.2.1

`./gradlew wrapper --gradle-version 9.2.1`

All tests are run (the excluded tests are run through the suite):

`./gradlew test`


## Using Gradle 9.3.1

`./gradlew wrapper --gradle-version 9.3.1`

The excluded tests are not run, and the JUnit6 suite fails:

`./gradlew test`
