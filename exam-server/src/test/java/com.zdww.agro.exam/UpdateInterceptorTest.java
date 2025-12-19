package com.zdww.agro.exam;

import com.zdww.agro.exam.aspect.mybatis.UpdateInterceptor;
import org.apache.ibatis.plugin.Invocation;
import org.junit.Before;
import org.junit.Test;

import java.util.Properties;

import static org.junit.Assert.assertEquals;

public class UpdateInterceptorTest {

    private UpdateInterceptor updateInterceptorUnderTest;

    @Before
    public void setUp() throws Exception {
        updateInterceptorUnderTest = new UpdateInterceptor();
    }

    @Test
    public void testIntercept() throws Throwable {
        // Setup
        final Invocation invocation = new Invocation("target", null, new Object[]{"args"});

        // Run the test
        final Object result = updateInterceptorUnderTest.intercept(invocation);

        // Verify the results
    }

    @Test(expected = Throwable.class)
    public void testIntercept_ThrowsThrowable() throws Throwable {
        // Setup
        final Invocation invocation = new Invocation("target", null, new Object[]{"args"});

        // Run the test
        updateInterceptorUnderTest.intercept(invocation);
    }

    @Test
    public void testPlugin() {
        assertEquals("target", updateInterceptorUnderTest.plugin("target"));
    }

    @Test
    public void testSetProperties() {
        // Setup
        final Properties properties = new Properties();

        // Run the test
        updateInterceptorUnderTest.setProperties(properties);

        // Verify the results
    }
}
