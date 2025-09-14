package com.dao;

public interface BookRentInfoDaoImpl {
	
	boolean	checkIsMemberCodeDeletable	(String memberCode);
	boolean	checkIsBookCodeDeletable	(String bookCode);

	int		insert						(String memberCode, String bookCode, String checkOutDate);
	int		updateReturnDate			(String bookCode, String checkInDate);	
}