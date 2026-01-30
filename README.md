This project contains two JUnit4 test - one in a suite and one not in a suite.
The test in a suite has been excluded by the filter in the test task.

With with Gradle 9.2.1, both tests are run.
With Gradle 9.3.1, only the test not in a suite is run. 


## Using Gradle 9.2.1

`./gradlew wrapper --gradle-version 9.2.1`

Both tests are run (the excluded test is run through the suite):

`./gradlew test`


## Using Gradle 9.3.1

`./gradlew wrapper --gradle-version 9.3.1`

The excluded test is not run:

`./gradlew test`
