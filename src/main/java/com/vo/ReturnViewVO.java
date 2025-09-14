package com.vo;

public class ReturnViewVO {

	String	bookCode;
	String	bookName;
	String	memberCode;
	String	memberName;
	String	lendingDate;

	public String getBookCode() {
		return bookCode;
	}

	public void setBookCode(String bookCode) {
		this.bookCode = bookCode;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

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

	public String getLendingDate() {
		return lendingDate;
	}

	public void setLendingDate(String lendingDate) {
		this.lendingDate = lendingDate;
	}

	@Override
	public String toString() {
		return "ReturnViewVO [bookCode=" + bookCode + ", bookName=" + bookName
				+ ", memberCode=" + memberCode + ", memberName=" + memberName
				+ ", lendingDate=" + lendingDate + "]";
	}	
}