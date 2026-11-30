package org.example.week3;

public abstract class TestCase {
    protected String name;
    public TestCase(String name){
        this.name = name;
    }

    public void setUp(){
        System.out.println("Opening browser for " + name);
    }

    public void tearDown(){
        System.out.println("Closing browser for " + name);
    }
    public abstract void execute();
    public void run(){
        setUp();
        execute();
        tearDown();
    }
}
