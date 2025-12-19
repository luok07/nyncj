package com.zdww.agro.exam;

import com.zdww.agro.exam.ability.shiro.jwt.JwtUtils;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class JwtUtilsTest {

    @Test
    public void testVerify() {
        assertFalse(JwtUtils.verify("token", "username"));
    }

    @Test
    public void testGetUsername() {
        assertEquals("result", JwtUtils.getUsername("token"));
    }

    @Test
    public void testSign() {
        assertEquals("result", JwtUtils.sign("username"));
    }
}
