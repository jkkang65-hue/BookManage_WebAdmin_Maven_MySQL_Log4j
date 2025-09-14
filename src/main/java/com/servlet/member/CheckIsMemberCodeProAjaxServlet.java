package com.servlet.member;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.MemberManageService;

/**
 * Servlet implementation class CheckIsMemberCodeAjaxProServlet
 */
@SuppressWarnings("serial")
@WebServlet("/CheckIsMemberCodeProAjaxServlet")
public class CheckIsMemberCodeProAjaxServlet extends HttpServlet {
       
    public CheckIsMemberCodeProAjaxServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		System.out.println("Debug> doGet() is called...");
		
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		boolean bResult = false;
		String msg;
		
		System.out.println("Debug> CheckIsMemberCodeAjaxProServlet.java - doPost() is called...");
		System.out.println("Debug> mcode : " + request.getParameter("mcode"));
		
		MemberManageService memberManageService = MemberManageService.getInstance();
		
		// bResult 가 true -> DB에 mcode 존재, false -> DB에 mcode 미존재
		bResult = memberManageService.checkIsMemberCode(request.getParameter("mcode"));
		
		if (bResult)
			msg = "<font color='red'>&nbsp; 이미 사용중인 코드입니다.</font>";
		else
			msg =  "&nbsp; 사용 가능한 코드입니다.";
		
		System.out.println("Debug> mbResult : " + bResult);
		
		request.setAttribute("msg", msg);
		
		System.out.println("Debug> msg : " + msg);
		
		//url = "member_insert_form_ajax.jsp";			
		
		request.getRequestDispatcher("check_member_code_result.jsp").forward(request, response);
//		
//		if (memberVO != null && memberVO.getMemberCode().equals(request.getParameter("mcode")))
//			bResult = true;
//
//		System.out.println("Debug> bResult = " + bResult);
//		
//		// xml로 결과 응답하기
//		PrintWriter out = response.getWriter();
//		
//		response.setContentType("text/xml;charset=utf-8;");
//		
//		out.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
//		out.println("<data>");
//		out.println("<result>" + bResult + "</result>");
//		out.println("</data>");
//		out.close();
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