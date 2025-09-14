package com.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MyDateUtil {

	public boolean isValidDate(String checkOutDate)
	{
		boolean result = false;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		sdf.setLenient(false);						// true 면 "2016-06-31" 도 OK지만
													// false 면 Exception Handling 처리
		try {
			Date date = sdf.parse(checkOutDate);	// 문자형 날짜 -> Date 형태로 변환
			
			System.out.println("Debug> date : " + date);
			result = true;
		} catch (ParseException e) {
			result = false;
			e.printStackTrace();
		}
		
		return result;		
	}
	
	public String getCurrentDate() {

//		String curDate;
		
//		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
//		Date date = new Date();
//
//		curDate = dateFormat.format(date);
//		System.out.println("Debug> curDate : " + curDate);
//		
//		return curDate;
		
		System.out.println("Debug> curDate : " + (new SimpleDateFormat("yyyy-MM-dd")).format(new Date()));
		
		return (new SimpleDateFormat("yyyy-MM-dd")).format(new Date());
	}
}