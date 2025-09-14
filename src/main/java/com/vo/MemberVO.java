package com.vo;

public class MemberVO {
	String	memberCode;
	String	memberName;
	String	memberEmail;
	String	memberTel;
	int		memberLendingCount;
	
	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}

	public String getMemberEmail() {
		return memberEmail;
	}

	public void setMemberEmail(String memberEmail) {
		this.memberEmail = memberEmail;
	}

	public String getMemberTel() {
		return memberTel;
	}

	public void setMemberTel(String memberTel) {
		this.memberTel = memberTel;
	}

	public int getMemberLendingCount() {
		return memberLendingCount;
	}

	public void setMemberLendingCount(int memberLendingCount) {
		this.memberLendingCount = memberLendingCount;
	}

	@Override
	public String toString() {
		return "MemberVO [memberCode=" + memberCode + ", memberName="
				+ memberName + ", memberEmail=" + memberEmail + ", memberTel="
				+ memberTel + ", memberLendingCount=" + memberLendingCount + "]";
	}
}