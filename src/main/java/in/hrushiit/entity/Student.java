package in.hrushiit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
	@Id
	private Integer stdId;
	private String stdName;
	private String stdEmail;
	private String stdPhoneno;
	public int getStdId() {
		return stdId;
	}
	public void setStdId(Integer stdId) {
		this.stdId = stdId;
	}
	public String getStdName() {
		return stdName;
	}
	public void setStdName(String stdName) {
		this.stdName = stdName;
	}
	public String getStdEmail() {
		return stdEmail;
	}
	public void setStdEmail(String stdEmail) {
		this.stdEmail = stdEmail;
	}
	public String getStdPhoneno() {
		return stdPhoneno;
	}
	public void setStdPhoneno(String stdPhoneno) {
		this.stdPhoneno = stdPhoneno;
	}
	@Override
	public String toString() {
		return "Student [stdId=" + stdId + ", stdName=" + stdName + ", stdEmail=" + stdEmail + ", stdPhoneno="
				+ stdPhoneno + "]";
	}
	

}
