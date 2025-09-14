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
 * Servlet implementation class BookInsertProServlet
 */
@SuppressWarnings("serial")
@WebServlet("/BookInsertProServlet")
public class BookInsertProServlet extends HttpServlet {
       
    public BookInsertProServlet() {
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

		boolean bResult = bookManageService.checkIsBookCode(request.getParameter("bookCode"));
		
		// 다시한번 중복된 memberCode인지 확인
		// bResult 가 true -> DB에 bcode 존재, false -> DB에bcode 미존재
		if (!bResult) {
			bookManageService.insertBookVO(bookVO);
		
			System.out.println("Debug> MemberInsertProServlet -> bookVO = " + bookVO);		
			
			/* 자식창을 닫고 부모창에 변경된 내용을 반영해서 새로고침 한다. */
			PrintWriter out = response.getWriter();
			
			String url = "GetAllBookInfoServlet";
			
			out.println("<script>");
			out.println("window.opener.location.href = '" + url + "';");
			out.println("window.close();");
			out.println("</script>");
			out.flush();
		}
		else {
			request.setAttribute("msg", "<font color='red'>&nbsp; 이미 사용중인 코드입니다.");
			
			request.getRequestDispatcher("book_insert_form_ajax.jsp").forward(request, response);
		}		
	}
}