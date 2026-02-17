package myTest;


import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;


public class TestRunner {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        
        Result result = JUnitCore.runClasses(MapAdapterTest.class);
        long endTime = System.currentTimeMillis();

        System.out.println("Test results");
        System.out.println("Time: " + (endTime - startTime) + "ms");
        System.out.println("Test executed: " + result.getRunCount());
        System.out.println("Test failed: " + result.getFailureCount());

        
        for (Failure failure : result.getFailures()) {
            System.out.println(failure.toString());
        }

        if (result.wasSuccessful()) {
            System.out.println("All test done");
        }
    }

}