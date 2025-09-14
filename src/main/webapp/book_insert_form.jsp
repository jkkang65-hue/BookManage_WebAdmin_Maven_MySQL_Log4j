<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>

<style type="text/css">
	#bcode_check {
		color: red;
		font-size: 10pt;
	}
</style>

<script type="text/javascript" src="./js/script.js"></script>
<script type="text/javascript" src="./js/bookmanage.js"></script>
<link rel="stylesheet" href="./css/table.css" type="text/css">
</head>
<body>

<br>
<center>
	<form method="post" name="insert_book_form" action="BookInsertProServlet" onsubmit="return insertBookSave()">
		<table width='350' border='0'>		
			<tr>
				<td colspan=2><b>@ Insert</b></td>
			</tr>		
			<tr>
				<td colspan=2>&nbsp;</td>
			</tr>
			<tr>
				<td align="right">도서코드</td>
				<td align="left">
					<input type="text" size="6" maxlength="6" style="ime-mode:disabled" name="bookCode" id="bcode" onkeyup="bookCodeCheck()"/>
					<span id="bcode_check"></span>					
				</td>
			</tr>
			<tr>
				<td align="right">도서이름</td>
				<td align="left">
					<input type="text" size="40" maxlength="40" name="bookName" />
				</td>
			</tr>
			<tr>
				<td align="right">저자</td>
				<td align="left">
					<input type="text" size="40" maxlength="40" name="bookAuthor" />
				</td>
			</tr>			
			<tr>
				<td align="right">출판사</td>
				<td align="left">
					<input type="text" size="40" maxlength="40" name="bookMade" />
				</td>
			</tr>
			<tr>
				<td align="right">가격</td>
				<td align="left">
					<input type="text" size="6" maxlength="6" name="bookPrice" />
				</td>
			</tr>
			<tr>
				<td colspan=2>&nbsp;</td>
			</tr>									
			<tr>
			    <td colspan=2 align="center"> 
	      			<input type="submit" value="저장">
				</td>
			</tr>
		</table>
	</form>
</center>

</body>
</html>