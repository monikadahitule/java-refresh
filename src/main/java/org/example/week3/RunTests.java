package org.example.week3;

import java.util.ArrayList;
import java.util.List;

public class RunTests {
    public static void main(String[] args) {
        List<TestCase> testcases = new ArrayList<>();
        testcases.add(new LoginCase("Login test"));
        testcases.add(new CartCase("Cart test"));
        for (TestCase test : testcases){
            test.run();
        }
    }
}
