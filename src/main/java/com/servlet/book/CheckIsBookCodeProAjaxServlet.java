package com.servlet.book;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.BookManageService;

/**
 * Servlet implementation class CheckIsBookCodeProAjaxServlet
 */
@SuppressWarnings("serial")
@WebServlet("/CheckIsBookCodeProAjaxServlet")
public class CheckIsBookCodeProAjaxServlet extends HttpServlet {
       
    public CheckIsBookCodeProAjaxServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		System.out.println("Debug> doGet() is called...");
		
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		boolean bResult = false;
		String	msg;
		
		System.out.println("Debug> CheckIsBookCodeProServlet.java - doPost() is called...");
		System.out.println("Debug> bcode : " + request.getParameter("bcode"));
		
		BookManageService bookManageService = BookManageService.getInstance();
	
		// bResult 가 true -> DB에 bcode 존재, false -> DB에 bcode 미존재
		bResult = bookManageService.checkIsBookCode(request.getParameter("bcode"));
		
		if (bResult)
			msg = "<font color='red'>&nbsp; 이미 사용중인 코드입니다.";
		else
			msg =  "&nbsp; 사용 가능한 코드입니다.";
		
		request.setAttribute("msg", msg);

		System.out.println("Debug> bResult : " + bResult);
		System.out.println("Debug> msg : " + msg);
		
		request.getRequestDispatcher("check_book_code_result.jsp").forward(request, response);		
	}
}