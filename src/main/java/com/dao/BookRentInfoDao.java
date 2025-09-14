package com.dao;

import java.util.HashMap;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.log4j.Logger;

import com.mybatis.MyBatisConnectionFactory;

public class BookRentInfoDao implements BookRentInfoDaoImpl {
	static BookRentInfoDao		bookRentInfoDao;
	SqlSessionFactory			sqlSessionFactory;
	final static Logger 		log = Logger.getLogger(BookDao.class);
	
	public BookRentInfoDao(SqlSessionFactory sqlSessionFactory) {

		this.sqlSessionFactory = sqlSessionFactory;
	}

	public static BookRentInfoDao getInstance() {
		
//		System.out.println("Debug> BookRentInfoDao:getInstance() is called...");
//		System.out.println("Debug> Before bookRentInfoDao : " + bookRentInfoDao);

		if (bookRentInfoDao == null) {
			bookRentInfoDao = new BookRentInfoDao(MyBatisConnectionFactory.getSqlSessionFactory()); 
		
//			System.out.println("Debug> After bookRentInfoDao : " + bookRentInfoDao);
		}	
		
		return bookRentInfoDao;
	}

	@Override
	public boolean checkIsMemberCodeDeletable(String memberCode) {
		int count = 0;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			count = session.selectOne("BookRentInfoDAO.checkIsMemberCodeDeletable", memberCode);
			
			System.out.println("Debug> count : " + count);
		} finally {
			session.close();
		}
		
		// 삭제를 원하는 member가 반납해야할 book이 있으면 삭제 불가
		return (count > 0) ? false : true;
	}

	@Override
	public boolean checkIsBookCodeDeletable(String bookCode) {
		int count = 0;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			count = session.selectOne("BookRentInfoDAO.checkIsBookCodeDeletable", bookCode);
			
			System.out.println("Debug> count : " + count);
		} finally {
			session.close();
		}
		
		// 삭제를 원하는 member가 반납해야할 book이 있으면 삭제 불가
		return (count > 0) ? false : true;
	}	
	
	@Override
	public int insert(String memberCode, String bookCode, String checkOutDate) {
		int id = -1;
		
		SqlSession session = sqlSessionFactory.openSession();
		
		HashMap<String, Object> params = new HashMap<String, Object>();

		params.put("memberCode", memberCode);
		params.put("bookCode", bookCode);
		params.put("checkOutDate", checkOutDate);
		
		try {
			id = session.insert("BookRentInfoDAO.insert", params);
		} finally {
				session.commit();
				session.close();
		}
	        
		return id;
	}

	@Override
	public int updateReturnDate(String bookCode, String checkInDate) {

		int id;
		
		SqlSession session = sqlSessionFactory.openSession();
		
		HashMap<String, Object> params = new HashMap<String, Object>();

		params.put("bookCode", bookCode);
		params.put("checkInDate", checkInDate);		
		 
        try {
			id = session.update("BookRentInfoDAO.updateReturnDate", params);
        } finally {
            session.commit();
            session.close();
        }
        
		return id;
	}
}