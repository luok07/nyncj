package com.zdww.agro.manager.utils;

import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * @author lixr
 */
public class Md5Util {
	public static String encrypt(String str) throws NoSuchAlgorithmException {

		// 确定计算方法
		MessageDigest md5;
		md5 = MessageDigest.getInstance("MD5");
		md5.update(str.getBytes(Charset.forName("UTF-8")));
		return new BigInteger(1, md5.digest()).toString(16);
	}
}
