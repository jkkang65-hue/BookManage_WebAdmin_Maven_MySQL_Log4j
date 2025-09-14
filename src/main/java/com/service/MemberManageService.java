package com.service;

import java.util.List;

import com.dao.MemberDao;
import com.vo.MemberVO;

public class MemberManageService {

	static MemberManageService	memberManageService = null;
	MemberDao					memberDao;
	
	public MemberManageService() {

//		System.out.println("Debug> MemberManageService.MemberManageService() is called...");
		
		memberDao = MemberDao.getInstance();
	}

	public MemberDao getMemberDao() {
		
		return memberDao;
	}

	public static MemberManageService getInstance() {
		
//		System.out.println("Debug> MemberManageService.getInstance() is called...");
		
		if (memberManageService == null) {
			memberManageService = new MemberManageService();
		}
		
		return memberManageService;
	}

	public List<MemberVO> getAllMemberList(int offset, int noOfRecords) {

		return memberDao.selectAllMember(offset, noOfRecords);
	}
	
	public List<String> getAllMemberNameList() {

		return memberDao.selectAllMemberName();
	}
	
	public boolean checkIsMemberCode(String memberCode) {

		return memberDao.checkIsMemberCode(memberCode);
	}
	
	@SuppressWarnings("unused")
	public void updateMemberLendingCountPlus(String memberCode) {
		
		int id = memberDao.updateMemberLendingCountPlus(memberCode);
	}
	
	public MemberVO getMemberByMemberCode(String memberCode) {
		
		return memberDao.selectMemberByMemberCode(memberCode);
	}

	public List<MemberVO> getAllStatisticsByMember(int offset, int noOfRecords) {
	
		return memberDao.selectAllStatisticsByMember(offset, noOfRecords);
	}
	
	@SuppressWarnings("unused")
	public void insertMemberVO(MemberVO memberVO) {
		
		int id = memberDao.insert(memberVO);
	}
	
	public void updateMemberVO(MemberVO memberVO) {
		
		memberDao.update(memberVO);
	}
	
	public int delete(String memberCode) {

		return memberDao.delete(memberCode);
	}
	
	
/*	public int registerMember(MemberVO memberVO) {

//		System.out.println("Debug> ################");
//		System.out.println("Debug> MemberManageService:registerMember() is called...");

		if (memberDao.selectMemberById(memberVO.getId()) != null) {
			//throw new DuplicatedIdException("ID가 중복됩니다. " + memberVO.getId());
			System.out.println("Debug> ID가 중복됩니다. " + memberVO.getId());

			return -1;
		}
		
		if (memberDao.selectMemberByRegisterNumber(
				memberVO.getRegister_number1(), memberVO.getRegister_number2()) != null) {
			System.out.println("Debug> 주민번호가 중복됩니다. "
				+ memberVO.getRegister_number1() + " - "
				+ memberVO.getRegister_number1());
			
			return -1;
		}
		
//		System.out.println("Debug> MemberManageService.registerMember() is finished...");
		
		return memberDao.insert(memberVO);				
	}
	
	public MemberVO getMemberById(String id) {

		return memberDao.selectMemberById(id);		
	}
	

	
	public void updateMember(MemberVO memberVO) {
		
		memberDao.update(memberVO);
	}
	
	public void removeMemberById(String id) {

		memberDao.remove(id);
	}*/
}