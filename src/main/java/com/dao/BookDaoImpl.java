package com.dao;

import java.util.List;

import com.vo.BookVO;
import com.vo.ReturnViewVO;

public interface BookDaoImpl {

	List<BookVO>		selectAllBook(int offset, int noOfRecords);
	List<BookVO>		selectAllLendingPossibleBook(int offset, int noOfRecords);
	List<BookVO>		selectAllLendingImpossibleBook(int offset, int noOfRecords);
	List<BookVO>		selectAllStatisticsByBook(int offset, int noOfRecords);
	
	ReturnViewVO		selectLendingImpossibleBookByBookCode(String bookCode);
	BookVO				selectBookByBookCode(String bookCode);
	
	boolean				checkIsBookCode(String bookCode);
	
	int					updateBookLendingPossible(String bookCode, boolean trueFalse);
	int					updateBookLendingCountPlus(String bookCode);

	int					insert			(BookVO bookVO);
	void				update			(BookVO bookVO);
	int					delete			(String bookCode);
}