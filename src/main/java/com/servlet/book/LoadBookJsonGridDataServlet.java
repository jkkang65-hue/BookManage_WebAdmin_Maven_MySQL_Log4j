package com.servlet.book;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import com.paging.Paging;
import com.service.BookManageService;
import com.vo.BookVO;

@SuppressWarnings("serial")
@WebServlet("/LoadBookJsonGridDataServlet")
public class LoadBookJsonGridDataServlet extends HttpServlet {

    public LoadBookJsonGridDataServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	@SuppressWarnings("unchecked")
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// Paging Calculation
		int currentPageNo = 1;
		int recordsPerPage = 0;	
		
		BookManageService bookManageService = BookManageService.getInstance();
			
		if (request.getParameter("page") != null)
			currentPageNo = Integer.parseInt(request.getParameter("page"));

		if (request.getParameter("rows") != null)
			recordsPerPage = Integer.parseInt(request.getParameter("rows"));
		
		Paging paging = new Paging(currentPageNo, recordsPerPage);
		
		int offset = (paging.getCurrentPageNo() - 1) * paging.getRecordsPerPage();
		
		List<BookVO> bookList = bookManageService.getAllBookList(offset, paging.getRecordsPerPage());
		
		paging.setNumberOfRecords(bookManageService.getBookDao().getNoOfRecords());
		paging.makePaging();		
		
		System.out.println("Debug> bookList : " + bookList);
		System.out.println("Debug> NoOfRecords : " + paging.getNumberOfRecords());
	
		System.out.println("Debug> Before JSON : " + bookList);
		
		// Send to HTTP
//		response.setContentType("text/html; charset=EUC-KR");
//		response.setContentType("text/html; charset=UTF8");
	
		response.setContentType("application/json; charset=UTF8");

		
		PrintWriter out = response.getWriter();
//		out.print(JSONValue.toJSONString(memberList));
//		out.print(JSONArray.toJSONString(memberList));
		
		JSONArray jsonArray = new JSONArray();
		
		for (BookVO b : bookList) {
			System.out.println("Debug> " + b);
			
			JSONObject jsonObject = new JSONObject();
			jsonObject.put("bookCode", b.getBookCode());
			jsonObject.put("bookName", b.getBookName());
			jsonObject.put("bookAuthor", b.getBookAuthor());
			jsonObject.put("bookMade", b.getBookMade());
			jsonObject.put("bookPrice", b.getBookPrice());
			
			jsonArray.add(jsonObject);			
		}
	
		JSONObject json = new JSONObject();
		
		json.put("page", paging.getCurrentPageNo());
		json.put("total", paging.getFinalPageNo());
		json.put("records", paging.getNumberOfRecords());
		json.put("rows", jsonArray);		
		
//		out.print(json.toString());

		
//		out.println(JSONValue.toJSONString("page:" + paging.getCurrentPageNo()));
//		out.println(JSONValue.toJSONString("total:" + paging.getFinalPageNo()));
//		out.println(JSONValue.toJSONString("records:" + paging.getNumberOfRecords()));
		
//		out.print(jsonArray.toJSONString());
		out.print(json.toJSONString());		
		
//		System.out.println("Debug> After JSON : " + json.toString());
//		System.out.println("Debug> After JSON : " + json.toJSONString());
//		System.out.println("Debug> After JSON : " + jsonArray.toJSONString());
		System.out.println("Debug> After JSON : " + json.toJSONString());
	}
}