package com.servlet.member;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.MemberManageService;
import com.vo.MemberVO;
/**
 * Servlet implementation class CheckIsMemberCodeProServlet
 */
@SuppressWarnings("serial")
@WebServlet("/CheckIsMemberCodeProServlet")
public class CheckIsMemberCodeProServlet extends HttpServlet {
       
    public CheckIsMemberCodeProServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		System.out.println("Debug> doGet() is called...");
		
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		boolean bResult = false;
		
		System.out.println("Debug> CheckIsMemberCodeProServlet.java - doPost() is called...");
		System.out.println("Debug> mcode : " + request.getParameter("mcode"));
		
		MemberManageService memberManageService = MemberManageService.getInstance();
		
		MemberVO memberVO = memberManageService.getMemberByMemberCode(request.getParameter("mcode"));
		
		System.out.println("Debug> memberVO : " + memberVO);
		
		if (memberVO != null && memberVO.getMemberCode().equals(request.getParameter("mcode")))
			bResult = true;

		System.out.println("Debug> bResult = " + bResult);
		
		// xml로 결과 응답하기
		PrintWriter out = response.getWriter();
		
		response.setContentType("text/xml;charset=utf-8;");
		
		out.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
		out.println("<data>");
		out.println("<result>" + bResult + "</result>");
		out.println("</data>");
		out.close();
//		
//		/* 자식창을 닫고 부모창에 변경된 내용을 반영해서 새로고침 한다. */
//		PrintWriter out = response.getWriter();
//		
//		String url = "GetAllBookInfo";
//		
//		out.println("<script>");
//		out.println("window.opener.location.href = '" + url + "';");
//		out.println("window.close();");
//		out.println("</script>");
//		out.flush();
	}
}