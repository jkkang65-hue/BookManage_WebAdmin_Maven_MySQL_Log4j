package com.servlet.member;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.BookManageService;
import com.service.MemberManageService;

/**
 * Servlet implementation class MemberDeleteProServlet
 */
@SuppressWarnings("serial")
@WebServlet("/MemberDeleteProServlet")
public class MemberDeleteProServlet extends HttpServlet {
       
    public MemberDeleteProServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		boolean bResult = false;
		
		System.out.println("Debug> MemberDeleteProServlet.java - doPost() is called...");

		MemberManageService memberManageService = MemberManageService.getInstance();
//
//		MemberVO memberVO = new MemberVO();
//
//		memberVO.setMemberCode(request.getParameter("memberCode"));
		
		BookManageService bookManageService = BookManageService.getInstance();		

		// bResult 가 true -> 삭제가능, false -> 삭제불가능
		bResult = bookManageService.checkIsMemberCodeDeletable(request.getParameter("memberCode"));
		
		System.out.println("Debug> bResult : " + bResult);
		
		if (bResult) {
			
			int count = memberManageService.delete(request.getParameter("memberCode"));
			
			System.out.println("Debug> MemberDeleteProServlet.java - count : " + count);
			
			request.getRequestDispatcher("GetAllMemberInfoServlet").forward(request, response);
		}
		else {
			
			System.out.println("Debug> MemberDeleteProServlet.java - bResult : " + bResult);
			
			// 팝업창 띄우기
			PrintWriter out = response.getWriter();
			
			out.println("<html>");
			out.println("<body>");
			out.println("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">");
			
			out.println("<script>");
//			out.println("window.open('error_msg1.jsp', '', 'width=400, height=300, menubar=no, status=no, toolbar=no')");
//			out.println("location.href = '" + "GetAllMemberInfo" + "';");
			
			out.println("var popwin = window.open('error_msg1.jsp', '', 'width=400, height=300, menubar=no, status=no, toolbar=no')");
			
			// 3000 ms = 3 초
			out.println("setTimeout("
					 	+ "function() {"
					 	+ "popwin.close();"
					 	+ "location.href = '" + "GetAllMemberInfoServlet" + "';"
					 	+ "}, 2000)"
					 	);			
			
			out.println("</script>");
			out.println("</body>");
			out.println("</html>");
			
//			out.flush();			
			
//			request.setAttribute("msg", "<font color='red'>&nbsp; 삭제하기전에 책을 반납해주세요.");
//			request.getRequestDispatcher("book_insert_form_ajax.jsp").forward(request, response);
		}			
	}
}