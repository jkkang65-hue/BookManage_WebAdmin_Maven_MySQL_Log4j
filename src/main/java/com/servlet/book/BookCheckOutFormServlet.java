package com.servlet.book;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.BookManageService;
import com.service.MemberManageService;
import com.util.MyDateUtil;
import com.vo.BookVO;

/**
 * Servlet implementation class BookCheckOutFormServlet
 */
@SuppressWarnings("serial")
@WebServlet("/BookCheckOutFormServlet")
public class BookCheckOutFormServlet extends HttpServlet {
       
    public BookCheckOutFormServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String url = null;
		BookManageService bookManageService = BookManageService.getInstance();
		MemberManageService memberManageService = MemberManageService.getInstance();
				
		BookVO bookVO = bookManageService.getBookByBookCode(request.getParameter("bookCode"));
		List<String> memberNameList = memberManageService.getAllMemberNameList();
		
		System.out.println("Debug> bookVO : " + bookVO);
		System.out.println("Debug> memberNameList : " + memberNameList);
		System.out.println("Debug> BookCheckOutFormServlet.java -> doPost() is called...");
		System.out.println("Debug> bookCode : " + request.getParameter("bookCode"));
		
		MyDateUtil myDateUtil = new MyDateUtil();
		
		if (bookVO != null && memberNameList != null) {
			request.setAttribute("BookVO", bookVO);
			request.setAttribute("MemberNameList", memberNameList);
			request.setAttribute("currentDate", myDateUtil.getCurrentDate());

			url = "book_checkout_form.jsp";			
		}
		else {
			request.setAttribute("msg", "Error 가 발생했습니다.");		
			url = "error_msg.jsp";
		}
		
		request.getRequestDispatcher(url).forward(request, response);
	}
}