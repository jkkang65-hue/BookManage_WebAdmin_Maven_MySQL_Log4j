package com.vo;

public class BookRentInfoVO {

	String	memberCode;
	String	bookCode;
	String	lendingDate;
	String	returnDate;
	
	public String getMemberCode() {
		return memberCode;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public String getBookCode() {
		return bookCode;
	}

	public void setBookCode(String bookCode) {
		this.bookCode = bookCode;
	}

	public String getLendingDate() {
		return lendingDate;
	}

	public void setLendingDate(String lendingDate) {
		this.lendingDate = lendingDate;
	}

	public String getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(String returnDate) {
		this.returnDate = returnDate;
	}

	@Override
	public String toString() {
		return "BookRentInfoVO [memberCode=" + memberCode + ", bookCode="
				+ bookCode + ", lendingDate=" + lendingDate + ", returnDate="
				+ returnDate + "]";
	}	
}