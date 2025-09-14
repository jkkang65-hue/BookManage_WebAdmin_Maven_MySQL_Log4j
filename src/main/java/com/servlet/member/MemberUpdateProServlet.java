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
 * Servlet implementation class MemberUpdateProServlet
 */
@SuppressWarnings("serial")
@WebServlet("/MemberUpdateProServlet")
public class MemberUpdateProServlet extends HttpServlet {
       
    public MemberUpdateProServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		MemberManageService memberManageService = MemberManageService.getInstance();

		MemberVO memberVO = new MemberVO();

		memberVO.setMemberCode(request.getParameter("memberCode"));
		memberVO.setMemberName(request.getParameter("memberName"));
		memberVO.setMemberEmail(request.getParameter("memberEmail"));
		memberVO.setMemberTel(request.getParameter("memberTel"));
				
		memberManageService.updateMemberVO(memberVO);
		
		System.out.println("Debug> MemberUpdateProServlet -> memberVO = " + memberVO);		
		
		/* 자식창을 닫고 부모창에 변경된 내용을 반영해서 새로고침 한다. */
		PrintWriter out = response.getWriter();
		
		String url = "GetAllMemberInfoServlet";
		
		out.println("<script>");
		out.println("window.opener.location.href = '" + url + "';");
		out.println("window.close();");
		out.println("</script>");
		out.flush();
	}
}