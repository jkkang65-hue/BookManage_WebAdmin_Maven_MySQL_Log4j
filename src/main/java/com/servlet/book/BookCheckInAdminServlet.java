package com.servlet.book;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.paging.Paging;
import com.service.BookManageService;
import com.vo.BookVO;

/**
 * Servlet implementation class BookCheckInAdminServlet
 */
@SuppressWarnings("serial")
@WebServlet("/BookCheckInAdminServlet")
public class BookCheckInAdminServlet extends HttpServlet {
       
    public BookCheckInAdminServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// Paging Calculation
		int currentPageNo = 1;
		int recordsPerPage = 0;
		String url = null;
		
		BookManageService bookManageService = BookManageService.getInstance();
		
		if (request.getParameter("pages") != null)
			currentPageNo = Integer.parseInt(request.getParameter("pages"));
		
		if (request.getParameter("lines") != null)
			recordsPerPage = Integer.parseInt(request.getParameter("lines"));		

		Paging paging = new Paging(currentPageNo, recordsPerPage);
		
		int offset = (paging.getCurrentPageNo() - 1) * paging.getRecordsPerPage();
		
		List<BookVO> bookList = bookManageService.getAllLendingImpossibleBook(offset,
	              								paging.getRecordsPerPage());
		
		paging.setNumberOfRecords(bookManageService.getBookDao().getNoOfRecords());
		paging.makePaging();	
		
		System.out.println("Debug> bookList = " + bookList);
		System.out.println("Debug> NoOfRecords : " + paging.getNumberOfRecords());		
		
		if (bookList != null) {
			request.setAttribute("bookList", bookList);
			request.setAttribute("paging", paging);
			request.setAttribute("servletPath", "BookCheckInAdminServlet");			

			url = "book_check_in_list.jsp";			
		}
		else {
			request.setAttribute("msg", "Error 가 발생했습니다.");			
			url = "error_msg.jsp";
		}

		request.getRequestDispatcher(url).forward(request, response);		
	}
}