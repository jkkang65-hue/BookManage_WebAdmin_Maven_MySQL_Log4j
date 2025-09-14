package com.servlet.book;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.BookManageService;
import com.vo.BookVO;

/**
 * Servlet implementation class CheckIsBookCodeProServlet
 */
@SuppressWarnings("serial")
@WebServlet("/CheckIsBookCodeProServlet")
public class CheckIsBookCodeProServlet extends HttpServlet {
       
    public CheckIsBookCodeProServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		System.out.println("Debug> doGet() is called...");
		
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		boolean bResult = false;
		
		System.out.println("Debug> CheckIsBookCodeProServlet.java - doPost() is called...");
		System.out.println("Debug> bcode : " + request.getParameter("bcode"));
		
		BookManageService bookManageService = BookManageService.getInstance();
	
		BookVO bookVO = bookManageService.getBookByBookCode(request.getParameter("bcode"));
		
		System.out.println("Debug> bookVO : " + bookVO);
		
		if (bookVO != null && bookVO.getBookCode().equals(request.getParameter("bcode")))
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
	}
}