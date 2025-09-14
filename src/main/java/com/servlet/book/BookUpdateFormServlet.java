package com.servlet.book;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.BookManageService;
import com.vo.BookVO;

/**
 * Servlet implementation class BookUpdateFormServlet
 */
@SuppressWarnings("serial")
@WebServlet("/BookUpdateFormServlet")
public class BookUpdateFormServlet extends HttpServlet {
       
    public BookUpdateFormServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String url = null;
		BookManageService bookManageService = BookManageService.getInstance();

		BookVO bookVO = bookManageService.getBookByBookCode(request.getParameter("bookCode"));
		
		System.out.println("Debug> bookVO = " + bookVO);		
		
		if (bookVO != null) {
			request.setAttribute("bookVO", bookVO);

			url = "book_update_form.jsp";			
		}
		else {
			request.setAttribute("msg", "Error 가 발생했습니다.");			
			url = "error_msg.jsp";
		}
		
		request.getRequestDispatcher(url).forward(request, response);
	}
}