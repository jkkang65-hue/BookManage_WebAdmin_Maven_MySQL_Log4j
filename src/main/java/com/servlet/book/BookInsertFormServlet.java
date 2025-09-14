package com.servlet.book;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class BookUpdateServlet
 */
@SuppressWarnings("serial")
@WebServlet("/BookInsertFormServlet")
public class BookInsertFormServlet extends HttpServlet {
       
    public BookInsertFormServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String url = "book_insert_form_ajax.jsp";
		
		request.getRequestDispatcher(url).forward(request, response);
	}
}