package com.servlet.member;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.MemberManageService;
import com.vo.MemberVO;

/**
 * Servlet implementation class MemberUpdateFormServlet
 */
@SuppressWarnings("serial")
@WebServlet("/MemberUpdateFormServlet")
public class MemberUpdateFormServlet extends HttpServlet {
       
    public MemberUpdateFormServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String url = null;
		MemberManageService memberManageService = MemberManageService.getInstance();

		MemberVO memberVO = memberManageService.getMemberByMemberCode(request.getParameter("memberCode"));
		
		System.out.println("Debug> memberVO = " + memberVO);		
		
		if (memberVO != null) {
			request.setAttribute("memberVO", memberVO);

			url = "member_update_form.jsp";			
		}
		
		request.getRequestDispatcher(url).forward(request, response);
	}
}