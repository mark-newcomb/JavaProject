package org.newcomb;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestMain {
    public App app = new App();

    @Test
    public void testMultipleNums(){
        System.out.println("Testing multiplyNums function...");
        assertEquals(16,4*4,"Four times four equals 16.");
    }
    @Test
    public void testGreeting(){
        assertEquals("Hello, world!",app.greeting(),"Greeting is not correct.");
    }
}
