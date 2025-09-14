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
 * Servlet implementation class MemberInsertProServlet
 */
@SuppressWarnings("serial")
@WebServlet("/MemberInsertProServlet")
public class MemberInsertProServlet extends HttpServlet {
       
    public MemberInsertProServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		System.out.println("Debug> MemberInsertProServlet.java - doPost() is called...");
		
		MemberManageService memberManageService = MemberManageService.getInstance();

		MemberVO memberVO = new MemberVO();

		memberVO.setMemberCode(request.getParameter("memberCode"));
		memberVO.setMemberName(request.getParameter("memberName"));
		memberVO.setMemberEmail(request.getParameter("memberEmail"));
		memberVO.setMemberTel(request.getParameter("memberTel"));
		
		boolean bResult = memberManageService.checkIsMemberCode(request.getParameter("memberCode"));
		
		// 다시한번 중복된 memberCode인지 확인
		// bResult 가 true -> DB에 mcode 존재, false -> DB에 mcode 미존재
		if (!bResult) {
			memberManageService.insertMemberVO(memberVO);
		
			System.out.println("Debug> MemberInsertProServlet -> memberVO = " + memberVO);		
			
			/* 자식창을 닫고 부모창에 변경된 내용을 반영해서 새로고침 한다. */
			PrintWriter out = response.getWriter();
			
			String url = "GetAllMemberInfoServlet";
			
			out.println("<script>");
			out.println("window.opener.location.href = '" + url + "';");
			out.println("window.close();");
			out.println("</script>");
			out.flush();
		}
		else {
			/* 자식창을 닫고 부모창에 변경된 내용을 반영해서 새로고침 한다. */
//			PrintWriter out = response.getWriter();
			
			//String url = "GetAllMemberInfo";
			
//			out.println("<script>");
			//out.println("window.opener.location.href = '" + url + "';");
			//out.println("window.close();");
//			out.println("alert('Hello')");
//			out.println("</script>");
			//out.flush();
			//}
			request.setAttribute("msg", "<font color='red'>&nbsp; 이미 사용중인 코드입니다.</font>");
			
			request.getRequestDispatcher("member_insert_form_ajax.jsp").forward(request, response);
		}
		
	}
}