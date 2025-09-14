package com.servlet.book;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.simple.JSONValue;

import com.service.MemberManageService;

/**
 * Servlet implementation class LoadJsonSelectOptionServlet
 */
@WebServlet("/LoadJsonSelectOptionServlet")
public class LoadJsonSelectOptionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoadJsonSelectOptionServlet() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		MemberManageService memberManageService = MemberManageService.getInstance();
				
		List<String> memberNameList = memberManageService.getAllMemberNameList();
		
		System.out.println("Debug> memberNameList : " + memberNameList);
		
//		// JSon data
//		@SuppressWarnings("rawtypes")
//		List<HashMap> list = new ArrayList<HashMap>();
//
//		HashMap<String, String> map;		
//		
//		//for (String name : memberNameList) {
//		for (int i=0; i<memberNameList.size(); i++) {
//			map = new HashMap<String, String>();
//			
//			map.put("member_code", memberNameList.get(i));
//			map.put("member_name", memberNameList.get(i));
//			list.add(map);
//		}
//
//				
//		map.put("name", "강은솔");
//		list.add(map);
//
//		map = new HashMap<String, String>();		
//		map.put("name", "강다은");
//		list.add(map);
	

		System.out.println("Debug> Before JSON : " + memberNameList);
		
		// Send to HTTP
//		response.setContentType("text/html; charset=EUC-KR");
//		response.setContentType("text/html; charset=UTF8");
	
		response.setContentType("application/json; charset=UTF8");
		
		PrintWriter out = response.getWriter();
		out.print(JSONValue.toJSONString(memberNameList));
		
		System.out.println("Debug> After JSON : " + JSONValue.toJSONString(memberNameList));
	}
}