package com.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.log4j.Logger;

import com.mybatis.MyBatisConnectionFactory;
import com.vo.MemberVO;

public class MemberDao implements MemberDaoImpl {

	static MemberDao memberDao;
	SqlSessionFactory sqlSessionFactory = null;
	final static Logger log = Logger.getLogger(MemberDao.class);
	
	int 			noOfRecords;	
	
	public MemberDao(SqlSessionFactory sqlSessionFactory) {

		this.sqlSessionFactory = sqlSessionFactory;
	}
	
	public int getNoOfRecords() {

		return noOfRecords;
	}
	
	public static MemberDao getInstance() {
		
//		System.out.println("Debug> MemberDao:getInstance() is called...");
		
		if (memberDao == null) {
//			System.out.println("Debug> memberDao : " + memberDao);
			
			memberDao = new MemberDao(MyBatisConnectionFactory.getSqlSessionFactory());
		}
		
//		System.out.println("Debug> memberDao : " + memberDao);
		
		return memberDao;
	}
	
	@Override
	public List<MemberVO> selectAllMember(int offset, int noOfRecords) {

		List<MemberVO> list = new ArrayList<MemberVO>();
		SqlSession session = sqlSessionFactory.openSession();
		
		HashMap<String, Object> params = new HashMap<String, Object>();

		params.put("offset", offset);
		params.put("noOfRecords", noOfRecords);
		
		try {
			list = session.selectList("MemberDAO.selectAllMember", params);
			this.noOfRecords = session.selectOne("MemberDAO.selectTotalRecords");			
		} finally {
			session.close();
		}
		
		return list;
	}

	@Override
	public List<String> selectAllMemberName() {
		
		List<String> list = new ArrayList<String>();
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			list = session.selectList("MemberDAO.selectAllMemberName");
		} finally {
			session.close();
		}
		
		return list;
	}

	@Override
	public int updateMemberLendingCountPlus(String memberCode) {

		int id;
		
		SqlSession session = sqlSessionFactory.openSession();
		 
        try {
			id = session.update("MemberDAO.updateMemberLendingCountPlus", memberCode);
        } finally {
            session.commit();
            session.close();
        }
        
        return id;
	}

	@Override
	public MemberVO selectMemberByMemberCode(String memberCode) {

		MemberVO memberVO = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			memberVO = session.selectOne("MemberDAO.selectMemberByMemberCode", memberCode);
		} finally {
			session.close();
		}
		
		return memberVO;
	}
	
	@Override
	public List<MemberVO> selectAllStatisticsByMember(int offset, int noOfRecords) {

		List<MemberVO> memberList = new ArrayList<MemberVO>();
		SqlSession session = sqlSessionFactory.openSession();
		
		HashMap<String, Object> params = new HashMap<String, Object>();

		params.put("offset", offset);
		params.put("noOfRecords", noOfRecords);	
		
		try {
			memberList = session.selectList("MemberDAO.selectAllStatisticsByMember", params);
			this.noOfRecords = session.selectOne("MemberDAO.selectTotalRecords");
		} finally {
			session.close();
		}
		
		return memberList;	
	}	

	@Override
	public int update(MemberVO memberVO) {

		int id;
		SqlSession session = sqlSessionFactory.openSession();
		 
        try {
        	id = session.update("MemberDAO.update", memberVO);
        } finally {
            session.commit();
            session.close();
        }
        
        return id;
	}

	@Override
	public int insert(MemberVO memberVO) {
		int id = -1;
		
		SqlSession session = sqlSessionFactory.openSession();
		
		System.out.println("Debug> MemberDao.java - insert() is called...");
		 
        try {
            id = session.insert("MemberDAO.insert", memberVO);
            
            System.out.println("Debug> MemberDao.java - insert() - id : " + id);
        } finally {
            session.commit();
            session.close();
        }
        
        return id;
	}
	
	@Override
	public int delete(String memberCode) {
		
		int count;
		SqlSession session = sqlSessionFactory.openSession();

		try {
			
			// delete()는 삭제한 row수를 return 
			count = session.delete("MemberDAO.delete", memberCode);
		} finally {
			session.commit();
			session.close();
		}

//		System.out.println("Debug> count : " + count);
		
		return count;
	}

	@Override
	public boolean checkIsMemberCode(String memberCode) {

		int count = 0;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			count = session.selectOne("MemberDAO.checkIsMemberCode", memberCode);
			
			System.out.println("Debug> count : " + count);
		} finally {
			session.close();
		}
		
		return (count > 0) ? true : false;
	}

/*	@Override
	public MemberVO selectMemberById(String id) {
		MemberVO memberVO = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		try {
			memberVO = session.selectOne("MemberVO.selectMemberById", id);
		} finally {
			session.close();
		}
		
		return memberVO;	
	}	

	public Object selectMemberByRegisterNumber(String register_number1,
												String register_number2) {

		MemberVO memberVO = null;
		SqlSession session = sqlSessionFactory.openSession();
		
		HashMap<String, Object> params = new HashMap<String, Object>();

		params.put("register_number1", register_number1);
		params.put("register_number2", register_number2);
		
		try {
			memberVO = session.selectOne("MemberVO.selectMemberByRegisterNumber", params);
		} finally {
			session.close();
		}
		
		return memberVO;
	}	
	
	@Override
	public int insert(MemberVO member) {
		int id = -1;
		
		SqlSession session = sqlSessionFactory.openSession();
		 
        try {
            id = session.insert("MemberVO.insert", member);
        } finally {
            session.commit();
            session.close();
        }
        
        return id;
	}

	@Override
	public void update(MemberVO memberVO) {

		SqlSession session = sqlSessionFactory.openSession();
		 
        try {
        	int id = session.update("MemberVO.update", memberVO);
        } finally {
            session.commit();
            session.close();
        }		
	}
*/
}