package com.zdww.agro.exam;

import com.zdww.agro.exam.aspect.mybatis.QueryInterceptor;
import org.apache.ibatis.plugin.Invocation;
import org.junit.Before;
import org.junit.Test;

import java.util.Properties;

import static org.junit.Assert.assertEquals;

public class QueryInterceptorTest {

    private QueryInterceptor queryInterceptorUnderTest;

    @Before
    public void setUp() throws Exception {
        queryInterceptorUnderTest = new QueryInterceptor();
    }

    @Test
    public void testIntercept() throws Throwable {
        // Setup
        final Invocation invocation = new Invocation("target", null, new Object[]{"args"});

        // Run the test
        final Object result = queryInterceptorUnderTest.intercept(invocation);

        // Verify the results
    }

    @Test(expected = Throwable.class)
    public void testIntercept_ThrowsThrowable() throws Throwable {
        // Setup
        final Invocation invocation = new Invocation("target", null, new Object[]{"args"});

        // Run the test
        queryInterceptorUnderTest.intercept(invocation);
    }

    @Test
    public void testPlugin() {
        assertEquals("result", queryInterceptorUnderTest.plugin("target"));
    }

    @Test
    public void testSetProperties() {
        // Setup
        final Properties properties = new Properties();

        // Run the test
        queryInterceptorUnderTest.setProperties(properties);

        // Verify the results
    }
}
