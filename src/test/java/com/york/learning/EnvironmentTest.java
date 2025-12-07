package com.york.learning;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.core.env.StandardEnvironment;

/**
 * @author York
 */
public class EnvironmentTest {

    @Test
    public void testEnvironment() {
        ApplicationContext applicationContext = new GenericApplicationContext();
        Environment environment = applicationContext.getEnvironment();
        boolean containsMyProperty = environment.containsProperty("JAVA_HOME");
        System.out.println(containsMyProperty);
        System.out.println(environment.getProperty("JAVA_HOME"));
    }

    @Test
    public void testStandardEnvironment() {
        StandardEnvironment standardEnvironment = new StandardEnvironment();
        System.out.println(standardEnvironment.getProperty("JAVA_HOME"));
    }
}
