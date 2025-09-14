package com.servlet.member;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import com.paging.Paging;
import com.service.MemberManageService;
import com.vo.MemberVO;

@SuppressWarnings("serial")
@WebServlet("/LoadMemberJsonGridDataServlet")
public class LoadMemberJsonGridDataServlet extends HttpServlet {

    public LoadMemberJsonGridDataServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	@SuppressWarnings("unchecked")
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// Paging Calculation
		int currentPageNo = 1;
		int recordsPerPage = 0;	
		
		MemberManageService manageService = MemberManageService.getInstance();
			
		if (request.getParameter("page") != null)
			currentPageNo = Integer.parseInt(request.getParameter("page"));

		if (request.getParameter("rows") != null)
			recordsPerPage = Integer.parseInt(request.getParameter("rows"));
		
		Paging paging = new Paging(currentPageNo, recordsPerPage);
		
		int offset = (paging.getCurrentPageNo() - 1) * paging.getRecordsPerPage();
		
		List<MemberVO> memberList = manageService.getAllMemberList(offset, paging.getRecordsPerPage());
		
		paging.setNumberOfRecords(manageService.getMemberDao().getNoOfRecords());
		paging.makePaging();		
		
		System.out.println("Debug> memberList : " + memberList);
		System.out.println("Debug> NoOfRecords : " + paging.getNumberOfRecords());
//			
//		if (memberList != null) {
//			request.setAttribute("memberList", memberList);
//			request.setAttribute("paging", paging);
//			request.setAttribute("servletPath", "GetAllMemberInfoServlet");
//			
//			url = "member_list.jsp";
//		}
//		
//		request.getRequestDispatcher(url).forward(request, response);
////		RequestDispatcher rd = request.getRequestDispatcher(url);
////		rd.forward(request, response);
//		
		
		
		
		
		
		
		System.out.println("Debug> Before JSON : " + memberList);
		
		// Send to HTTP
//		response.setContentType("text/html; charset=EUC-KR");
//		response.setContentType("text/html; charset=UTF8");
	
		response.setContentType("application/json; charset=UTF8");
		
		PrintWriter out = response.getWriter();
//		out.print(JSONValue.toJSONString(memberList));
//		out.print(JSONArray.toJSONString(memberList));
		
		JSONArray jsonArray = new JSONArray();
		
		for (MemberVO m : memberList) {
			System.out.println("Debug> " + m);
			
			JSONObject jsonObject = new JSONObject();
			jsonObject.put("memberCode", m.getMemberCode());
			jsonObject.put("memberName", m.getMemberName());
			jsonObject.put("memberEmail", m.getMemberEmail());
			jsonObject.put("memberTel", m.getMemberTel());
			jsonObject.put("memberLendingCount", m.getMemberLendingCount());
			
			jsonArray.add(jsonObject);			
		}
	
		JSONObject json = new JSONObject();
		
		json.put("page", paging.getCurrentPageNo());
		json.put("total", paging.getFinalPageNo());
		json.put("records", paging.getNumberOfRecords());
		json.put("rows", jsonArray);		
		
//		out.print(json.toString());

		
//		out.println(JSONValue.toJSONString("page:" + paging.getCurrentPageNo()));
//		out.println(JSONValue.toJSONString("total:" + paging.getFinalPageNo()));
//		out.println(JSONValue.toJSONString("records:" + paging.getNumberOfRecords()));
		
//		out.print(jsonArray.toJSONString());
		out.print(json.toJSONString());		
		
//		System.out.println("Debug> After JSON : " + json.toString());
//		System.out.println("Debug> After JSON : " + json.toJSONString());
//		System.out.println("Debug> After JSON : " + jsonArray.toJSONString());
		System.out.println("Debug> After JSON : " + json.toJSONString());
	}
}