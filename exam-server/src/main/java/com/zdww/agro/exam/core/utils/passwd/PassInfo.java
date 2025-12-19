package com.zdww.agro.exam.core.utils.passwd;

/**
 * 密码实体
 * ClassName: PassInfo <br/>
 * date: 2018年2月13日 下午7:13:50 <br/>
 *
 * @author Bool
 * @version
 */
public class PassInfo {
	
	//密码随机串码
	private String salt;
	
	//MD5后的密码
	private String pd;

	public PassInfo(String salt, String pd) {
		super();
		this.salt = salt;
		this.pd = pd;
	}
	
	public String getSalt() {
		return salt;
	}
	public void setSalt(String salt) {
		this.salt = salt;
	}
	public String getPd() {
		return pd;
	}
	public void setPd(String pd) {
		this.pd = pd;
	}
}

