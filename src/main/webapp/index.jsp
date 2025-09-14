<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>    
<%-- <%@ page isELIgnored ="false" %> --%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
</head>

<body>

<table border=2 bordercolor=red width=98% align=center>
	<tr>
		<td align=left colspan=3><jsp:include page="menu.jsp"/><br><br></td>
	</tr>
	<tr valign="top">
		<td width=15% align=center>
			<br><br>
			<a href="GetAllMemberInfoServlet">회원관리</a><br><br>
			<a href='GetAllBookInfoServlet'>도서관리</a><br><br>			
		</td>
		<td width=70% align=center> <br><br><br><br><br><br><br><br><br><br><br> You Can write your main content here <br><br><br><br><br><br><br><br><br><br><br></td>
		<td width=15% align=center> ADVT </td> </tr> <tr><td align=center colspan=3><br> FOOTER <br></td>
	</tr>
</table>


<%-- "${sessionScope.memberVO}"" = ${sessionScope.memberVO} --%>

<%-- Session time out = <%=session.getMaxInactiveInterval() %> --%>

<!-- <h1>기초자료관리</h1> -->


</body>
</html>