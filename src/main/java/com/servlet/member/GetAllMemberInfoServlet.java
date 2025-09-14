package com.servlet.member;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.paging.Paging;
import com.service.MemberManageService;
import com.vo.MemberVO;

@SuppressWarnings("serial")
@WebServlet("/GetAllMemberInfoServlet")
public class GetAllMemberInfoServlet extends HttpServlet {

    public GetAllMemberInfoServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// Paging Calculation
		int currentPageNo = 1;
		int recordsPerPage = 0;	
		
		String url = null;
		MemberManageService manageService = MemberManageService.getInstance();
			
		if (request.getParameter("pages") != null)
			currentPageNo = Integer.parseInt(request.getParameter("pages"));

		if (request.getParameter("lines") != null)
			recordsPerPage = Integer.parseInt(request.getParameter("lines"));
		
		Paging paging = new Paging(currentPageNo, recordsPerPage);
		
		int offset = (paging.getCurrentPageNo() - 1) * paging.getRecordsPerPage();
		
		List<MemberVO> memberList = manageService.getAllMemberList(offset,
													              paging.getRecordsPerPage());
		
		paging.setNumberOfRecords(manageService.getMemberDao().getNoOfRecords());
		paging.makePaging();		
		
		System.out.println("Debug> memberList : " + memberList);
		System.out.println("Debug> NoOfRecords : " + paging.getNumberOfRecords());
			
		if (memberList != null) {
			request.setAttribute("memberList", memberList);
			request.setAttribute("paging", paging);
			request.setAttribute("servletPath", "GetAllMemberInfoServlet");
			
			url = "member_list.jsp";
		}
		
		request.getRequestDispatcher(url).forward(request, response);
//		RequestDispatcher rd = request.getRequestDispatcher(url);
//		rd.forward(request, response);
	}
}