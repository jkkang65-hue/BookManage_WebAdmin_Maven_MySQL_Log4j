package com.servlet.book;

import java.io.IOException;
import java.io.PrintWriter;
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
 * Servlet implementation class BookCheckOutProServlet
 */
@SuppressWarnings("serial")
@WebServlet("/BookCheckOutProServlet")
public class BookCheckOutProServlet extends HttpServlet {
       
    public BookCheckOutProServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String url;
		
		System.out.println("Debug> BookCheckOutProServlet.java - doPost() is called...");
		
		BookManageService bookManageService = BookManageService.getInstance();
		MemberManageService memberManageService = MemberManageService.getInstance();
		
		System.out.println("Debug> request.getParameter(\"memberCode\") : " + request.getParameter("memberCode"));
		System.out.println("Debug> request.getParameter(\"bookCode\") : " + request.getParameter("bookCode"));
		
		MyDateUtil myDateUtil = new MyDateUtil();
		
		if (myDateUtil.isValidDate(request.getParameter("checkOutDate"))) {
			
			//bookManageService.updateBookLendingPossible(request.getParameter("bookCode"), false);
			bookManageService.checkOutBook(request.getParameter("memberCode"),
											request.getParameter("bookCode"),
											request.getParameter("checkOutDate"));
			
			memberManageService.updateMemberLendingCountPlus(request.getParameter("memberCode"));
			
			/* 자식창을 닫고 부모창에 변경된 내용을 반영해서 새로고침 한다. */
			PrintWriter out = response.getWriter();
			
			url = "BookCheckOutAdminServlet";
			
			out.println("<script>");
			out.println("window.opener.location.href = '" + url + "';");
			out.println("window.close();");
			out.println("</script>");
			out.flush();
		}
		else {
			System.out.println("Debug> book_checkout_form.jsp is called again...");
			
			BookVO bookVO = bookManageService.getBookByBookCode(request.getParameter("bookCode"));
			List<String> memberNameList = memberManageService.getAllMemberNameList();
			
			System.out.println("Debug> bookVO : " + bookVO);
			System.out.println("Debug> memberNameList : " + memberNameList);
			System.out.println("Debug> BookCheckOutFormServlet.java -> doPost() is called...");
			System.out.println("Debug> bookCode : " + request.getParameter("bookCode"));
			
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
}