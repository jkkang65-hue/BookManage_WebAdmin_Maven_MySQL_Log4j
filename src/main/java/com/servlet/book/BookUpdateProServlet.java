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
 * Servlet implementation class BookUpdateProServlet
 */
@SuppressWarnings("serial")
@WebServlet("/BookUpdateProServlet")
public class BookUpdateProServlet extends HttpServlet {
       
    public BookUpdateProServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		BookManageService bookManageService = BookManageService.getInstance();

		BookVO bookVO = new BookVO();

		bookVO.setBookCode(request.getParameter("bookCode"));
		bookVO.setBookName(request.getParameter("bookName"));
		bookVO.setBookAuthor(request.getParameter("bookAuthor"));
		bookVO.setBookMade(request.getParameter("bookMade"));
		bookVO.setBookPrice(Integer.parseInt(request.getParameter("bookPrice")));
		
		bookManageService.updateBookVO(bookVO);
		
		System.out.println("Debug> BookUpdateProServlet -> bookVO = " + bookVO);		
		
		/* 자식창을 닫고 부모창에 변경된 내용을 반영해서 새로고침 한다. */
		PrintWriter out = response.getWriter();
		
		String url = "GetAllBookInfoServlet";
		
		out.println("<script>");
		out.println("window.opener.location.href = '" + url + "';");
		out.println("window.close();");
		out.println("</script>");
		out.flush();
	}
}