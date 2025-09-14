package com.servlet.member;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MemberInsertFormServlet
 */
@SuppressWarnings("serial")
@WebServlet("/MemberInsertFormServlet")
public class MemberInsertFormServlet extends HttpServlet {
       
    public MemberInsertFormServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String url = "member_insert_form_ajax.jsp";
//		String url = "member_insert_form_button_ajax.jsp";
		
		System.out.println("Debug> MemberInsertFormServlet.java - doPost() is called...");
		
		request.getRequestDispatcher(url).forward(request, response);
	}
}