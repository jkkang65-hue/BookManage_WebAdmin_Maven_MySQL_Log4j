package com.service;

import java.util.List;

import com.dao.BookDao;
import com.dao.BookRentInfoDao;
import com.vo.BookVO;
import com.vo.ReturnViewVO;

public class BookManageService {

	static BookManageService	bookManageService = null;
	BookDao						bookDao;
	BookRentInfoDao				bookRentInfoDao;
	
	public BookManageService() {

		bookDao = BookDao.getInstance();
		bookRentInfoDao = BookRentInfoDao.getInstance();
	}
	
	public BookDao getBookDao() {

		return bookDao;
	}
	
	public static BookManageService getInstance() {
		
		if (bookManageService == null) {
			bookManageService = new BookManageService();
		}
		
		return bookManageService;
	}
	
	public List<BookVO> getAllBookList(int offset, int noOfRecords) {
	
		return bookDao.selectAllBook(offset, noOfRecords);
	}
		
	public List<BookVO> getAllLendingPossibleBook(int offset, int noOfRecords) {
		
		return bookDao.selectAllLendingPossibleBook(offset, noOfRecords);
	}

	public List<BookVO> getAllLendingImpossibleBook(int offset, int noOfRecords) {
		
		return bookDao.selectAllLendingImpossibleBook(offset, noOfRecords);
	}

	public ReturnViewVO getLendingImpossibleBookByBookCode(String bookCode) {
		
		return bookDao.selectLendingImpossibleBookByBookCode(bookCode);
	}	

	public BookVO getBookByBookCode(String bookCode) {
		
		return bookDao.selectBookByBookCode(bookCode);
	}

	public boolean checkIsBookCode(String bookCode) {

		return bookDao.checkIsBookCode(bookCode);
	}

	public List<BookVO> getAllStatisticsByBook(int offset, int noOfRecords) {
		
		return bookDao.selectAllStatisticsByBook(offset, noOfRecords);
	}
	
	public void insertBookVO(BookVO bookVO) {
		
		bookDao.insert(bookVO);
	}
	
	public void updateBookVO(BookVO bookVO) {
	
		bookDao.update(bookVO);
	}
	
	public int delete(String bookCode) {

		return bookDao.delete(bookCode);
	}	
	
	public void updateBookLendingPossible(String bookCode, boolean trueFalse) {
		
		bookDao.updateBookLendingPossible(bookCode, trueFalse);
		
		// 대출이면 대출횟수 1 증가
		if (trueFalse == false) {
			
			System.out.println("Debug> trueFalse : " + trueFalse);
			
			bookDao.updateBookLendingCountPlus(bookCode);
		}
	}
	
	public boolean checkIsMemberCodeDeletable(String memberCode) {

		return bookRentInfoDao.checkIsMemberCodeDeletable(memberCode);
	}
	
	public boolean checkIsBookCodeDeletable(String bookCode) {

		return bookRentInfoDao.checkIsBookCodeDeletable(bookCode);
	}	
	
	@SuppressWarnings("unused")
	public void checkOutBook(String memberCode, String bookCode, String checkOutDate)
	{
		System.out.println("Debug> BookManageService.java - checkOutBook() is called...");
		
		updateBookLendingPossible(bookCode, false);
		
		int id = bookRentInfoDao.insert(memberCode, bookCode, checkOutDate);		
	}
	
	@SuppressWarnings("unused")
	public void checkInBook(String bookCode, String checkInDate, boolean trueFalse)
	{
		System.out.println("Debug> BookManageService.java - checkInBook() is called...");
		
		updateBookLendingPossible(bookCode, trueFalse);
		
		int id = bookRentInfoDao.updateReturnDate(bookCode, checkInDate);
	}
}