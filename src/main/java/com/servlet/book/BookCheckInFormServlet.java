package com.servlet.book;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.BookManageService;
import com.util.MyDateUtil;
import com.vo.ReturnViewVO;

/**
 * Servlet implementation class BookCheckInFormServlet
 */
@SuppressWarnings("serial")
@WebServlet("/BookCheckInFormServlet")
public class BookCheckInFormServlet extends HttpServlet {
       
    public BookCheckInFormServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String url = null;
		BookManageService bookManageService = BookManageService.getInstance();

		ReturnViewVO returnViewVO = bookManageService.getLendingImpossibleBookByBookCode(request.getParameter("bookCode"));
		
		System.out.println("Debug> BookCheckInFormServlet.java -> doPost() is called...");
		System.out.println("Debug> bookCode : " + request.getParameter("bookCode"));
		System.out.println("Debug> returnViewVO : " + returnViewVO);
		
		MyDateUtil myDateUtil = new MyDateUtil();
		
		if (returnViewVO != null) {
			request.setAttribute("returnViewVO", returnViewVO);
			request.setAttribute("currentDate", myDateUtil.getCurrentDate());

			url = "book_checkin_form.jsp";			
		}
		else {
			request.setAttribute("msg", "Error 가 발생했습니다.");			
			url = "error_msg.jsp";
		}
		
		request.getRequestDispatcher(url).forward(request, response);
	}
}