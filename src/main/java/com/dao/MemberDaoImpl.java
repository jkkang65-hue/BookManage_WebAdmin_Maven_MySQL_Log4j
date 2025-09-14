package com.dao;

import java.util.List;

import com.vo.MemberVO;

public interface MemberDaoImpl {

	List<MemberVO>			selectAllMember(int offset, int noOfRecords);
	List<String>			selectAllMemberName();
	List<MemberVO>			selectAllStatisticsByMember(int offset, int noOfRecords);	
	
	MemberVO				selectMemberByMemberCode(String memberCode);
	boolean					checkIsMemberCode(String memberCode);
	
	int						updateMemberLendingCountPlus(String memberCode);
	
	int						insert(MemberVO memberVO);
	int						update(MemberVO memberVO);
	int						delete(String memberCode);
}