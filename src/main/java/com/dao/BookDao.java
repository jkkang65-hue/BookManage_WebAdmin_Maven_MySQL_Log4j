package com.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.log4j.Logger;

import com.mybatis.MyBatisConnectionFactory;
import com.vo.BookVO;
import com.vo.ReturnViewVO;

public class BookDao implements BookDaoImpl {

	static BookDao		bookDao;
	SqlSessionFactory	sqlSessionFactory;
	final static Logger log = Logger.getLogger(BookDao.class);
	
	int 			noOfRecords;
	
	public BookDao(SqlSessionFactory sqlSessionFactory) {

		this.sqlSessionFactory = sqlSessionFactory;
	}

	public int getNoOfRecords() {

		return noOfRecords;
	}
	
	public static BookDao getInstance() {
		
//		System.out.println("Debug> BookDao:getInstance() is called...");
//		System.out.println("Debug> Before bookDao : " + bookDao);

		if (bookDao == null) {
			bookDao = new BookDao(MyBatisConnectionFactory.getSqlSessionFactory()); 
		
//			System.out.println("Debug> After bookDao : " + bookDao);
		}	
		
		return bookDao;
	}	

	@Override
	public List<BookVO> selectAllBook(int offset, int noOfRecords) {

		List<BookVO> bookList = new ArrayList<BookVO>();
		SqlSession session = sqlSessionFactory.openSession();
		
		HashMap<String, Object> params = new HashMap<String, Object>();

		params.put("offset", offset);
		params.put("noOfRecords", noOfRecords);
		
		try {
			bookList = session.selectList("BookDAO.selectAllBook", params);
			this.noOfRecords = session.selectOne("BookDAO.selectTotalRecords");
		} finally {
			session.close();
		}
		
		return bookList;
	}

	@Override
	public List<BookVO> selectAllLendingPossibleBook(int offset, int noOfRecords) {
		
		List<BookVO> bookList = new ArrayList<BookVO>();
		SqlSession session = sqlSessionFactory.openSession();
		
		HashMap<String, Object> params = new HashMap<String, Object>();

		params.put("offset", offset);
		params.put("noOfRecords", noOfRecords);		
		
		try {
			bookList = session.selectList("BookDAO.selectAllLendingPossibleBook", params);
			this.noOfRecords = session.selectOne("BookDAO.selectTotalRecords");
		} finally {
			session.close();
		}
		
		return bookList;
	}

	@Override
	public List<BookVO> selectAllLendingImpossibleBook(int offset, int noOfRecords) {
		List<BookVO> bookList = new ArrayList<BookVO>();
		SqlSession session = sqlSessionFactory.openSession();
		
		HashMap<String, Object> params = new HashMap<String, Object>();

		params.put("offset", offset);
		params.put("noOfRecords", noOfRecords);		
		
		try {
			bookList = session.selectList("BookDAO.selectAllLendingImpossibleBook", params);
			this.noOfRecords = session.selectOne("BookDAO.selectTotalRecords");
		} finally {
			session.close();
		}
		
		return bookList;
	}

	@Override
	public BookVO selectBookByBookCode(String bookCode) {
		
		BookVO bookVO = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			bookVO = session.selectOne("BookDAO.selectBookByBookCode", bookCode);
		} finally {
			session.close();
		}
		
		return bookVO;
	}
	
	@Override
	public ReturnViewVO selectLendingImpossibleBookByBookCode(String bookCode) {
		ReturnViewVO returnViewVO = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			returnViewVO = (ReturnViewVO)session.selectOne("BookDAO.selectLendingImpossibleBookByBookCode", bookCode);
			
		} finally {
			session.close();
		}
		
		return returnViewVO;
	}	

	@Override
	public boolean checkIsBookCode(String bookCode) {
		int count = 0;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			count = session.selectOne("BookDAO.checkIsBookCode", bookCode);
			
			System.out.println("Debug> count : " + count);
		} finally {
			session.close();
		}
		
		return (count > 0) ? true : false;
	}	

	@Override
	public List<BookVO> selectAllStatisticsByBook(int offset, int noOfRecords) {

		List<BookVO> bookList = new ArrayList<BookVO>();
		SqlSession session = sqlSessionFactory.openSession();
		
		HashMap<String, Object> params = new HashMap<String, Object>();

		params.put("offset", offset);
		params.put("noOfRecords", noOfRecords);	
		
		try {
			bookList = session.selectList("BookDAO.selectAllStatisticsByBook", params);
			this.noOfRecords = session.selectOne("BookDAO.selectTotalRecords");
		} finally {
			session.close();
		}
		
		return bookList;	
	}
	
	@SuppressWarnings("unused")
	@Override
	public void update(BookVO bookVO) {

		SqlSession session = sqlSessionFactory.openSession();
		 
        try {
        	int id = session.update("BookDAO.update", bookVO);
        } finally {
            session.commit();
            session.close();
        }	
	}

	@Override
	public int insert(BookVO bookVO) {
		int id = -1;
			
		SqlSession session = sqlSessionFactory.openSession();
			 
		try {
			id = session.insert("BookDAO.insert", bookVO);
		} finally {
				session.commit();
				session.close();
		}
	        
		return id;
	}

	@Override
	public int updateBookLendingPossible(String bookCode, boolean trueFalse) {
		
		int id;
		
		SqlSession session = sqlSessionFactory.openSession();
		HashMap<String, Object> params = new HashMap<String, Object>();
		
		params.put("bookCode", bookCode);
		params.put("trueFalse", trueFalse);
		 
        try {
			id = session.update("BookDAO.updateBookLendingPossible", params);
        } finally {
            session.commit();
            session.close();
        }
        
        return id;
	}

	@Override
	public int updateBookLendingCountPlus(String bookCode) {

		int id;
		
		SqlSession session = sqlSessionFactory.openSession();
		 
        try {
			id = session.update("BookDAO.updateBookLendingCountPlus", bookCode);
        } finally {
            session.commit();
            session.close();
        }
        
        return id;
	}

	@Override
	public int delete(String bookCode) {
		
		int count;
		SqlSession session = sqlSessionFactory.openSession();

		try {
			
			// delete()는 삭제한 row수를 return 
			count = session.delete("BookDAO.delete", bookCode);
		} finally {
			session.commit();
			session.close();
		}

//		System.out.println("Debug> count : " + count);
		
		return count;
	}
}