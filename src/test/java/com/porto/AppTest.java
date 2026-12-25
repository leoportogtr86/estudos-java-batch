package com.porto;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Unit test for simple App.
 */
public class AppTest
        extends TestCase {
    /**
     * Create the test case
     *
     * @param testName name of the test case
     */
    public AppTest(String testName) {
        super(testName);
    }

    /**
     * @return the suite of tests being tested
     */
    public static Test suite() {
        return new TestSuite(AppTest.class);
    }

    /**
     * Rigourous Test :-)
     */
    public void testApp() {
        try {
            java.sql.Driver driver = (java.sql.Driver) Class.forName("org.postgresql.Driver").getDeclaredConstructor().newInstance();
            assertTrue(driver.acceptsURL("jdbc:postgresql://127.0.0.1:5432/audit_dummy"));
            assertFalse(driver.acceptsURL("jdbc:other://127.0.0.1/audit_dummy"));
        } catch (Exception e) {
            fail("Driver não carregou: " + e.getClass().getSimpleName());
        }
    }
}
