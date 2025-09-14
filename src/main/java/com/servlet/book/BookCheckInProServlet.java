package com.servlet.book;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.BookManageService;
import com.util.MyDateUtil;
import com.vo.ReturnViewVO;

/**
 * Servlet implementation class BookCheckInProServlet
 */
@SuppressWarnings("serial")
@WebServlet("/BookCheckInProServlet")
public class BookCheckInProServlet extends HttpServlet {
       
    public BookCheckInProServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		System.out.println("Debug> BookCheckInProServlet.java - doPost() is called...");
		
		BookManageService bookManageService = BookManageService.getInstance();
		
		System.out.println("Debug> request.getParameter(\"bookCode\") : " + request.getParameter("bookCode"));
		
		MyDateUtil myDateUtil = new MyDateUtil();

		if (myDateUtil.isValidDate(request.getParameter("checkInDate"))) {
	
			bookManageService.checkInBook(request.getParameter("bookCode"),
											request.getParameter("checkInDate"),
											true);
	
			/* 자식창을 닫고 부모창에 변경된 내용을 반영해서 새로고침 한다. */
			PrintWriter out = response.getWriter();
			
			String url = "BookCheckInAdminServlet";
			
			out.println("<script>");
			out.println("window.opener.location.href = '" + url + "';");
			out.println("window.close();");
			out.println("</script>");
			out.flush();
		}
		else {
			ReturnViewVO returnViewVO = bookManageService.getLendingImpossibleBookByBookCode(request.getParameter("bookCode"));
			
			System.out.println("Debug> BookCheckInProServlet.java -> doPost() is called...");
			System.out.println("Debug> bookCode : " + request.getParameter("bookCode"));
			System.out.println("Debug> returnViewVO : " + returnViewVO);
			
			String url = "";
			
			if (returnViewVO != null) {
				request.setAttribute("returnViewVO", returnViewVO);
				request.setAttribute("currentDate", myDateUtil.getCurrentDate());

				url = "book_checkin_form.jsp";			
			}
			
			request.getRequestDispatcher(url).forward(request, response);	
		}
	}
}